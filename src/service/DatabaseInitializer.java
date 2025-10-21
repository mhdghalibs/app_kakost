package service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    // --- KONFIGURASI ---
    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "3306";
    private static final String DB_USER = "root"; // User default XAMPP
    private static final String DB_PASS = "";    // Password default XAMPP kosong
    private static final String DB_NAME = "kakost";
    private static final String SQL_SCRIPT_PATH = "/setup/kakost.sql"; // Path ke file SQL

    // URL untuk koneksi ke server MySQL (tanpa database)
    private static final String SERVER_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/";
    // URL untuk koneksi ke database aplikasi
    private static final String DATABASE_URL = SERVER_URL + DB_NAME;

    public static void initialize() {
        try {
            // Coba konek langsung ke database 'kakost'.
            // Jika berhasil, berarti database sudah ada dan inisialisasi dilewati.
            DriverManager.getConnection(DATABASE_URL, DB_USER, DB_PASS);
            System.out.println("Database '" + DB_NAME + "' sudah ada. Inisialisasi dilewati.");
        } catch (SQLException e) {
            // Jika error adalah "Unknown database" atau koneksi gagal,
            // kita asumsikan database perlu dibuat atau diinisialisasi.
            if (e.getMessage().contains("Unknown database '" + DB_NAME + "'") || e.getSQLState().startsWith("08")) {
                System.out.println("Database '" + DB_NAME + "' tidak ditemukan atau koneksi awal gagal. Memulai proses inisialisasi dari SQL script...");
                executeSqlScript();
            } else {
                System.err.println("Gagal terhubung ke server MySQL. Pastikan server aktif dan konfigurasi benar.");
                e.printStackTrace();
            }
        }
    }

    private static void executeSqlScript() {
        // Pertama, coba koneksi ke server MySQL tanpa database spesifik
        try (Connection conn = DriverManager.getConnection(SERVER_URL, DB_USER, DB_PASS);
             Statement stmt = conn.createStatement()) {

            System.out.println("Mengeksekusi script SQL dari: " + SQL_SCRIPT_PATH);

            // Membaca script SQL dari file
            InputStream is = DatabaseInitializer.class.getResourceAsStream(SQL_SCRIPT_PATH);
            if (is == null) {
                System.err.println("File SQL script tidak ditemukan: " + SQL_SCRIPT_PATH);
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder sqlScript = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                // Hapus komentar baris dan trim spasi
                if (line.trim().startsWith("--") || line.trim().isEmpty()) {
                    continue; // Lewati baris komentar atau baris kosong
                }
                sqlScript.append(line).append("\n");
            }
            reader.close();

            
            String[] commands = sqlScript.toString().split(";");

            for (String command : commands) {
                String trimmedCommand = command.trim();
                if (!trimmedCommand.isEmpty()) {
                    try {
                        System.out.println("Mengeksekusi: " + trimmedCommand.substring(0, Math.min(trimmedCommand.length(), 80)) + "...");
                        stmt.executeUpdate(trimmedCommand);
                    } catch (SQLException e) {
                        System.err.println("Gagal mengeksekusi perintah SQL: " + trimmedCommand);
                        e.printStackTrace();
                    }
                }
            }
            System.out.println("Eksekusi script SQL selesai.");

        } catch (Exception e) {
            System.err.println("Gagal mengeksekusi script SQL.");
            e.printStackTrace();
        }
    }
}

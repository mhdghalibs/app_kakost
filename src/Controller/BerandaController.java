
package Controller;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import Model.Beranda;
import java.util.ArrayList;
import java.util.List;

public class BerandaController {
    public List<Beranda> getAllData() {
        List<Beranda> list = new ArrayList<>();

        String sql = "SELECT g.id_gambar, g.gambar,g.gambar1,g.gambar2,g.gambar3, g.deskripsi, k.nama_kos FROM data_gambar g "
                   + "JOIN data_kos k ON g.id_gambar = k.id_gambar";

        try (Connection conn = koneksi.GetConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_gambar");
                byte[] gambar = rs.getBytes("gambar");
                byte[] gambar1 = rs.getBytes("gambar1");
                byte[] gambar2 = rs.getBytes("gambar2");
                byte[] gambar3 = rs.getBytes("gambar3");
                String deskripsi = rs.getString("deskripsi");
                String namaKos = rs.getString("nama_kos");

                Beranda model = new Beranda(id, gambar, gambar1,gambar2,gambar3, deskripsi, namaKos);
                list.add(model);
            }

        } catch (SQLException e) {
        }

        return list;
    }
    
    public Beranda getById(int idGambar) {
        for (Beranda b : getAllData()) {
            if (b.getIdGambar() == idGambar) {
                return b;
            }
        }
        return null;
    }
    
    
}

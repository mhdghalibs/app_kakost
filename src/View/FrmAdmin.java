/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Controller.koneksi;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.io.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class FrmAdmin extends javax.swing.JFrame {

    private Connection conn;
    private File fileGambarUtama, fileGambar1, fileGambar2, fileGambar3;
    private String namaUser;
    private int idUser;
    private int levelUser;
    
    public FrmAdmin(String namaUser, int idUser,int levelUser) throws SQLException {
        this.namaUser = namaUser;
        this.idUser = idUser;
        this.levelUser = levelUser;
        initComponents();
        setTitle("Admin Dashboard - KAKOST");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        createProfileMenu(this.levelUser);
        // Set icon aplikasi
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/logoApk.png"));
        setIconImage(icon.getImage());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        conn = koneksi.GetConnection();
        tampilComboBoxIdGambar();
        tampilTabelKos();
        jLabel5.setText(namaUser);
    }
    
     private void createProfileMenu(int userLevel) {
        // --- 1. Buat Popup Menu ---
        JPopupMenu userPopupMenu = new JPopupMenu();
        userPopupMenu.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // --- 2. Tambahkan Menu Item Tambah Data (HANYA UNTUK ADMIN) ---
        // Cek apakah level user adalah admin (misalnya level == 1)
        if (userLevel == 1) {
            JMenuItem tambahDataMenuItem = new JMenuItem("Tambah Data Kos");
            tambahDataMenuItem.setFont(new Font("Segoe UI", Font.PLAIN, 14));

            try {
                ImageIcon addIcon = new ImageIcon(getClass().getResource("/image/plus.png"));
                tambahDataMenuItem.setIcon(addIcon);
            } catch (Exception e) {
                System.err.println("Ikon tambah data tidak ditemukan.");
            }

            // Tambahkan aksi untuk menu "Tambah Data"
            tambahDataMenuItem.addActionListener(e -> {
                try {
                    // Buka FrmAdmin saat menu ini diklik
                    new FrmAdmin(this.namaUser, this.idUser, this.levelUser).setVisible(true); 
                    this.dispose(); 
                } catch (SQLException ex) {
                    Logger.getLogger(FrmBeranda.class.getName()).log(Level.SEVERE, null, ex);
                }
            });

            userPopupMenu.add(tambahDataMenuItem);
            userPopupMenu.addSeparator(); 
        }

        // --- 3. Tambahkan Menu Item Log Out (Untuk Semua User) ---
        JMenuItem logoutMenuItem = new JMenuItem("Log Out");
        logoutMenuItem.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        try {
            ImageIcon logoutIcon = new ImageIcon(getClass().getResource("/image/logout.png"));
            logoutMenuItem.setIcon(logoutIcon);
        } catch (Exception e) {
            System.err.println("Ikon logout tidak ditemukan.");
        }

        // Tambahkan aksi untuk menu "Log Out"
        logoutMenuItem.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin keluar?",
                "Konfirmasi Log Out",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (result == JOptionPane.YES_OPTION) {
                this.dispose();
                new FrmLogin().setVisible(true); 
            }
        });

        userPopupMenu.add(logoutMenuItem);

        // --- 4. Tambahkan Mouse Listener ke JLabel Profil ---
        jLabel5.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userPopupMenu.show(evt.getComponent(), evt.getX(), evt.getY());
            }
        });
    }

    
    
    private void tampilComboBoxIdGambar() {
        try {
            String sql = "SELECT id_gambar FROM data_gambar";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            cmbIdGambar.removeAllItems();
            while (rs.next()) {
                cmbIdGambar.addItem(String.valueOf(rs.getInt("id_gambar")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void tampilTabelKos() {
        // --- 1. MEMBUAT MODEL TABEL (Tetap sama seperti kode Anda) ---
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Kos");
        model.addColumn("ID Gambar");
        model.addColumn("Nama Kos");
        model.addColumn("Harga");
        model.addColumn("No HP");

        try {
            String sql = "SELECT * FROM data_kos";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_kos"),
                    rs.getInt("id_gambar"),
                    rs.getString("nama_kos"),
                    rs.getString("harga"),
                    rs.getString("no_hp")
                });
            }
            tblKos.setModel(model); 
            applyTableStyles(tblKos);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data tabel: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }


    private void applyTableStyles(JTable table) {
        // --- A. Gaya Umum Tabel ---
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(30); // Membuat baris lebih tinggi agar tidak sempit
        table.setGridColor(new Color(230, 230, 230)); // Warna garis grid yang lembut
        table.setSelectionBackground(new Color(25, 118, 210)); // Warna biru saat baris dipilih
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true); // Memastikan tabel mengisi seluruh tinggi scrollpane
        table.setShowVerticalLines(false); // Sembunyikan garis vertikal untuk tampilan lebih bersih

        // --- B. Gaya Header Tabel ---
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(242, 242, 242)); // Warna latar header yang netral
        header.setForeground(new Color(50, 50, 50)); // Warna teks header
        header.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        // --- C. Meratakan Teks di Header dan Sel ---
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(JLabel.LEFT);
        // Tambahkan padding di kiri sel
        leftRenderer.setBorder(BorderFactory.createCompoundBorder(leftRenderer.getBorder(), BorderFactory.createEmptyBorder(0, 10, 0, 0)));


        // Terapkan renderer ke header
        ((DefaultTableCellRenderer)header.getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        // Terapkan renderer ke kolom-kolom
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // ID Kos - Tengah
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer); // ID Gambar - Tengah
        table.getColumnModel().getColumn(2).setCellRenderer(leftRenderer);   // Nama Kos - Kiri
        table.getColumnModel().getColumn(3).setCellRenderer(leftRenderer);   // Harga - Kiri
        table.getColumnModel().getColumn(4).setCellRenderer(leftRenderer);   // No HP - Kiri

        // Atur lebar kolom jika perlu
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(0).setMaxWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setMaxWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(250);
    }
    
    private byte[] convertToBytes(File file) {
        try {
            FileInputStream fis = new FileInputStream(file);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            int readNum;
            while ((readNum = fis.read(buf)) != -1) {
                bos.write(buf, 0, readNum);
            }
            return bos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private int getNextIdGambar() {
        int nextId = 1;
        try {
            String sql = "SELECT MAX(id_gambar) FROM data_gambar";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                nextId = rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nextId;
    }
    
    private int getNextIdKos() {
        int nextId = 1;
        try {
            String sql = "SELECT MAX(id_kos) FROM data_kos";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                nextId = rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nextId;
    }
    
    private int simpanGambar() {
        int idGambar = getNextIdGambar();
        try {
            String sql = "INSERT INTO data_gambar (id_gambar, gambar, gambar1, gambar2, gambar3, deskripsi) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idGambar);
            ps.setBytes(2, convertToBytes(fileGambarUtama));
            ps.setBytes(3, convertToBytes(fileGambar1));
            ps.setBytes(4, convertToBytes(fileGambar2));
            ps.setBytes(5, convertToBytes(fileGambar3));
            ps.setString(6, txtDeskripsi.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Gambar berhasil disimpan dengan ID: " + idGambar);
            tampilComboBoxIdGambar(); // refresh combobox
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal menyimpan gambar.");
            return -1;
        }
        return idGambar;
    }
    
    private void simpanKos() {
        int idKos = getNextIdKos();
        int idGambar = Integer.parseInt((String) cmbIdGambar.getSelectedItem());

        try {
            String sql = "INSERT INTO data_kos (id_kos, id_gambar, nama_kos, harga, no_hp) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idKos); // manual ID
            ps.setInt(2, idGambar);
            ps.setString(3, txtNamaKos.getText());
            ps.setString(4, txtHarga.getText());
            ps.setString(5, txtNoHp.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data kos berhasil disimpan!");
            tampilTabelKos();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data kos.");
        }
    }
    
    
    
    private void pilihGambar(FileChooserTarget target) {
        
        File selectedFile = ModernImageChooser.chooseImageFile(this);

        // Cek apakah pengguna benar-benar memilih file (tidak menekan cancel)
        if (selectedFile != null) {
            switch (target) {
                case UTAMA:
                    fileGambarUtama = selectedFile;
                    System.out.println("Gambar Utama dipilih: " + selectedFile.getName());
                    break;
                case KAMAR:
                    fileGambar1 = selectedFile;
                    System.out.println("Gambar Kamar dipilih: " + selectedFile.getName());
                    break;
                case DAPUR:
                    fileGambar2 = selectedFile;
                    System.out.println("Gambar Dapur dipilih: " + selectedFile.getName());
                    break;
                case WC:
                    fileGambar3 = selectedFile;
                    System.out.println("Gambar WC dipilih: " + selectedFile.getName());
                    break;
            }
        } else {
            // Pengguna menekan tombol "Cancel" atau menutup dialog
            System.out.println("Pemilihan gambar dibatalkan.");
        }
    }

    
    enum FileChooserTarget {
        UTAMA, KAMAR, DAPUR, WC
    }




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        navbarPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblBack = new javax.swing.JLabel();
        FormInput = new javax.swing.JPanel();
        FormInputData = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtIdGambar = new javax.swing.JTextField();
        btnPilihGambarUtama = new javax.swing.JButton();
        btnPilihGambar1 = new javax.swing.JButton();
        btnPilihGambar2 = new javax.swing.JButton();
        btnPilihGambar3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtIdKos = new javax.swing.JTextField();
        txtNamaKos = new javax.swing.JTextField();
        txtHarga = new javax.swing.JTextField();
        txtNoHp = new javax.swing.JTextField();
        btnSaveGambar = new rojerusan.RSMaterialButtonRectangle();
        btnDelete = new rojerusan.RSMaterialButtonRectangle();
        cmbIdGambar = new javax.swing.JComboBox<>();
        btnSaveSemua = new rojerusan.RSMaterialButtonRectangle();
        jPanel3 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblKos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainPanel.setLayout(new java.awt.BorderLayout());

        navbarPanel.setBackground(new java.awt.Color(255, 255, 255));
        navbarPanel.setMinimumSize(new java.awt.Dimension(0, 0));
        navbarPanel.setPreferredSize(new java.awt.Dimension(0, 80));
        navbarPanel.setVerifyInputWhenFocusTarget(false);
        navbarPanel.setLayout(new java.awt.GridLayout(1, 2));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/LogoKakost.png"))); // NOI18N
        jLabel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        jLabel3.setPreferredSize(new java.awt.Dimension(329, 10));
        navbarPanel.add(jLabel3);
        navbarPanel.add(jLabel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(137, 0));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/user (3).png"))); // NOI18N
        jLabel5.setText("Username");
        jLabel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 30));
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jPanel2.add(jLabel5, java.awt.BorderLayout.LINE_END);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Contact");
        jLabel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel6.setMaximumSize(new java.awt.Dimension(0, 0));
        jLabel6.setMinimumSize(new java.awt.Dimension(0, 0));
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 0));
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel6, java.awt.BorderLayout.CENTER);

        lblBack.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblBack.setText("Beranda");
        lblBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblBack.setIconTextGap(1);
        lblBack.setMaximumSize(new java.awt.Dimension(0, 0));
        lblBack.setMinimumSize(new java.awt.Dimension(0, 0));
        lblBack.setPreferredSize(new java.awt.Dimension(130, 0));
        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel2.add(lblBack, java.awt.BorderLayout.LINE_START);

        navbarPanel.add(jPanel2);

        mainPanel.add(navbarPanel, java.awt.BorderLayout.PAGE_START);

        FormInput.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        FormInput.setLayout(new javax.swing.BoxLayout(FormInput, javax.swing.BoxLayout.LINE_AXIS));

        FormInputData.setBackground(new java.awt.Color(255, 255, 255));
        FormInputData.setMaximumSize(new java.awt.Dimension(300, 32767));
        FormInputData.setPreferredSize(new java.awt.Dimension(700, 0));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Form Input Data Kos");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel4.setText("ID Gambar");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel7.setText("Gambar Depan Kos");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel8.setText("Gambar Kamar");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel9.setText("Gambar Dapur");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel10.setText("Gambar WC");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel11.setText("Deskripsi");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("----------------------------------------------------------------------------------------------------------------------");

        txtIdGambar.setEditable(false);
        txtIdGambar.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtIdGambar.setText("--Sudah otomatis--");
        txtIdGambar.setEnabled(false);

        btnPilihGambarUtama.setText("Pilih gambar!");
        btnPilihGambarUtama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPilihGambarUtamaActionPerformed(evt);
            }
        });

        btnPilihGambar1.setText("Pilih gambar!");
        btnPilihGambar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPilihGambar1ActionPerformed(evt);
            }
        });

        btnPilihGambar2.setText("Pilih gambar!");
        btnPilihGambar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPilihGambar2ActionPerformed(evt);
            }
        });

        btnPilihGambar3.setText("Pilih gambar!");
        btnPilihGambar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPilihGambar3ActionPerformed(evt);
            }
        });

        txtDeskripsi.setColumns(20);
        txtDeskripsi.setRows(5);
        jScrollPane1.setViewportView(txtDeskripsi);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel13.setText("ID Kos");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel14.setText("ID Gambar");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel15.setText("Nama Kos");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel16.setText("Harga Kos");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel17.setText("No HP");

        txtIdKos.setEditable(false);
        txtIdKos.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtIdKos.setText("-- Sudah otomatis --");
        txtIdKos.setEnabled(false);
        txtIdKos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdKosActionPerformed(evt);
            }
        });

        txtNamaKos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaKosActionPerformed(evt);
            }
        });

        txtHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaActionPerformed(evt);
            }
        });

        txtNoHp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNoHpActionPerformed(evt);
            }
        });

        btnSaveGambar.setText("Save");
        btnSaveGambar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSaveGambar.setMargin(new java.awt.Insets(2, 2, 3, 2));
        btnSaveGambar.setPreferredSize(new java.awt.Dimension(2, 2));
        btnSaveGambar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveGambarActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(255, 0, 51));
        btnDelete.setText("DELETE");
        btnDelete.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete.setMargin(new java.awt.Insets(2, 2, 3, 2));
        btnDelete.setPreferredSize(new java.awt.Dimension(2, 2));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        cmbIdGambar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnSaveSemua.setText("Save");
        btnSaveSemua.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSaveSemua.setMargin(new java.awt.Insets(2, 2, 3, 2));
        btnSaveSemua.setPreferredSize(new java.awt.Dimension(2, 2));
        btnSaveSemua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveSemuaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout FormInputDataLayout = new javax.swing.GroupLayout(FormInputData);
        FormInputData.setLayout(FormInputDataLayout);
        FormInputDataLayout.setHorizontalGroup(
            FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, 689, Short.MAX_VALUE)
            .addGroup(FormInputDataLayout.createSequentialGroup()
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FormInputDataLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(21, 21, 21)
                        .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtIdGambar)
                            .addComponent(btnPilihGambarUtama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPilihGambar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPilihGambar2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPilihGambar3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 257, Short.MAX_VALUE))
                        .addGap(30, 30, 30)
                        .addComponent(btnSaveGambar, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FormInputDataLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(26, 26, 26)
                        .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtIdKos)
                            .addComponent(txtNamaKos, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(txtHarga, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(txtNoHp, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(cmbIdGambar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(27, 27, 27)
                        .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSaveSemua, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        FormInputDataLayout.setVerticalGroup(
            FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FormInputDataLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel2)
                .addGap(47, 47, 47)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtIdGambar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(btnPilihGambarUtama))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(btnPilihGambar1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(btnPilihGambar2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(btnPilihGambar3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel11)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnSaveGambar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtIdKos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(cmbIdGambar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSaveSemua, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtNamaKos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FormInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(txtNoHp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        FormInput.add(FormInputData);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(0, 200));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("DATA KOS");

        tblKos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Kos", "ID Gambar", "Nama Kos", "Harga", "No HP"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblKos);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, 969, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 792, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(174, Short.MAX_VALUE))
        );

        FormInput.add(jPanel3);

        mainPanel.add(FormInput, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1662, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 778, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        FrmContact contact = new FrmContact(namaUser,idUser,levelUser); 
        contact.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void btnPilihGambarUtamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihGambarUtamaActionPerformed
        // TODO add your handling code here:
        pilihGambar(FileChooserTarget.UTAMA);
    }//GEN-LAST:event_btnPilihGambarUtamaActionPerformed

    private void txtIdKosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdKosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdKosActionPerformed

    private void txtNamaKosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaKosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaKosActionPerformed

    private void txtHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaActionPerformed

    private void txtNoHpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNoHpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNoHpActionPerformed

    private void btnSaveGambarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveGambarActionPerformed
        // TODO add your handling code here:
        simpanGambar();
    }//GEN-LAST:event_btnSaveGambarActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblKos.getSelectedRow();
    
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang ingin dihapus.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int idKos = (int) tblKos.getValueAt(selectedRow, 0); 

            try {
                String sql = "DELETE FROM data_kos WHERE id_kos = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, idKos);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");

                // Refresh tabel
                tampilTabelKos();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gagal menghapus data.");
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnPilihGambar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihGambar1ActionPerformed
        // TODO add your handling code here:
        pilihGambar(FileChooserTarget.KAMAR);
    }//GEN-LAST:event_btnPilihGambar1ActionPerformed

    private void btnPilihGambar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihGambar2ActionPerformed
        // TODO add your handling code here:
        pilihGambar(FileChooserTarget.DAPUR);
    }//GEN-LAST:event_btnPilihGambar2ActionPerformed

    private void btnPilihGambar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihGambar3ActionPerformed
        // TODO add your handling code here:
        pilihGambar(FileChooserTarget.WC);
    }//GEN-LAST:event_btnPilihGambar3ActionPerformed

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        // TODO add your handling code here:
        new FrmBerandaSemua(this.namaUser, this.idUser, this.levelUser).setVisible(true);
        this.dispose();  
    }//GEN-LAST:event_lblBackMouseClicked

    private void btnSaveSemuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveSemuaActionPerformed
        // TODO add your handling code here:
        simpanKos();
    }//GEN-LAST:event_btnSaveSemuaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
            } catch (Exception ex) {
                java.util.logging.Logger.getLogger(FrmAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
            //</editor-fold>

            /* Create and display the form */
            java.awt.EventQueue.invokeLater(new Runnable() {
                public void run() {
                    // Data contoh untuk testing
                    String namaUser = "admin_test";
                    int idUser = 1;
                    int levelUser = 1; // Anggap kita test sebagai admin
                    try {
                        // Panggil konstruktor yang benar dengan 3 parameter
                        new FrmAdmin(namaUser, idUser, levelUser).setVisible(true);
                    } catch (SQLException ex) {
                        Logger.getLogger(FrmAdmin.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            });
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel FormInput;
    private javax.swing.JPanel FormInputData;
    private rojerusan.RSMaterialButtonRectangle btnDelete;
    private javax.swing.JButton btnPilihGambar1;
    private javax.swing.JButton btnPilihGambar2;
    private javax.swing.JButton btnPilihGambar3;
    private javax.swing.JButton btnPilihGambarUtama;
    private rojerusan.RSMaterialButtonRectangle btnSaveGambar;
    private rojerusan.RSMaterialButtonRectangle btnSaveSemua;
    private javax.swing.JComboBox<String> cmbIdGambar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBack;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel navbarPanel;
    private javax.swing.JTable tblKos;
    private javax.swing.JTextArea txtDeskripsi;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtIdGambar;
    private javax.swing.JTextField txtIdKos;
    private javax.swing.JTextField txtNamaKos;
    private javax.swing.JTextField txtNoHp;
    // End of variables declaration//GEN-END:variables
}

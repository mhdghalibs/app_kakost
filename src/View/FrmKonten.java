/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Controller.BerandaController;
import Controller.KontenController;
import Model.Konten;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;

public class FrmKonten extends javax.swing.JFrame {

    private byte[] gambar1;
    private byte[] gambar2;
    private byte[] gambar3;
    private String namaKos;
    private String deskripsi;
    private int idGambar;
    private String namaUser;
     private int idUser;
    private int levelUser;

    public FrmKonten(int idGambar, String namaUser,int idUser, int levelUser) throws SQLException {
        this.gambar1 = gambar1;
        this.gambar2 = gambar2;
        this.gambar3 = gambar3;
        this.namaKos = namaKos;
        this.deskripsi = deskripsi;
        this.idGambar = idGambar;
        this.namaUser = namaUser;
        this.idUser = idUser;
        this.levelUser = levelUser;

        initComponents();
        setTitle("KAKOST- Temukan kos idamanmu.");
        createProfileMenu(this.levelUser);
        // Set icon aplikasi
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/logoApk.png"));
        setIconImage(icon.getImage());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        jLabel5.setText(namaUser);
        BerandaController controller = new BerandaController();
        controller.getById(idGambar);

        KontenController kc = new KontenController();
        Konten konten = kc.getKontenById(idGambar);
        
        if (konten != null) {
            lblNamaKos.setText(konten.getNamaKos());
            lblNamaKos.setFont(new Font("Segoe UI", Font.BOLD, 28));
            lblNamaKos.setForeground(new Color(33, 37, 41)); // Warna hitam yang tidak pekat
            
            lblHarga.setText("Rp " + konten.getHarga());
            lblHarga.setFont(new Font("Segoe UI", Font.BOLD, 22));
            lblHarga.setForeground(new Color(25, 118, 210)); // Warna biru sebagai aksen
            
            lblNoHp.setText("No HP " + konten.getNoHp());
            lblNoHp.setFont(new Font("Segoe UI", Font.BOLD, 22));
            
            
            
            deskripsiTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            deskripsiTitle.setForeground(new Color(73, 80, 87));
            
            txtDeskripsi.setText(konten.getDeskripsi());
            txtDeskripsi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            txtDeskripsi.setWrapStyleWord(true);
            txtDeskripsi.setLineWrap(true);
            txtDeskripsi.setEditable(false);
            txtDeskripsi.setOpaque(false); // Buat latar belakang transparan
           
            jScrollPane1.setBorder(null);
            jScrollPane1.setOpaque(false);
            jScrollPane1.getViewport().setOpaque(false);
            
            lblGambar1.setIcon(resizeImage(konten.getGambar1(), lblGambar1.getWidth(), lblGambar1.getHeight()));
            lblGambar2.setIcon(resizeImage(konten.getGambar2(), lblGambar2.getWidth(), lblGambar2.getHeight()));
            lblGambar3.setIcon(resizeImage(konten.getGambar3(), lblGambar3.getWidth(), lblGambar3.getHeight()));

        }
        
        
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
                    // Anda mungkin perlu meneruskan nama user dan id-nya jika FrmAdmin memerlukannya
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
        


    
    private ImageIcon resizeImage(byte[] imageData, int width, int height) {
    ImageIcon icon = new ImageIcon(imageData);
    Image img = icon.getImage();
    Image resizedImg = img.getScaledInstance(600, 300, Image.SCALE_SMOOTH);
    return new ImageIcon(resizedImg);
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
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblBack = new javax.swing.JLabel();
        kontenGambar = new javax.swing.JPanel();
        gambardapur = new javax.swing.JPanel();
        lblGambar1 = new javax.swing.JLabel();
        gambarkamar = new javax.swing.JPanel();
        lblGambar2 = new javax.swing.JLabel();
        gambarWC = new javax.swing.JPanel();
        lblGambar3 = new javax.swing.JLabel();
        kontenDeskripsi = new javax.swing.JPanel();
        kontenNama = new javax.swing.JPanel();
        lblNamaKos = new javax.swing.JLabel();
        lblHarga = new javax.swing.JLabel();
        lblNoHp = new javax.swing.JLabel();
        gambarkamar1 = new javax.swing.JPanel();
        deskripsiTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new javax.swing.BoxLayout(mainPanel, javax.swing.BoxLayout.Y_AXIS));

        navbarPanel.setBackground(new java.awt.Color(255, 255, 255));
        navbarPanel.setMinimumSize(new java.awt.Dimension(0, 0));
        navbarPanel.setPreferredSize(new java.awt.Dimension(0, 0));
        navbarPanel.setVerifyInputWhenFocusTarget(false);
        navbarPanel.setLayout(new java.awt.GridLayout(1, 2));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/LogoKakost.png"))); // NOI18N
        jLabel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        jLabel3.setPreferredSize(new java.awt.Dimension(329, 10));
        navbarPanel.add(jLabel3);
        navbarPanel.add(jLabel1);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(137, 0));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/user (3).png"))); // NOI18N
        jLabel5.setText("Username");
        jLabel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 30));
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jPanel1.add(jLabel5, java.awt.BorderLayout.LINE_END);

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
        jPanel1.add(jLabel6, java.awt.BorderLayout.CENTER);

        lblBack.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblBack.setText("Beranda");
        lblBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblBack.setIconTextGap(1);
        lblBack.setMaximumSize(new java.awt.Dimension(0, 0));
        lblBack.setMinimumSize(new java.awt.Dimension(0, 0));
        lblBack.setPreferredSize(new java.awt.Dimension(130, 0));
        lblBack.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                lblBackAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, java.awt.BorderLayout.LINE_START);

        navbarPanel.add(jPanel1);

        mainPanel.add(navbarPanel);

        kontenGambar.setBackground(new java.awt.Color(255, 255, 255));
        kontenGambar.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 20, 20, 20));
        kontenGambar.setLayout(new java.awt.GridLayout(1, 4, 20, 5));

        gambardapur.setBackground(new java.awt.Color(255, 255, 255));
        gambardapur.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        gambardapur.setPreferredSize(new java.awt.Dimension(243, 197));
        gambardapur.setLayout(new javax.swing.BoxLayout(gambardapur, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar1.setMaximumSize(new java.awt.Dimension(1000, 500));
        gambardapur.add(lblGambar1);

        kontenGambar.add(gambardapur);

        gambarkamar.setBackground(new java.awt.Color(255, 255, 255));
        gambarkamar.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        gambarkamar.setPreferredSize(new java.awt.Dimension(243, 197));
        gambarkamar.setLayout(new javax.swing.BoxLayout(gambarkamar, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar2.setMaximumSize(new java.awt.Dimension(1000, 500));
        gambarkamar.add(lblGambar2);

        kontenGambar.add(gambarkamar);

        gambarWC.setBackground(new java.awt.Color(255, 255, 255));
        gambarWC.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        gambarWC.setPreferredSize(new java.awt.Dimension(243, 197));
        gambarWC.setLayout(new javax.swing.BoxLayout(gambarWC, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar3.setMaximumSize(new java.awt.Dimension(1000, 500));
        gambarWC.add(lblGambar3);

        kontenGambar.add(gambarWC);

        mainPanel.add(kontenGambar);

        kontenDeskripsi.setBackground(new java.awt.Color(255, 255, 255));
        kontenDeskripsi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 20, 20, 20));
        kontenDeskripsi.setLayout(new java.awt.GridLayout(1, 4, 20, 5));

        kontenNama.setBackground(new java.awt.Color(255, 255, 255));
        kontenNama.setPreferredSize(new java.awt.Dimension(243, 190));
        kontenNama.setLayout(new javax.swing.BoxLayout(kontenNama, javax.swing.BoxLayout.PAGE_AXIS));

        lblNamaKos.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        lblNamaKos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNamaKos.setText("lblNamaKos");
        lblNamaKos.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        lblNamaKos.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblNamaKos.setMaximumSize(new java.awt.Dimension(1000, 250));
        kontenNama.add(lblNamaKos);

        lblHarga.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHarga.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHarga.setText("lblHargaKos");
        lblHarga.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        lblHarga.setMaximumSize(new java.awt.Dimension(1000, 250));
        kontenNama.add(lblHarga);

        lblNoHp.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNoHp.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNoHp.setText("lblNoHp");
        lblNoHp.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        lblNoHp.setMaximumSize(new java.awt.Dimension(1000, 250));
        lblNoHp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNoHpMouseClicked(evt);
            }
        });
        kontenNama.add(lblNoHp);

        kontenDeskripsi.add(kontenNama);

        gambarkamar1.setBackground(new java.awt.Color(255, 255, 255));
        gambarkamar1.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        gambarkamar1.setPreferredSize(new java.awt.Dimension(243, 197));
        gambarkamar1.setLayout(new javax.swing.BoxLayout(gambarkamar1, javax.swing.BoxLayout.PAGE_AXIS));

        deskripsiTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        deskripsiTitle.setText("Deskripsi dan Fasilitas");
        deskripsiTitle.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        deskripsiTitle.setDisplayedMnemonicIndex(0);
        deskripsiTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        deskripsiTitle.setIconTextGap(0);
        deskripsiTitle.setMaximumSize(new java.awt.Dimension(900, 20));
        deskripsiTitle.setPreferredSize(new java.awt.Dimension(900, 20));
        deskripsiTitle.setVerifyInputWhenFocusTarget(false);
        deskripsiTitle.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        gambarkamar1.add(deskripsiTitle);

        txtDeskripsi.setEditable(false);
        txtDeskripsi.setBackground(new java.awt.Color(255, 255, 255));
        txtDeskripsi.setColumns(20);
        txtDeskripsi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtDeskripsi.setRows(5);
        txtDeskripsi.setToolTipText("");
        txtDeskripsi.setBorder(null);
        txtDeskripsi.setCaretColor(new java.awt.Color(255, 255, 255));
        txtDeskripsi.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtDeskripsi.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtDeskripsi.setEnabled(false);
        txtDeskripsi.setFocusable(false);
        txtDeskripsi.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                txtDeskripsiAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jScrollPane1.setViewportView(txtDeskripsi);

        gambarkamar1.add(jScrollPane1);

        kontenDeskripsi.add(gambarkamar1);

        mainPanel.add(kontenDeskripsi);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lblBackAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_lblBackAncestorAdded
        // TODO add your handling code here:
       
    }//GEN-LAST:event_lblBackAncestorAdded

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        // TODO add your handling code here:
        new FrmBerandaSemua(this.namaUser, this.idUser, this.levelUser).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblBackMouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        FrmContact contact = new FrmContact(namaUser,idUser,levelUser); 
        contact.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void txtDeskripsiAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_txtDeskripsiAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDeskripsiAncestorAdded

    private void lblNoHpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNoHpMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_lblNoHpMouseClicked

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
            java.util.logging.Logger.getLogger(FrmKonten.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmKonten.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmKonten.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmKonten.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                String namaUser = "usercontoh";
                int idGambar = 1;
                int idUser = 0;
                int levelUser = 0;
                try {
                    new FrmKonten(idGambar,namaUser,idUser,levelUser).setVisible(true);
                } catch (SQLException ex) {
                    Logger.getLogger(FrmKonten.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel deskripsiTitle;
    private javax.swing.JPanel gambarWC;
    private javax.swing.JPanel gambardapur;
    private javax.swing.JPanel gambarkamar;
    private javax.swing.JPanel gambarkamar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel kontenDeskripsi;
    private javax.swing.JPanel kontenGambar;
    private javax.swing.JPanel kontenNama;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblGambar1;
    private javax.swing.JLabel lblGambar2;
    private javax.swing.JLabel lblGambar3;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblNamaKos;
    private javax.swing.JLabel lblNoHp;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel navbarPanel;
    private javax.swing.JTextArea txtDeskripsi;
    // End of variables declaration//GEN-END:variables
}

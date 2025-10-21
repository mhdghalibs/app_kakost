/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Controller.BerandaController;
import Model.Beranda;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;

public class FrmBeranda extends javax.swing.JFrame {

    private int idGambar;
    private String namaUser;
    private int idUser;
    private int levelUser;
    
    public FrmBeranda(String namaUser, int idUser, int levelUser) {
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
        tampilkanDataKos();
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
    
    private void tampilkanDataKos() {
    BerandaController controller = new BerandaController();
    List<Beranda> dataList = controller.getAllData();

    JLabel[] labelArray = {lblGambar1, lblGambar2, lblGambar3, lblGambar4};
    

    for (int i = 0; i < dataList.size() && i < labelArray.length; i++) {
        Beranda data = dataList.get(i);
        byte[] gambarBytes = data.getGambar();

        if (gambarBytes != null) {
            ImageIcon icon = new ImageIcon(gambarBytes);
            Image img = icon.getImage().getScaledInstance(350, 280, Image.SCALE_SMOOTH);
            labelArray[i].setIcon(new ImageIcon(img));
        } else {
            labelArray[i].setText("Gambar tidak tersedia");
        }

        
         
    }
    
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
        content1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        content2Panel = new javax.swing.JPanel();
        panelgambar1 = new javax.swing.JPanel();
        lblGambar1 = new javax.swing.JLabel();
        panelgambar2 = new javax.swing.JPanel();
        lblGambar2 = new javax.swing.JLabel();
        panelgambar3 = new javax.swing.JPanel();
        lblGambar3 = new javax.swing.JLabel();
        panelgambar4 = new javax.swing.JPanel();
        lblGambar4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setPreferredSize(new java.awt.Dimension(0, 452));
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
        jPanel1.add(lblBack, java.awt.BorderLayout.LINE_START);

        navbarPanel.add(jPanel1);

        mainPanel.add(navbarPanel);

        content1.setBackground(new java.awt.Color(255, 255, 255));
        content1.setPreferredSize(new java.awt.Dimension(0, 230));
        java.awt.FlowLayout flowLayout1 = new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 0, 5);
        flowLayout1.setAlignOnBaseline(true);
        content1.setLayout(flowLayout1);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/border.jpg"))); // NOI18N
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel2.setPreferredSize(new java.awt.Dimension(1920, 252));
        content1.add(jLabel2);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel4.setText("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------  Tampilkan semua ....");
        jLabel4.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(50, 1, 1, 1));
        jLabel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jLabel4.setPreferredSize(new java.awt.Dimension(1920, 50));
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        content1.add(jLabel4);

        mainPanel.add(content1);

        content2Panel.setBackground(new java.awt.Color(255, 255, 255));
        content2Panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 20, 20, 20));
        content2Panel.setLayout(new java.awt.GridLayout(1, 4, 10, 5));

        panelgambar1.setBackground(new java.awt.Color(255, 255, 255));
        panelgambar1.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelgambar1.setDebugGraphicsOptions(javax.swing.DebugGraphics.NONE_OPTION);
        panelgambar1.setPreferredSize(new java.awt.Dimension(243, 197));
        panelgambar1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelgambar1MouseClicked(evt);
            }
        });
        panelgambar1.setLayout(new javax.swing.BoxLayout(panelgambar1, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar1.setAlignmentY(0.0F);
        lblGambar1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblGambar1.setMaximumSize(new java.awt.Dimension(1000, 1000));
        lblGambar1.setPreferredSize(new java.awt.Dimension(243, 197));
        panelgambar1.add(lblGambar1);

        content2Panel.add(panelgambar1);

        panelgambar2.setBackground(new java.awt.Color(255, 255, 255));
        panelgambar2.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelgambar2.setPreferredSize(new java.awt.Dimension(243, 197));
        panelgambar2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelgambar2MouseClicked(evt);
            }
        });
        panelgambar2.setLayout(new javax.swing.BoxLayout(panelgambar2, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblGambar2.setMaximumSize(new java.awt.Dimension(1000, 500));
        panelgambar2.add(lblGambar2);

        content2Panel.add(panelgambar2);

        panelgambar3.setBackground(new java.awt.Color(255, 255, 255));
        panelgambar3.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelgambar3.setPreferredSize(new java.awt.Dimension(243, 197));
        panelgambar3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelgambar3MouseClicked(evt);
            }
        });
        panelgambar3.setLayout(new javax.swing.BoxLayout(panelgambar3, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblGambar3.setMaximumSize(new java.awt.Dimension(1000, 500));
        panelgambar3.add(lblGambar3);

        content2Panel.add(panelgambar3);

        panelgambar4.setBackground(new java.awt.Color(255, 255, 255));
        panelgambar4.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelgambar4.setPreferredSize(new java.awt.Dimension(243, 197));
        panelgambar4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelgambar4MouseClicked(evt);
            }
        });
        panelgambar4.setLayout(new javax.swing.BoxLayout(panelgambar4, javax.swing.BoxLayout.PAGE_AXIS));

        lblGambar4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblGambar4.setMaximumSize(new java.awt.Dimension(1000, 500));
        panelgambar4.add(lblGambar4);

        content2Panel.add(panelgambar4);

        mainPanel.add(content2Panel);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void panelgambar1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelgambar1MouseClicked
        try {
            // TODO add your handling code here:
            int idGambar = 1;
            new FrmKonten(idGambar, this.namaUser, this.idUser, this.levelUser).setVisible(true);
            FrmBeranda.this.dispose();
        } catch (SQLException ex) {
            Logger.getLogger(FrmBeranda.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_panelgambar1MouseClicked

    private void panelgambar2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelgambar2MouseClicked
        try {
            // TODO add your handling code here:
            int idGambar = 2;
            new FrmKonten(idGambar, this.namaUser, this.idUser, this.levelUser).setVisible(true);
            FrmBeranda.this.dispose();
        } catch (SQLException ex) {
            Logger.getLogger(FrmBeranda.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_panelgambar2MouseClicked

    private void panelgambar3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelgambar3MouseClicked
        try {
            // TODO add your handling code here:
            int idGambar = 3;
            new FrmKonten(idGambar, this.namaUser, this.idUser, this.levelUser).setVisible(true);
            FrmBeranda.this.dispose();
        } catch (SQLException ex) {
            Logger.getLogger(FrmBeranda.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_panelgambar3MouseClicked

    private void panelgambar4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelgambar4MouseClicked
        try {
            // TODO add your handling code here:
            int idGambar = 4;
            new FrmKonten(idGambar, this.namaUser, this.idUser, this.levelUser).setVisible(true);
            FrmBeranda.this.dispose();
        } catch (SQLException ex) {
            Logger.getLogger(FrmBeranda.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_panelgambar4MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        FrmContact contact = new FrmContact(namaUser,idUser,levelUser); 
        contact.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
        FrmBerandaSemua semua = new FrmBerandaSemua(namaUser, idGambar, levelUser);
        semua.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel4MouseClicked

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
            java.util.logging.Logger.getLogger(FrmBeranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmBeranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmBeranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmBeranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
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
                    java.util.logging.Logger.getLogger(FrmBeranda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
                }
                //</editor-fold>

                /* Create and display the form */
                java.awt.EventQueue.invokeLater(new Runnable() {
                    public void run() {
                        // Sediakan data contoh yang valid untuk testing
                        String testUsername = "TestUser";
                        int testIdUser = 99; 
                        int testLevel = 0;   // Level 0 untuk user biasa

                        // Panggil konstruktor yang benar
                        new FrmBeranda(testUsername, testIdUser, testLevel).setVisible(true);
                    }
                });
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel content1;
    private javax.swing.JPanel content2Panel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblGambar1;
    private javax.swing.JLabel lblGambar2;
    private javax.swing.JLabel lblGambar3;
    private javax.swing.JLabel lblGambar4;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel navbarPanel;
    private javax.swing.JPanel panelgambar1;
    private javax.swing.JPanel panelgambar2;
    private javax.swing.JPanel panelgambar3;
    private javax.swing.JPanel panelgambar4;
    // End of variables declaration//GEN-END:variables

    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Controller.BerandaController;
import Model.Beranda;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class FrmBerandaSemua extends javax.swing.JFrame {

    private String namaUser;
    private int idGambar;
    private Beranda data;
    private int levelUser;
    private int idUser;
    
    public FrmBerandaSemua(String namaUser,int idGambar, int levelUser) {
        this.namaUser = namaUser;
        this.idGambar = idGambar;
        this.levelUser = levelUser;
        initComponents();
        setTitle("KAKOST- Temukan kos idamanmu.");
        createProfileMenu(this.levelUser);
        // Set icon aplikasi
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/logoApk.png"));
        setIconImage(icon.getImage());
        jLabel5.setText(namaUser);
        
        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            private Color thumbColor;
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = new Color(100, 100, 255); // Warna handle
                this.trackColor = new Color(240, 240, 240); // Warna latar
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }
        });
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        tampilkanGambar();
        this.setPreferredSize(new Dimension(360, 325));
    }
    
    private void tampilkanGambar() { ///Diclass ini menampilkan
        jPanel4.removeAll();
        jPanel4.setLayout(new GridLayout(0, 4, 20, 20));

        BerandaController bc = new BerandaController();
        List<Beranda> daftar = bc.getAllData();

        for (Beranda b : daftar) {
            byte[] gambarBytes = b.getGambar();
            int idGambar = b.getIdGambar(); 

            if (gambarBytes != null) {
                GambarItem item = new GambarItem();
                item.setPreferredSize(new Dimension(360, 325));

                ImageIcon icon = new ImageIcon(gambarBytes);
                Image img = icon.getImage().getScaledInstance(360, 325, Image.SCALE_SMOOTH);
                item.gambarLabel.setIcon(new ImageIcon(img));

                item.addMouseListener(new MouseAdapter() {
                    @Override
                    
                    public void mouseClicked(MouseEvent e) {
                        BerandaController controller = new BerandaController();
                        Beranda data = controller.getById(idGambar); 

                        if (data != null) {
                            try {
                                new FrmKonten(data.getIdGambar(), namaUser,idUser,levelUser).setVisible(true);
                                FrmBerandaSemua.this.dispose();
                            } catch (SQLException ex) {
                                Logger.getLogger(FrmBerandaSemua.class.getName()).log(Level.SEVERE, null, ex);
                                
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Data tidak ditemukan!");
                        }
                        
                    }
                });

                jPanel4.add(item);
            }
        }

        jPanel4.revalidate();
        jPanel4.repaint();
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
            userPopupMenu.addSeparator(); // Tambahkan garis pemisah agar rapi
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
        kontenPanel = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        jPanel4 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new javax.swing.BoxLayout(mainPanel, javax.swing.BoxLayout.Y_AXIS));

        navbarPanel.setBackground(new java.awt.Color(255, 255, 255));
        navbarPanel.setMinimumSize(new java.awt.Dimension(0, 0));
        navbarPanel.setPreferredSize(new java.awt.Dimension(0, 50));
        navbarPanel.setVerifyInputWhenFocusTarget(false);
        navbarPanel.setLayout(new java.awt.GridLayout(1, 5));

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

        mainPanel.add(navbarPanel);

        kontenPanel.setBackground(new java.awt.Color(255, 255, 255));
        kontenPanel.setPreferredSize(new java.awt.Dimension(0, 650));

        scrollPane.setBackground(new java.awt.Color(255, 255, 255));
        scrollPane.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        scrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        jPanel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jPanel4AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        scrollPane.setViewportView(jPanel4);

        javax.swing.GroupLayout kontenPanelLayout = new javax.swing.GroupLayout(kontenPanel);
        kontenPanel.setLayout(kontenPanelLayout);
        kontenPanelLayout.setHorizontalGroup(
            kontenPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1022, Short.MAX_VALUE)
        );
        kontenPanelLayout.setVerticalGroup(
            kontenPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        mainPanel.add(kontenPanel);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        FrmContact contact = new FrmContact(namaUser,idUser,levelUser); 
        contact.setVisible(true);
       
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jPanel4AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jPanel4AncestorAdded
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jPanel4AncestorAdded

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        // TODO add your handling code here:
        new FrmBeranda(this.namaUser, this.idUser, this.levelUser).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblBackMouseClicked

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
            java.util.logging.Logger.getLogger(FrmBerandaSemua.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmBerandaSemua.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmBerandaSemua.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmBerandaSemua.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                        new FrmBerandaSemua(testUsername, testIdUser, testLevel).setVisible(true);
                    }
                });
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel kontenPanel;
    private javax.swing.JLabel lblBack;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel navbarPanel;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
}

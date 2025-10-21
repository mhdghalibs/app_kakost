/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;

public class ModernImageChooser {
     public static File chooseImageFile(Component parent) {
        // --- 1. MEMBUAT INSTANCE JFileChooser ---
        JFileChooser chooser = new JFileChooser();

        // --- 2. MENGATUR FOLDER DEFAULT ---
        // Mencari folder "Pictures" atau "Screenshots" milik pengguna
        String userHome = System.getProperty("user.home");
        File defaultDir = new File(userHome, "Pictures");
        File screenshotsDir = new File(defaultDir, "Screenshots");
        
        if (screenshotsDir.exists()) {
            chooser.setCurrentDirectory(screenshotsDir);
        } else if (defaultDir.exists()) {
            chooser.setCurrentDirectory(defaultDir);
        }
        // Jika tidak ada, ia akan menggunakan folder default sistem

        // --- 3. MEMFILTER HANYA UNTUK FILE GAMBAR ---
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Image Files", "jpg", "jpeg", "png", "gif", "bmp");
        chooser.setFileFilter(filter);

        // --- 4. MEMBUAT DAN MENAMBAHKAN PANEL PREVIEW ---
        ImagePreviewPanel previewPanel = new ImagePreviewPanel();
        chooser.setAccessory(previewPanel); 
        
        // Tambahkan listener untuk mendeteksi saat file yang dipilih berubah
        chooser.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if (JFileChooser.SELECTED_FILE_CHANGED_PROPERTY.equals(evt.getPropertyName())) {
                    File selectedFile = (File) evt.getNewValue();
                    previewPanel.setImage(selectedFile);
                }
            }
        });
        
        // --- 5. MENAMPILKAN DIALOG ---
        int result = chooser.showOpenDialog(parent);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        } else {
            return null;
        }
    }

    
    private static class ImagePreviewPanel extends JPanel {
        private JLabel imageLabel;
        private final int PREVIEW_SIZE = 500; // Ukuran panel preview (lebar & tinggi)

        public ImagePreviewPanel() {
            setLayout(new BorderLayout());
            setPreferredSize(new Dimension(PREVIEW_SIZE, PREVIEW_SIZE));
            setBorder(BorderFactory.createTitledBorder("Image Preview"));
            
            imageLabel = new JLabel();
            imageLabel.setHorizontalAlignment(JLabel.CENTER);
            add(imageLabel, BorderLayout.CENTER);
        }

        public void setImage(File file) {
            if (file == null) {
                imageLabel.setIcon(null);
                return;
            }

            try {
                ImageIcon icon = new ImageIcon(file.getPath());
                
                // --- Kunci Utama: Scale gambar agar pas di panel preview ---
                if (icon.getIconWidth() > PREVIEW_SIZE || icon.getIconHeight() > PREVIEW_SIZE) {
                    Image img = icon.getImage();
                    // Scale gambar dengan mempertahankan aspect ratio
                    float aspectRatio = (float) icon.getIconWidth() / (float) icon.getIconHeight();
                    int newWidth, newHeight;
                    if (icon.getIconWidth() > icon.getIconHeight()) {
                        newWidth = PREVIEW_SIZE;
                        newHeight = (int) (newWidth / aspectRatio);
                    } else {
                        newHeight = PREVIEW_SIZE;
                        newWidth = (int) (newHeight * aspectRatio);
                    }
                    Image scaledImg = img.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
                    imageLabel.setIcon(new ImageIcon(scaledImg));
                } else {
                    imageLabel.setIcon(icon);
                }
            } catch (Exception e) {
                // Jika file bukan gambar atau terjadi error, kosongkan preview
                imageLabel.setIcon(null);
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        
        try {
            // "Nimbus" memberikan tampilan yang bersih dan modern
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Buat frame sederhana untuk tombol
        JFrame frame = new JFrame("Test Modern File Chooser");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50));
        
        JButton openButton = new JButton("Pilih Gambar...");
        openButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        openButton.addActionListener(e -> {
            // Panggil method kita
            File selectedFile = chooseImageFile(frame);
            
            if (selectedFile != null) {
                JOptionPane.showMessageDialog(frame,
                    "Anda memilih file:\n" + selectedFile.getAbsolutePath(),
                    "File Terpilih",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame,
                    "Anda tidak memilih file apapun.",
                    "Dibatalkan",
                    JOptionPane.WARNING_MESSAGE);
            }
        });
        
        frame.add(openButton);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

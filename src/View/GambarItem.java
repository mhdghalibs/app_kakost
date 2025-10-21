/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author USER
 */
import javax.swing.*;
import java.awt.*;

public class GambarItem extends JPanel {
    public JLabel gambarLabel;

    public GambarItem() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(243, 197));
        gambarLabel = new JLabel();
        gambarLabel.setHorizontalAlignment(JLabel.CENTER);
        add(gambarLabel, BorderLayout.CENTER);
    }
}

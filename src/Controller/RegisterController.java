
package Controller;

import Model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class RegisterController {
    public static boolean register(User user) {
        try {
            Connection conn = koneksi.GetConnection();
            String query = "INSERT INTO user (email, phone, username, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, user.getEmail());
            pst.setString(2, user.getPhone());
            pst.setString(3, user.getUsername());
            pst.setString(4, user.getPassword());

            int rowsInserted = pst.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mendaftar: " + e.getMessage());
            return false;
        }
    }
}


package Controller;

import Model.User; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class LoginController {
    public User authenticate(String username, String password) {
        
        String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
        
        try (Connection conn = koneksi.GetConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {   
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id_user"));
                    user.setUsername(rs.getString("username"));
                    user.setLevel(rs.getInt("level"));
                    user.setEmail(rs.getString("email"));
                    user.setPhone(rs.getString("phone")); 
                    return user;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Login gagal: Terjadi kesalahan pada database.\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return null;
    }
}

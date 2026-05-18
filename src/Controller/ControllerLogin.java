package Controller;

import Connection.Connector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import View.LoginPage;
import View.MenuPage;
import com.mysql.cj.jdbc.JdbcPreparedStatement;

public class ControllerLogin {
    LoginPage page;
    
    public ControllerLogin(LoginPage page) {
        this.page = page;
    }
    
    public void login() {
        String username = page.getInputUsername();
        String password = page.getInputPassword();
        
        // VALIDASI KOSONG
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Username dan Password tidak boleh kosong");
            return;
        }
        
        try {
            Connection conn = Connector.getConnection();
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            
            // JIKA LOGIN BERHASIL
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Login Berhasil");
                page.dispose();
                new MenuPage(username);
            } else {
                JOptionPane.showMessageDialog(null, "Username atau Password salah!");       
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

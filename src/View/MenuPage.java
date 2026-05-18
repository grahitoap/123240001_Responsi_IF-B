package View;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MenuPage extends JFrame {
    JLabel header;
    
    JButton tombolMahasiswa = new JButton("Data Mahasiswa");
    JButton tombolDosen = new JButton("Data Dosen");
    JButton tombolLogout = new JButton("Logout");
    
    public MenuPage(String username) {
        setTitle("Menu Utama");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
        
        header = new JLabel("Selamat Datang, " + username + "!");
        
        add(header);
        add(tombolMahasiswa);
        add(tombolDosen);
        add(tombolLogout);
        
        header.setBounds(100, 30, 250, 30);
        
        tombolMahasiswa.setBounds(100, 80, 180, 35);
        tombolDosen.setBounds(100, 130, 180, 35);
        tombolLogout.setBounds(100, 180, 180, 35);
        
        // Tombol Mahasiswa
        tombolMahasiswa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MahasiswaPage(username);
            }
        });
        
        // Tombol Logout
        tombolLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginPage();
            }
        });
    }
}

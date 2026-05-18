package View;

import Controller.ControllerLogin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LoginPage extends JFrame {
    ControllerLogin controller;
    JLabel header = new JLabel("LOGIN");
    JLabel labelUsername = new JLabel("Username");
    JTextField inputUsername = new JTextField();
    JLabel labelPassword = new JLabel("Password");
    JPasswordField inputPassword = new JPasswordField();
    JButton tombolLogin = new JButton("Login");
    
    public LoginPage() {
        setTitle("Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
        
        add(header);
        add(labelUsername);
        add(inputUsername);
        add(labelPassword);
        add(inputPassword);
        add(tombolLogin);
        
        header.setBounds(170, 20, 100, 30);
        labelUsername.setBounds(40, 70, 100, 20);
        inputUsername.setBounds(40, 95, 200, 35);
        labelPassword.setBounds(40, 140, 100, 20);
        inputPassword.setBounds(40, 165, 300,35);
        tombolLogin.setBounds(40, 215, 300, 35);
        
        controller = new ControllerLogin(this);
        
        tombolLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.login();
            }
        });
    }
    
    public String getInputUsername() {
        return inputUsername.getText();
    }
    
    public String getInputPassword() {
        return String.valueOf(inputPassword.getPassword());
    }
}

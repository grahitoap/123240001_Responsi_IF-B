package View;

import Controller.ControllerMahasiswa;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MahasiswaPage extends JFrame{
    ControllerMahasiswa controller;
    JLabel header;
    JLabel labelNama = new JLabel("Nama");
    JLabel labelNIM = new JLabel("NIM");
    JLabel labelAngkatan = new JLabel("Angkatan");
    JLabel labelCari = new JLabel("Cari");
    
    JTextField inputNama = new JTextField();
    JTextField inputNIM = new JTextField();
    JTextField inputAngkatan = new JTextField();
    JTextField inputCari = new JTextField();
    
    JButton tombolTambah = new JButton("Tambah");
    JButton tombolEdit = new JButton("Edit");
    JButton tombolHapus = new JButton("Hapus");
    JButton tombolCari = new JButton("Cari");
    JButton tombolKembali = new JButton("Tambah");
    
    JTable table;
    
    DefaultTableModel tableModel;
    String[] namaKolom = {"ID", "Nama", "NIM", "Angkatan"};
    
    public KendaraanPage(String Username) {
        setTitle("Data Kendaraan");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
        header = new JLabel("Data Kendaraan");
        add(header);
        add(labelNama);
        add(inputNama);
        add(labelNIM);
        add(inputNIM);
        add(labelAngkatan);
        add(inputAngkatan);
        add(labelCari);
        add(inputCari);
        add(tombolTambah);
        add(tombolEdit);
        add(tombolHapus);
        add(tombolCari);
        add(tombolKembali);
    }
}

package Controller;

import Connection.Connector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import View.MahasiswaPage;

public class ControllerMahasiswa {
    MahasiswaPage page;
    
    public ControllerMahasiswa(MahasiswaPage page) {
        this.page = page;
    }
    
    // SHOW DATA
    public void showData() {
        DefaultTableModel model = page.getTableModel();
        model.setRowCount(0);
        
        try {
            Connection conn = Connector.getConnection();
            String query = "SELECT * FROM mahasiswa";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nim"),
                    rs.getString("angkatan")
                };
                
                model.addRow(row);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    
    // INSERT
    public void insertMahasiswa() {
        String nama = page.getInputNama();
        int nim = page.getInputNIM();
        
        if (nama.isEmpty() || nim.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Semua field harus diisi");
            return;
        }
        
        try {
            Connection conn = Connector.getConnection();
            String query = "INSERT INTO mahasiswa VALUES (NULL, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setString(1, nama);
            ps.setString(2, nim);
            ps.setString(3, angkatan);
            
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
            showData();
            
            page.clearForm();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // EDIT
    public void editMahasiswa() {
        int selectedRow = page.getTableMahaiswa().getSelectedRow();
        if (SelectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Pilih data dulu");
            return;
        }
        
        int id = Integer.parseInt(
            page.getTableModel().getValueAt(selectedRow, 0).toString()
        );
        
        String nama = page.getInputNama();
        int nim = page.getInputNIM();
        String angkatan = page.getInputAngkatan();
        
        try {
            Connection conn = Connector.getConnection();
            String query = "UPDATE mahasiswa SET nama=?, nim =? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setString(1, nama);
            ps.setString(2, nim);
            ps.setString(3, angkatan);
            ps.setInt(3, id);
            
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diupdate");
            
            showData();
            page.clearForm();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // DELETE
    public void deleteMahasiswa() {
        int selectedRow = page.getTableMahasiswa().getSelectedRow();
        if (SelectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Pilih data dulu");
            return;
        }
        
        int id = Integer.parseInt(
            page.getTableModel().getValueAt(selectedRow, 0).toString()
        );
        
        String nama = page.getInputNama();
        int nim = page.getInputNIM();
        
        try {
            Connection conn = Connector.getConnection();
            String query = "DELETE FROM mahasiswa WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
           
            ps.setInt(1, id);
            
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
            
            showData();
            page.clearForm();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

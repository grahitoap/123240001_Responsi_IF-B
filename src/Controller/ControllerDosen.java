package Controller;

import Connection.Connector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import View.DosenPage;

public class ControllerDosen {
    DosenPage page;
    
    public ControllerDosen(DosenPage page) {
        this.page = page;
    }
    
    // SHOW DATA
    public void showData() {
        DefaultTableModel model = page.getTableModel();
        model.setRowCount(0);
        
        try {
            Connection conn = Connector.getConnection();
            String query = "SELECT * FROM dosen";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nidn")
                };
                
                model.addRow(row);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    
    // INSERT
    public void insertDosen() {
        String nama = page.getInputNama();
        String nidn = page.getInputNIDN();
        
        if (nama.isEmpty() || nidn.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Semua field harus diisi");
            return;
        }
        
        try {
            Connection conn = Connector.getConnection();
            String query = "INSERT INTO dosen VALUES (NULL, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setString(1, nama);
            ps.setString(2, nidn);
            
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
            showData();
            
            page.clearForm();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // EDIT
    public void editDosen() {
        int selectedRow = page.getTableDosen().getSelectedRow();
        if (SelectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Pilih data dulu");
            return;
        }
        
        int id = Integer.parseInt(
            page.getTableModel().getValueAt(selectedRow, 0).toString()
        );
        
        String nama = page.getInputNama();
        String nidn = page.getInputNIDN();
        
        try {
            Connection conn = Connector.getConnection();
            String query = "UPDATE dosen SET nama=?, nidn =? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setString(1, nama);
            ps.setString(2, nidn);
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
    public void deleteDosen() {
        int selectedRow = page.getTableDosen().getSelectedRow();
        if (SelectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Pilih data dulu");
            return;
        }
        
        int id = Integer.parseInt(
            page.getTableModel().getValueAt(selectedRow, 0).toString()
        );
        
        String nama = page.getInputNama();
        String nidn = page.getInputNIDN();
        
        try {
            Connection conn = Connector.getConnection();
            String query = "DELETE FROM dosen WHERE id=?";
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

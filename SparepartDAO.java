import java.sql.*;

public class SparepartDAO {
    public static void simpan(Sparepart s) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO sparepart (kode, nama, harga, stok, stok_min) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

          stmt.setString(1, s.getKode());
            stmt.setString(2, s.getNama());
            stmt.setDouble(3, s.getHarga());
            stmt.setInt(4, s.getStok());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal simpan sparepart: " + e.getMessage());
        }
    }
}
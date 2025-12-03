import java.sql.*;

public class KendaraanDAO {
    public static void simpan(Kendaraan k) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO kendaraan (nopol, tipe, tahun, id_pelanggan) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, k.getNopol());
            stmt.setString(2, k.getTipe());
            stmt.setInt(3, k.getTahun());
            stmt.setString(4, k.getPemilik().getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal simpan kendaraan: " + e.getMessage());
        }
    }
}

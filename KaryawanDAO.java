import java.sql.*;

public class KaryawanDAO {
    public static void simpan(Karyawan k) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO karyawan (id, nama, spesialisasi) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, k.getId());
            stmt.setString(2, k.getNama());
            stmt.setString(3, k.getSpesialisasi());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal simpan karyawan: " + e.getMessage());
        }
    }
}

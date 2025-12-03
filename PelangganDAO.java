import java.sql.*;

public class PelangganDAO {
    public static void simpan(Pelanggan p) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO pelanggan (id, nama, kontak, poin_loyalty) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getId());
            stmt.setString(2, p.getNama());
            stmt.setString(3, p.getKontak());
            stmt.setInt(4, p.getPoinLoyalty());
            stmt.executeUpdate();
            System.out.println("Pelanggan berhasil disimpan ke database.");
        } catch (SQLException e) {
            System.out.println("Gagal simpan pelanggan: " + e.getMessage());
        }
    }
}


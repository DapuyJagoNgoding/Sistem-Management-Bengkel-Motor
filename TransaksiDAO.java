import java.sql.*;

public class TransaksiDAO {
    public static void simpan(Transaksi t) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO transaksi (id, id_servis, total_bayar, metode, diskon, catatan, tanggal) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, t.getId());
            stmt.setString(2, t.getServis().getId());
            stmt.setDouble(3, t.getTotalBayar());
            stmt.setString(4, t.getMetode().toString());
            stmt.setDouble(5, t.getDiskonPersen());
            stmt.setString(6, t.getCatatan());
            stmt.setDate(7, java.sql.Date.valueOf(t.getTanggal()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal simpan transaksi: " + e.getMessage());
        }
    }
}
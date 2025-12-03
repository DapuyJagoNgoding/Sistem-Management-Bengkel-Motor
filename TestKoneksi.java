import java.sql.*;

public class TestKoneksi {
    public static void main(String[] args) {
        try (Connection conn = Database.getConnection()) {
            System.out.println("✅ Koneksi ke database berhasil!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal koneksi: " + e.getMessage());
        }
    }
}

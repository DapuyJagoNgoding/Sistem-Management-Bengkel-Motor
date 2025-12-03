import java.sql.*;

public class ServisDAO {
    public static void simpan(Servis s) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO servis (id, nopol, jenis_servis, estimasi_biaya, estimasi_menit, status, id_mekanik, tanggal) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, s.getId());
            stmt.setString(2, s.getKendaraan().getNopol());
            stmt.setString(3, s.getJenisServis());
            stmt.setDouble(4, s.getEstimasiBiaya());
            stmt.setInt(5, s.getEstimasiMenit());
            stmt.setString(6, s.getStatus().toString());
            stmt.setString(7, s.getMekanik().getId());
            stmt.setDate(8, java.sql.Date.valueOf(s.getTanggal()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal simpan servis: " + e.getMessage());
        }
    }
}


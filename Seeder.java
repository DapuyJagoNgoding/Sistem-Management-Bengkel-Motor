import java.time.LocalDate;

public class Seeder {
    public static void seed(SistemBengkel s) {
        Pelanggan p1 = s.tambahPelanggan("Daffa", "0812-xxx");
        Pelanggan p2 = s.tambahPelanggan("Akmal", "0813-yyy");

        s.tambahKendaraan("B1234CD", "Scooter 125", 2021, p1.getId());
        s.tambahKendaraan("F9876GH", "Sport 150", 2019, p2.getId());

        s.tambahSparepart("OLI01", "Oli 10W-40", 85000, 5, 20);
        s.tambahSparepart("SPK01", "Busi Iridium", 120000, 3, 10);
        s.tambahSparepart("BRK01", "Kampas Rem", 90000, 4, 8);

        Karyawan m1 = s.tambahKaryawan("Rudi", "Mesin");
        Karyawan m2 = s.tambahKaryawan("Beni", "Kelistrikan");

        m1.tambahJadwal(new JadwalKerja(LocalDate.now(), Shift.PAGI));
        m2.tambahJadwal(new JadwalKerja(LocalDate.now(), Shift.SIANG));

        Servis sv1 = s.buatServis("B1234CD", "Ganti oli + cek umum", 150000, 45, m1.getId());
        s.pakaiSparepartUntukServis(sv1.getId(), "OLI01", 1);

        s.ubahStatusServis(sv1.getId(), StatusServis.SELESAI);
        s.buatTransaksi(sv1.getId(), MetodeBayar.QRIS, 0, "Pembayaran QRIS");

        s.buatBooking(p1.getId(), "B1234CD", LocalDate.now().plusDays(3), "Tune up ringan");
    }
}

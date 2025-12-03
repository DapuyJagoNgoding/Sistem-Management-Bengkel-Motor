import java.util.*;

public class Karyawan {
    private static int SEQ = 1;
    private final String id;
    private final String nama;
    private final String spesialisasi;
    private final List<JadwalKerja> jadwal = new ArrayList<>();
    private int pekerjaanDiambil = 0;
    private int pekerjaanSelesai = 0;

    public Karyawan(String nama, String spesialisasi) {
        this.id = "KRY" + (SEQ++);
        this.nama = nama;
        this.spesialisasi = spesialisasi;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getSpesialisasi() { return spesialisasi; }

    public void tambahJadwal(JadwalKerja j) { jadwal.add(j); }
    public List<JadwalKerja> getJadwal() { return jadwal; }

    public void tambahPekerjaan() { pekerjaanDiambil++; }
    public void tambahPekerjaanSelesai() { pekerjaanSelesai++; }

    public double hitungInsentif() {
        // contoh sederhana: 10.000 per servis selesai
        return pekerjaanSelesai * 10_000.0;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s), jadwal=%d, job: %d selesai: %d, insentif=%.0f",
                id, nama, spesialisasi, jadwal.size(), pekerjaanDiambil, pekerjaanSelesai, hitungInsentif());
    }
}

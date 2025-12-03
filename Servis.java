import java.time.LocalDate;
import java.util.*;

public class Servis {
    private static int SEQ = 1;
    private final String id;
    private final Kendaraan kendaraan;
    private final String jenisServis;
    private final double estimasiBiaya;
    private final int estimasiMenit;
    private StatusServis status = StatusServis.ANTRI;
    private final Karyawan mekanik;
    private final LocalDate tanggal = LocalDate.now();
    private final List<ItemServis> sparepartsDigunakan = new ArrayList<>();

    public Servis(Kendaraan kendaraan, String jenisServis, double estimasiBiaya, int estimasiMenit, Karyawan mekanik) {
        this.id = "SV" + (SEQ++);
        this.kendaraan = kendaraan;
        this.jenisServis = jenisServis;
        this.estimasiBiaya = estimasiBiaya;
        this.estimasiMenit = estimasiMenit;
        this.mekanik = mekanik;
    }

    public String getId() { return id; }
    public Kendaraan getKendaraan() { return kendaraan; }
    public String getJenisServis() { return jenisServis; }
    public double getEstimasiBiaya() { return estimasiBiaya; }
    public int getEstimasiMenit() { return estimasiMenit; }
    public StatusServis getStatus() { return status; }
    public void setStatus(StatusServis status) { this.status = status; }
    public Karyawan getMekanik() { return mekanik; }
    public LocalDate getTanggal() { return tanggal; }
    public List<ItemServis> getSparepartsDigunakan() { return sparepartsDigunakan; }

    public double totalSparepart() {
        double sum = 0;
        for (ItemServis it : sparepartsDigunakan) {
            sum += it.getSparepart().getHarga() * it.getQty();
        }
        return sum;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s, biaya=%.0f, %d menit, status=%s, mekanik=%s",
                id, kendaraan.getNopol(), jenisServis, estimasiBiaya, estimasiMenit, status, mekanik.getNama());
    }
}

import java.time.LocalDate;
import java.util.*;

public class Kendaraan {
    private final String nopol;
    private final String tipe;
    private final int tahun;
    private final Pelanggan pemilik;
    private final List<Servis> riwayatServis = new ArrayList<>();
    private LocalDate tglPerawatanBerikutnya;

    public Kendaraan(String nopol, String tipe, int tahun, Pelanggan pemilik) {
        this.nopol = nopol;
        this.tipe = tipe;
        this.tahun = tahun;
        this.pemilik = pemilik;
    }

    public String getNopol() { return nopol; }
    public String getTipe() { return tipe; }
    public int getTahun() { return tahun; }
    public Pelanggan getPemilik() { return pemilik; }
    public List<Servis> getRiwayatServis() { return riwayatServis; }

    public LocalDate getTglPerawatanBerikutnya() { return tglPerawatanBerikutnya; }
    public void setTglPerawatanBerikutnya(LocalDate d) { this.tglPerawatanBerikutnya = d; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%d) pemilik=%s", nopol, tipe, tahun, pemilik.getNama());
    }
}

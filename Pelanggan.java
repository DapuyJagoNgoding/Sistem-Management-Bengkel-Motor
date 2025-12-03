import java.util.*;

public class Pelanggan {
    private static int SEQ = 1;
    private final String id;
    private final String nama;
    private final String kontak;
    private final List<Kendaraan> kendaraan = new ArrayList<>();
    private int poinLoyalty = 0;

    public Pelanggan(String nama, String kontak) {
        this.id = "PLG" + (SEQ++);
        this.nama = nama;
        this.kontak = kontak;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getKontak() { return kontak; }
    public List<Kendaraan> getKendaraan() { return kendaraan; }

    public int getPoinLoyalty() { return poinLoyalty; }
    public void tambahPoinLoyalty(int poin) { this.poinLoyalty += Math.max(0, poin); }

    @Override
    public String toString() {
        return String.format("[%s] %s, kontak=%s, poin=%d, kendaraan=%d",
                id, nama, kontak, poinLoyalty, kendaraan.size());
    }
}

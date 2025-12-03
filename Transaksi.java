import java.time.LocalDate;

public class Transaksi {
    private static int SEQ = 1;
    private final String id;
    private final Servis servis;
    private final double totalBayar;
    private final MetodeBayar metode;
    private final double diskonPersen;
    private final String catatan;
    private final LocalDate tanggal = LocalDate.now();

    public Transaksi(Servis servis, double totalBayar, MetodeBayar metode, double diskonPersen, String catatan) {
        this.id = "TRX" + (SEQ++);
        this.servis = servis;
        this.totalBayar = totalBayar;
        this.metode = metode;
        this.diskonPersen = diskonPersen;
        this.catatan = catatan;
    }

    public String getId() { return id; }
    public Servis getServis() { return servis; }
    public double getTotalBayar() { return totalBayar; }
    public MetodeBayar getMetode() { return metode; }
    public double getDiskonPersen() { return diskonPersen; }
    public String getCatatan() { return catatan; }
    public LocalDate getTanggal() { return tanggal; }

    @Override
    public String toString() {
        return String.format("[%s] %s total=%.0f metode=%s diskon=%.1f%% %s",
                id, servis.getId(), totalBayar, metode, diskonPersen, catatan == null ? "" : catatan);
    }
}

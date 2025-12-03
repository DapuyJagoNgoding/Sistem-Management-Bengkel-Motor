import java.time.LocalDate;

public class Booking {
    private static int SEQ = 1;
    private final String id;
    private final Pelanggan pelanggan;
    private final Kendaraan kendaraan;
    private final LocalDate tanggal;
    private final String jenisServis;

    public Booking(Pelanggan pelanggan, Kendaraan kendaraan, LocalDate tanggal, String jenisServis) {
        this.id = "BKG" + (SEQ++);
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.tanggal = tanggal;
        this.jenisServis = jenisServis;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) %s pada %s",
                id, pelanggan.getNama(), kendaraan.getNopol(), jenisServis, tanggal);
    }
}

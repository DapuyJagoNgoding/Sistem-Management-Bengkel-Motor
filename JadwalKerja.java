import java.time.LocalDate;

public class JadwalKerja {
    private final LocalDate tanggal;
    private final Shift shift;

    public JadwalKerja(LocalDate tanggal, Shift shift) {
        this.tanggal = tanggal;
        this.shift = shift;
    }

    public LocalDate getTanggal() { return tanggal; }
    public Shift getShift() { return shift; }

    @Override
    public String toString() {
        return String.format("%s - %s", tanggal, shift);
    }
}

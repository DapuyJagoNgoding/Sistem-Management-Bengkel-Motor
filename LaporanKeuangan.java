public class LaporanKeuangan {
    private final double pendapatan;
    private final int jumlahServis;
    private final int penjualanSparepartQty;

    public LaporanKeuangan(double pendapatan, int jumlahServis, int penjualanSparepartQty) {
        this.pendapatan = pendapatan;
        this.jumlahServis = jumlahServis;
        this.penjualanSparepartQty = penjualanSparepartQty;
    }

    @Override
    public String toString() {
        return String.format("Pendapatan: %.0f | Servis: %d | Sparepart terjual (qty): %d",
                pendapatan, jumlahServis, penjualanSparepartQty);
    }
}

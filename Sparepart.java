public class Sparepart {
    private final String kode;
    private final String nama;
    private final double harga;
    private final int stokMinimal;
    private int stok;

    public Sparepart(String kode, String nama, double harga, int stokMinimal, int stokAwal) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stokMinimal = stokMinimal;
        this.stok = Math.max(0, stokAwal);
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    public void tambahStok(int qty) { this.stok += Math.max(0, qty); }

    public boolean kurangiStok(int qty) {
        if (qty <= 0 || qty > stok) return false;
        stok -= qty;
        return true;
    }

    public boolean isMenipis() { return stok <= stokMinimal; }

    @Override
    public String toString() {
        return String.format("[%s] %s, harga=%.0f, stok=%d%s",
                kode, nama, harga, stok, isMenipis() ? " (MENIPIS)" : "");
    }
}

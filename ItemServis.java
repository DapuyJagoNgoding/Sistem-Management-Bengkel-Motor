public class ItemServis {
    private final Sparepart sparepart;
    private final int qty;

    public ItemServis(Sparepart sparepart, int qty) {
        this.sparepart = sparepart;
        this.qty = qty;
    }

    public Sparepart getSparepart() { return sparepart; }
    public int getQty() { return qty; }
}

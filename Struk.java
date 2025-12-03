public class Struk {
    public static void cetak(Transaksi transaksi) {
        Servis servis = transaksi.getServis();
        Kendaraan kendaraan = servis.getKendaraan();
        Pelanggan pelanggan = kendaraan.getPemilik();

        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        System.out.println("ID Transaksi : " + transaksi.getId());
        System.out.println("Tanggal      : " + transaksi.getTanggal());
        System.out.println("--------------------------------------");
        System.out.println("Pelanggan    : " + pelanggan.getNama());
        System.out.println("Kontak       : " + pelanggan.getKontak());
        System.out.println("Kendaraan    : " + kendaraan.getNopol() + " - " + kendaraan.getTipe());
        System.out.println("Jenis Servis : " + servis.getJenisServis());
        System.out.println("Mekanik      : " + servis.getMekanik().getNama());
        System.out.println("Biaya Servis : Rp " + (int) servis.getEstimasiBiaya());

        double totalSparepart = servis.totalSparepart();
        System.out.println("Sparepart    : Rp " + (int) totalSparepart);
        System.out.println("Diskon       : " + transaksi.getDiskonPersen() + "%");
        System.out.println("Total Bayar  : Rp " + (int) transaksi.getTotalBayar());
        System.out.println("Metode Bayar : " + transaksi.getMetode());
        System.out.println("Catatan      : " + transaksi.getCatatan());
        System.out.println("--------------------------------------");
        System.out.println("Terima kasih atas kunjungan Anda!");
        System.out.println("======================================\n");
    }
}

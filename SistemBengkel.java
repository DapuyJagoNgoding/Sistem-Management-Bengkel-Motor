import java.util.*;
import java.time.*;

public class SistemBengkel {
    private final String namaBengkel;

    // Master data
    private final Map<String, Pelanggan> pelangganById = new HashMap<>();
    private final Map<String, Kendaraan> kendaraanByNopol = new HashMap<>();
    private final Map<String, Sparepart> sparepartByKode = new HashMap<>();
    private final Map<String, Karyawan> karyawanById = new HashMap<>();

    // Operasional
    private final List<Servis> daftarServis = new ArrayList<>();
    private final List<Transaksi> daftarTransaksi = new ArrayList<>();
    private final List<Booking> daftarBooking = new ArrayList<>();

    public SistemBengkel(String namaBengkel) {
        this.namaBengkel = namaBengkel;
    }

    // ========== Pelanggan ==========
    public Pelanggan tambahPelanggan(String nama, String kontak) {
        Pelanggan p = new Pelanggan(nama, kontak);
        pelangganById.put(p.getId(), p);
        return p;
    }

    public Pelanggan cariPelangganById(String id) {
        return pelangganById.get(id);
    }

    public List<Pelanggan> listPelanggan() {
        return new ArrayList<>(pelangganById.values());
    }

    // ========== Kendaraan ==========
    public Kendaraan tambahKendaraan(String nopol, String tipe, int tahun, String idPelanggan) {
        Pelanggan pemilik = pelangganById.get(idPelanggan);
        if (pemilik == null) throw new IllegalArgumentException("Pelanggan tidak ditemukan");
        Kendaraan k = new Kendaraan(nopol, tipe, tahun, pemilik);
        kendaraanByNopol.put(nopol, k);
        pemilik.getKendaraan().add(k);
        return k;
    }

    public Kendaraan cariKendaraan(String nopol) {
        return kendaraanByNopol.get(nopol);
    }

    public List<Kendaraan> listKendaraan() {
        return new ArrayList<>(kendaraanByNopol.values());
    }

    // ========== Sparepart ==========
    public Sparepart tambahSparepart(String kode, String nama, double harga, int stokMin, int stokAwal) {
        Sparepart s = new Sparepart(kode, nama, harga, stokMin, stokAwal);
        sparepartByKode.put(kode, s);
        return s;
    }

    public Sparepart cariSparepart(String kode) {
        return sparepartByKode.get(kode);
    }

    public List<Sparepart> listSparepart() {
        return new ArrayList<>(sparepartByKode.values());
    }

    // ========== Karyawan ==========
    public Karyawan tambahKaryawan(String nama, String spesialisasi) {
        Karyawan k = new Karyawan(nama, spesialisasi);
        karyawanById.put(k.getId(), k);
        return k;
    }

    public Karyawan cariKaryawan(String id) { return karyawanById.get(id); }

    public List<Karyawan> listKaryawan() { return new ArrayList<>(karyawanById.values()); }

    // ========== Servis ==========
    public Servis buatServis(String nopol, String jenisServis, double estimasiBiaya, int estimasiMenit, String idMekanik) {
        Kendaraan kendaraan = kendaraanByNopol.get(nopol);
        if (kendaraan == null) throw new IllegalArgumentException("Kendaraan tidak ditemukan");
        Karyawan mekanik = karyawanById.get(idMekanik);
        if (mekanik == null) throw new IllegalArgumentException("Karyawan tidak ditemukan");
        Servis s = new Servis(kendaraan, jenisServis, estimasiBiaya, estimasiMenit, mekanik);
        daftarServis.add(s);
        kendaraan.getRiwayatServis().add(s);
        mekanik.tambahPekerjaan();
        return s;
    }

    public List<Servis> listServis() { return new ArrayList<>(daftarServis); }

    public void ubahStatusServis(String idServis, StatusServis status) {
        Servis s = daftarServis.stream().filter(x -> x.getId().equals(idServis)).findFirst().orElse(null);
        if (s == null) throw new IllegalArgumentException("Servis tidak ditemukan");
        s.setStatus(status);
        if (status == StatusServis.SELESAI) {
            s.getKendaraan().setTglPerawatanBerikutnya(LocalDate.now().plusMonths(3));
            s.getMekanik().tambahPekerjaanSelesai();
        }
    }

    // ========== Transaksi ==========
    public Transaksi buatTransaksi(String idServis, MetodeBayar metode, double diskonPersen, String catatan) {
        Servis s = daftarServis.stream().filter(x -> x.getId().equals(idServis)).findFirst().orElse(null);
        if (s == null) throw new IllegalArgumentException("Servis tidak ditemukan");
        double totalSparepart = s.totalSparepart();
        double subtotal = s.getEstimasiBiaya() + totalSparepart;
        double diskon = subtotal * (diskonPersen / 100.0);
        double total = Math.max(0, subtotal - diskon);
        Transaksi t = new Transaksi(s, total, metode, diskonPersen, catatan);
        daftarTransaksi.add(t);
        // Loyalty: 1 poin per 50 ribu
        int poin = (int) Math.floor(total / 50_000.0);
        s.getKendaraan().getPemilik().tambahPoinLoyalty(poin);
        return t;
    }

    public List<Transaksi> listTransaksi() { return new ArrayList<>(daftarTransaksi); }

    // ========== Booking ==========
    public Booking buatBooking(String idPelanggan, String nopol, LocalDate tanggal, String jenisServis) {
        Pelanggan p = pelangganById.get(idPelanggan);
        Kendaraan k = kendaraanByNopol.get(nopol);
        if (p == null) throw new IllegalArgumentException("Pelanggan tidak ditemukan");
        if (k == null) throw new IllegalArgumentException("Kendaraan tidak ditemukan");
        Booking b = new Booking(p, k, tanggal, jenisServis);
        daftarBooking.add(b);
        return b;
    }

    public List<Booking> listBooking() { return new ArrayList<>(daftarBooking); }

    // ========== Inventaris movement ==========
    public boolean pakaiSparepartUntukServis(String idServis, String kodeSparepart, int qty) {
        Servis s = daftarServis.stream().filter(x -> x.getId().equals(idServis)).findFirst().orElse(null);
        Sparepart spare = sparepartByKode.get(kodeSparepart);
        if (s == null || spare == null) throw new IllegalArgumentException("Servis/Sparepart tidak ditemukan");
        if (qty <= 0) throw new IllegalArgumentException("Qty tidak valid");
        if (!spare.kurangiStok(qty)) return false;
        s.getSparepartsDigunakan().add(new ItemServis(spare, qty));
        return true;
    }

    // ========== Analitik sederhana ==========
    public LaporanKeuangan ringkasKeuangan(LocalDate dari, LocalDate sampai) {
        double pendapatan = 0;
        for (Transaksi t : daftarTransaksi) {
            if (!t.getTanggal().isBefore(dari) && !t.getTanggal().isAfter(sampai)) {
                pendapatan += t.getTotalBayar();
            }
        }
        int jumlahServis = (int) daftarServis.stream()
                .filter(s -> !s.getTanggal().isBefore(dari) && !s.getTanggal().isAfter(sampai))
                .count();
        int penjualanSparepart = daftarServis.stream()
                .filter(s -> !s.getTanggal().isBefore(dari) && !s.getTanggal().isAfter(sampai))
                .mapToInt(s -> s.getSparepartsDigunakan().stream().mapToInt(ItemServis::getQty).sum())
                .sum();
        return new LaporanKeuangan(pendapatan, jumlahServis, penjualanSparepart);
    }

    public List<Sparepart> stokMenipis() {
        List<Sparepart> res = new ArrayList<>();
        for (Sparepart s : sparepartByKode.values()) {
            if (s.isMenipis()) res.add(s);
        }
        return res;
    }

    public String getNamaBengkel() { return namaBengkel; }
}

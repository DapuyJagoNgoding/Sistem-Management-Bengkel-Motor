import java.util.*;
import java.time.*;

public class MenuInteraktif {
    private final SistemBengkel sistem;
    private final Scanner sc = new Scanner(System.in);

    public MenuInteraktif(SistemBengkel sistem) {
        this.sistem = sistem;
    }

    public void run() {
        while (true) {
            System.out.println("\n=== " + sistem.getNamaBengkel() + " ===");
            System.out.println("1. Manajemen Pelanggan & Kendaraan");
            System.out.println("2. Servis & Status");
            System.out.println("3. Sparepart & Inventaris");
            System.out.println("4. Transaksi & Pembayaran");
            System.out.println("5. Karyawan & Jadwal");
            System.out.println("6. Booking & Reminder");
            System.out.println("7. Laporan & Analitik");
            System.out.println("8. Lihat stok menipis");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            String in = sc.nextLine().trim();
            try {
                switch (in) {
                    case "1": menuPelangganKendaraan(); break;
                    case "2": menuServis(); break;
                    case "3": menuSparepart(); break;
                    case "4": menuTransaksi(); break;
                    case "5": menuKaryawan(); break;
                    case "6": menuBookingReminder(); break;
                    case "7": menuLaporan(); break;
                    case "8": tampilStokMenipis(); break;
                    case "0": System.out.println("Sampai jumpa!"); return;
                    default: System.out.println("Pilihan tidak dikenal.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void menuPelangganKendaraan() {
        System.out.println("\n-- Pelanggan & Kendaraan --");
        System.out.println("1. Tambah pelanggan");
        System.out.println("2. Lihat pelanggan");
        System.out.println("3. Tambah kendaraan");
        System.out.println("4. Lihat kendaraan");
        System.out.println("5. Lihat riwayat servis kendaraan");
        System.out.print("Pilihan: ");
        String p = sc.nextLine().trim();
        switch (p) {
            case "1":
                System.out.print("Nama: "); String nama = sc.nextLine();
                System.out.print("Kontak: "); String kontak = sc.nextLine();
                Pelanggan pel = sistem.tambahPelanggan(nama, kontak);
                System.out.println("Pelanggan dibuat: " + pel);
                break;
            case "2":
                sistem.listPelanggan().forEach(System.out::println);
                break;
            case "3":
                System.out.print("ID pelanggan: "); String idp = sc.nextLine();
                System.out.print("Nopol: "); String nopol = sc.nextLine();
                System.out.print("Tipe: "); String tipe = sc.nextLine();
                System.out.print("Tahun: "); int tahun = Integer.parseInt(sc.nextLine());
                Kendaraan k = sistem.tambahKendaraan(nopol, tipe, tahun, idp);
                System.out.println("Kendaraan ditambahkan: " + k);
                break;
            case "4":
                sistem.listKendaraan().forEach(System.out::println);
                break;
            case "5":
                System.out.print("Nopol: "); String np = sc.nextLine();
                Kendaraan kv = sistem.cariKendaraan(np);
                if (kv == null) { System.out.println("Tidak ditemukan"); break; }
                kv.getRiwayatServis().forEach(System.out::println);
                break;
            default: System.out.println("Kembali.");
        }
    }

    private void menuServis() {
        System.out.println("\n-- Servis & Status --");
        System.out.println("1. Buat servis");
        System.out.println("2. Ubah status servis");
        System.out.println("3. Lihat semua servis");
        System.out.println("4. Pakai sparepart untuk servis");
        System.out.print("Pilihan: ");
        String p = sc.nextLine().trim();
        switch (p) {
            case "1":
                System.out.print("Nopol kendaraan: "); String nopol = sc.nextLine();
                System.out.print("Jenis servis: "); String jenis = sc.nextLine();
                System.out.print("Estimasi biaya (rupiah): "); double biaya = Double.parseDouble(sc.nextLine());
                System.out.print("Estimasi waktu (menit): "); int menit = Integer.parseInt(sc.nextLine());
                System.out.print("ID mekanik: "); String idmek = sc.nextLine();
                Servis s = sistem.buatServis(nopol, jenis, biaya, menit, idmek);
                System.out.println("Servis dibuat: " + s);
                break;
            case "2":
                System.out.print("ID servis: "); String ids = sc.nextLine();
                System.out.print("Status (ANTRI, PROSES, SELESAI, DIBATALKAN): ");
                StatusServis st = StatusServis.valueOf(sc.nextLine().trim().toUpperCase());
                sistem.ubahStatusServis(ids, st);
                System.out.println("Status diperbarui.");
                break;
            case "3":
                sistem.listServis().forEach(System.out::println);
                break;
            case "4":
                System.out.print("ID servis: "); String idsv = sc.nextLine();
                System.out.print("Kode sparepart: "); String kode = sc.nextLine();
                System.out.print("Qty: "); int qty = Integer.parseInt(sc.nextLine());
                boolean ok = sistem.pakaiSparepartUntukServis(idsv, kode, qty);
                System.out.println(ok ? "Sparepart terpakai." : "Stok tidak cukup.");
                break;
            default: System.out.println("Kembali.");
        }
    }

    private void menuSparepart() {
        System.out.println("\n-- Sparepart & Inventaris --");
        System.out.println("1. Tambah sparepart");
        System.out.println("2. Lihat sparepart");
        System.out.println("3. Tambah stok");
        System.out.print("Pilihan: ");
        String p = sc.nextLine().trim();
        switch (p) {
            case "1":
                System.out.print("Kode: "); String kode = sc.nextLine();
                System.out.print("Nama: "); String nama = sc.nextLine();
                System.out.print("Harga (rupiah): "); double harga = Double.parseDouble(sc.nextLine());
                System.out.print("Stok minimal: "); int stokMin = Integer.parseInt(sc.nextLine());
                System.out.print("Stok awal: "); int stokAwal = Integer.parseInt(sc.nextLine());
                Sparepart sp = sistem.tambahSparepart(kode, nama, harga, stokMin, stokAwal);
                System.out.println("Sparepart ditambahkan: " + sp);
                break;
            case "2":
                sistem.listSparepart().forEach(System.out::println);
                break;
            case "3":
                System.out.print("Kode: "); String kd = sc.nextLine();
                Sparepart s = sistem.cariSparepart(kd);
                if (s == null) { System.out.println("Tidak ditemukan"); break; }
                System.out.print("Tambah qty: "); int q = Integer.parseInt(sc.nextLine());
                s.tambahStok(q);
                System.out.println("Stok diperbarui: " + s);
                break;
            default: System.out.println("Kembali.");
        }
    }

    private void menuTransaksi() {
        System.out.println("\n-- Transaksi & Pembayaran --");
        System.out.println("1. Buat transaksi");
        System.out.println("2. Lihat transaksi");
        System.out.print("Pilihan: ");
        String p = sc.nextLine().trim();
        switch (p) {
            case "1":
                System.out.print("ID servis: "); String idsv = sc.nextLine();
                System.out.print("Metode (TUNAI, TRANSFER, EWALLET, QRIS): ");
                MetodeBayar m = MetodeBayar.valueOf(sc.nextLine().trim().toUpperCase());
                System.out.print("Diskon (%) : "); double disk = Double.parseDouble(sc.nextLine());
                System.out.print("Catatan: "); String cat = sc.nextLine();
                Transaksi t =  sistem.buatTransaksi(idsv, m, disk, cat);
                System.out.println("Transaksi: " + t);
                Struk.cetak(t); // Tambahan untuk mencetak struk

                break;
            case "2":
                

                sistem.listTransaksi().forEach(System.out::println);
                break;
            default: System.out.println("Kembali.");
        }
    }

    private void menuKaryawan() {
        System.out.println("\n-- Karyawan & Jadwal/Insentif --");
        System.out.println("1. Tambah karyawan");
        System.out.println("2. Lihat karyawan");
        System.out.println("3. Tambah jadwal");
        System.out.print("Pilihan: ");
        String p = sc.nextLine().trim();
        switch (p) {
            case "1":
                System.out.print("Nama: "); String nama = sc.nextLine();
                System.out.print("Spesialisasi: "); String spe = sc.nextLine();
                Karyawan k = sistem.tambahKaryawan(nama, spe);
                System.out.println("Karyawan: " + k);
                break;
            case "2":
                sistem.listKaryawan().forEach(System.out::println);
                break;
            case "3":
                System.out.print("ID karyawan: "); String idk = sc.nextLine();
                Karyawan kar = sistem.cariKaryawan(idk);
                if (kar == null) { System.out.println("Tidak ditemukan"); break; }
                System.out.print("Tanggal (YYYY-MM-DD): "); LocalDate tgl = LocalDate.parse(sc.nextLine());
                System.out.print("Shift (PAGI/SIANG/MALAM): "); Shift shift = Shift.valueOf(sc.nextLine().trim().toUpperCase());
                kar.tambahJadwal(new JadwalKerja(tgl, shift));
                System.out.println("Jadwal ditambahkan.");
                break;
            default: System.out.println("Kembali.");
        }
    }

    private void menuBookingReminder() {
        System.out.println("\n-- Booking & Reminder --");
        System.out.println("1. Buat booking");
        System.out.println("2. Lihat booking");
        System.out.println("3. Reminder perawatan berikutnya");
        System.out.print("Pilihan: ");
        String p = sc.nextLine().trim();
        switch (p) {
            case "1":
                System.out.print("ID pelanggan: "); String idp = sc.nextLine();
                System.out.print("Nopol: "); String nopol = sc.nextLine();
                System.out.print("Tanggal (YYYY-MM-DD): "); LocalDate tgl = LocalDate.parse(sc.nextLine());
                System.out.print("Jenis servis: "); String jenis = sc.nextLine();
                Booking b = sistem.buatBooking(idp, nopol, tgl, jenis);
                System.out.println("Booking: " + b);
                break;
            case "2":
                sistem.listBooking().forEach(System.out::println);
                break;
            case "3":
                for (Kendaraan kn : sistem.listKendaraan()) {
                    LocalDate next = kn.getTglPerawatanBerikutnya();
                    if (next != null && !next.isAfter(LocalDate.now().plusDays(7))) {
                        System.out.println("Reminder: " + kn + " Jatuh tempo: " + next);
                    }
                }
                break;
            default: System.out.println("Kembali.");
        }
    }

    private void menuLaporan() {
        System.out.println("\n-- Laporan & Analitik --");
        System.out.print("Dari (YYYY-MM-DD): "); LocalDate dari = LocalDate.parse(sc.nextLine());
        System.out.print("Sampai (YYYY-MM-DD): "); LocalDate sampai = LocalDate.parse(sc.nextLine());
        LaporanKeuangan lap = sistem.ringkasKeuangan(dari, sampai);
        System.out.println(lap);
    }

    private void tampilStokMenipis() {
        List<Sparepart> low = sistem.stokMenipis();
        if (low.isEmpty()) System.out.println("Tidak ada stok menipis.");
        else {
            System.out.println("-- Stok menipis --");
            low.forEach(System.out::println);
        }
    }
}

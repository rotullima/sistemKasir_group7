import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Owner {

    public static final class ItemPenjualan {
        private final String namaProduk;
        private final int jumlah;

        public ItemPenjualan(String namaProduk, int jumlah) {
            this.namaProduk = namaProduk;
            this.jumlah = jumlah;
        }

        public String getNamaProduk() {
            return namaProduk;
        }

        public int getJumlah() {
            return jumlah;
        }
    }

    private static final class Penjualan {
        private final LocalDate tanggal;
        private final int total;
        private final List<ItemPenjualan> item;

        private Penjualan(LocalDate tanggal, int total, List<ItemPenjualan> item) {
            this.tanggal = tanggal;
            this.total = total;
            this.item = new ArrayList<>(item);
        }
    }

    private static final ArrayList<Penjualan> PENJUALAN = new ArrayList<>();
    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private Owner() {
    }

    public static void catatPenjualan(List<ItemPenjualan> item, int total) {
        PENJUALAN.add(new Penjualan(LocalDate.now(), total, item));
    }

    public static void tampilkanTotalPemasukan() {
        long totalPemasukan = 0;
        for (Penjualan penjualan : PENJUALAN) {
            totalPemasukan += penjualan.total;
        }

        System.out.println("\nLaporan Pemasukan");
        System.out.println("Jumlah transaksi: " + PENJUALAN.size());
        System.out.println("Total pemasukan: Rp" + totalPemasukan);
    }

    public static void tampilkanLimaProdukTerlaris() {
        Map<String, Long> jumlahTerjual = new HashMap<>();
        for (Penjualan penjualan : PENJUALAN) {
            for (ItemPenjualan item : penjualan.item) {
                jumlahTerjual.put(item.getNamaProduk(),
                        jumlahTerjual.getOrDefault(item.getNamaProduk(), 0L)
                                + item.getJumlah());
            }
        }

        List<Map.Entry<String, Long>> peringkat =
                new ArrayList<>(jumlahTerjual.entrySet());
        Collections.sort(peringkat,
                Comparator.<Map.Entry<String, Long>>comparingLong(Map.Entry::getValue)
                        .reversed()
                        .thenComparing(Map.Entry::getKey, String.CASE_INSENSITIVE_ORDER));

        System.out.println("\n5 Produk Terlaris (berdasarkan jumlah terjual)");
        if (peringkat.isEmpty()) {
            System.out.println("Belum ada data penjualan.");
            return;
        }

        int batas = Math.min(5, peringkat.size());
        for (int i = 0; i < batas; i++) {
            Map.Entry<String, Long> produk = peringkat.get(i);
            System.out.println((i + 1) + ". " + produk.getKey()
                    + " - " + produk.getValue() + " terjual");
        }
    }

    public static void tampilkanLaporanHarianSepekan() {
        LocalDate hariIni = LocalDate.now();
        LocalDate awalPekan = hariIni.minusDays(6);
        Map<LocalDate, Long> pemasukanHarian = new HashMap<>();
        for (Penjualan penjualan : PENJUALAN) {
            if (!penjualan.tanggal.isBefore(awalPekan)
                    && !penjualan.tanggal.isAfter(hariIni)) {
                pemasukanHarian.put(penjualan.tanggal,
                        pemasukanHarian.getOrDefault(penjualan.tanggal, 0L)
                                + penjualan.total);
            }
        }

        System.out.println("\nPemasukan Harian (7 Hari Terakhir)");
        for (LocalDate tanggal = awalPekan;
                !tanggal.isAfter(hariIni);
                tanggal = tanggal.plusDays(1)) {
            long total = pemasukanHarian.getOrDefault(tanggal, 0L);
            System.out.println(tanggal.format(FORMAT_TANGGAL) + " - Rp" + total);
        }
    }

    public static void jalankan(Scanner input) {
        int pilihan;
        do {
            System.out.println("\nMenu Owner");
            System.out.println("1. Lihat total pemasukan");
            System.out.println("2. Lihat 5 produk terlaris");
            System.out.println("3. Lihat pemasukan harian 7 hari terakhir");
            System.out.println("4. Kembali");
            System.out.print("Pilih menu: ");
            pilihan = kasir.bacaInt(input);

            switch (pilihan) {
                case 1:
                    tampilkanTotalPemasukan();
                    break;
                case 2:
                    tampilkanLimaProdukTerlaris();
                    break;
                case 3:
                    tampilkanLaporanHarianSepekan();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);
    }
}

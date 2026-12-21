import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class kasir {

    // Baca angka dengan aman; ulangi sampai input valid
    public static int bacaInt(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.print("Input harus angka, coba lagi: ");
            input.next();
        }
        return input.nextInt();
    }

    public static int tampilMenu(Scanner input, String[] barang) {
        System.out.println("\nMenu Barang");
        for (int i = 0; i < barang.length; i++) {
            System.out.println((i + 1) + ". " + barang[i]);
        }
        System.out.println("6. Selesai");
        System.out.print("Silakan masukkan pilihan= ");
        return bacaInt(input);
    }

    public static int tampilMenu(Scanner input, List<Admin.Produk> barang) {
        System.out.println("\nMenu Barang");
        for (int i = 0; i < barang.size(); i++) {
            System.out.println((i + 1) + ". " + barang.get(i).getNama());
        }
        System.out.println((barang.size() + 1) + ". Selesai");
        System.out.print("Silakan masukkan pilihan= ");
        return bacaInt(input);
    }

    public static int addon(Scanner input) {
        while (true) {
            System.out.println("1. Sate saja\n2. Sate Lontong\n3. Sate Nasi");
            System.out.print("Silakan masukkan pilihan= ");
            int pilih = bacaInt(input);

            switch (pilih) {
                case 1: return 0;
                case 2: return 3000;
                case 3: return 4000;
                default: System.out.println("Tidak valid, coba lagi.");
            }
        }
    }

    public static int hitungSubtotal(int harga, int jumlah, int addon) {
        return harga * jumlah + addon;
    }

    public static int pesanSate(Scanner input, String barang,
            int harga, ArrayList<String> nota) {
        return pesanSate(input, barang, harga, nota, null);
    }

    private static int pesanSate(Scanner input, String barang,
            int harga, ArrayList<String> nota,
            ArrayList<Owner.ItemPenjualan> itemPenjualan) {

        System.out.println(barang);
        int jumlah;
        do {
            System.out.print("Jumlah tusuk= ");
            jumlah = bacaInt(input);
            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0.");
            }
        } while (jumlah <= 0);

        int tambahan = addon(input);
        int sub = hitungSubtotal(harga, jumlah, tambahan);

        nota.add(barang + " | " + jumlah + " tusuk x Rp" + harga
                + " + tambahan Rp" + tambahan + " = Rp" + sub);
        if (itemPenjualan != null) {
            itemPenjualan.add(new Owner.ItemPenjualan(barang, jumlah));
        }

        return sub;
    }

    public static void cetakNota(ArrayList<String> nota, int total) {
        System.out.println("\n================ SATE ABAH ================");
        for (String item : nota) {
            System.out.println(item);
        }
        System.out.println("-------------------------------------------");
        System.out.println("Total pembayaran: Rp" + total);
    }

    public static void pembayaran(Scanner input, int total) {
        int uang = 0;

        while (uang < total) {
            System.out.print("Masukkan uang pembayaran: Rp");
            int tambahan = bacaInt(input);

            if (tambahan <= 0) {
                System.out.println("Nominal tidak valid.");
                continue;
            }
            uang += tambahan;

            if (uang < total) {
                System.out.println("Total uang terkumpul: Rp" + uang);
                System.out.println("Uang kurang Rp" + (total - uang));
                System.out.println("Silakan masukkan uang tambahan.");
            }
        }

        System.out.println("Total uang: Rp" + uang);
        System.out.println("Kembalian: Rp" + (uang - total));
        System.out.println("Terima kasih telah berbelanja di SATE ABAH");
        System.out.println("Semoga hari Anda menyenangkan dan datanglah kembali!");
        System.out.println("===========================================");
    }

    public static void jalankan(Scanner input) {
        ArrayList<String> nota = new ArrayList<>();
        ArrayList<Owner.ItemPenjualan> itemPenjualan = new ArrayList<>();
        List<Admin.Produk> barang = Admin.getProduk();

        int total = 0;
        int pilih;

        do {
            pilih = tampilMenu(input, barang);

            if (pilih >= 1 && pilih <= barang.size()) {
                Admin.Produk produk = barang.get(pilih - 1);
                total += pesanSate(input, produk.getNama(),
                        produk.getHarga(), nota, itemPenjualan);
            } else if (pilih == barang.size() + 1) {
                if (nota.isEmpty()) {
                    System.out.println("Tidak ada pesanan.");
                } else {
                    cetakNota(nota, total);
                    pembayaran(input, total);
                    Owner.catatPenjualan(itemPenjualan, total);
                }
            } else {
                System.out.println("Tidak valid");
            }
        } while (pilih != barang.size() + 1);
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Admin {

    public static final class Produk {
        private String nama;
        private int harga;

        private Produk(String nama, int harga) {
            this.nama = nama;
            this.harga = harga;
        }

        public String getNama() {
            return nama;
        }

        public int getHarga() {
            return harga;
        }

        private void perbarui(String nama, int harga) {
            this.nama = nama;
            this.harga = harga;
        }
    }

    private static final ArrayList<Produk> PRODUK = new ArrayList<>();

    static {
        PRODUK.add(new Produk("Sate Ayam", 1500));
        PRODUK.add(new Produk("Sate Kambing", 3000));
        PRODUK.add(new Produk("Sate Kelinci", 3000));
        PRODUK.add(new Produk("Sate Sapi", 4000));
        PRODUK.add(new Produk("Sate Usus", 2000));
    }

    private Admin() {
    }

    public static List<Produk> getProduk() {
        return Collections.unmodifiableList(PRODUK);
    }

    public static void tampilkanProduk() {
        System.out.println("\nData Barang");
        if (PRODUK.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        for (int i = 0; i < PRODUK.size(); i++) {
            Produk produk = PRODUK.get(i);
            System.out.println((i + 1) + ". " + produk.getNama()
                    + " - Rp" + produk.getHarga());
        }
    }

    public static void tambahProduk(Scanner input) {
        System.out.print("Nama barang: ");
        String nama = input.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("Nama barang tidak boleh kosong.");
            return;
        }
        if (namaSudahAda(nama, null)) {
            System.out.println("Nama barang sudah terdaftar.");
            return;
        }

        int harga = bacaHarga(input);
        PRODUK.add(new Produk(nama, harga));
        System.out.println("Barang berhasil ditambahkan.");
    }

    public static void ubahProduk(Scanner input) {
        Produk produk = cariDanPilihProduk(input);
        if (produk == null) {
            return;
        }

        System.out.print("Nama barang baru: ");
        String nama = input.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("Nama barang tidak boleh kosong.");
            return;
        }
        if (namaSudahAda(nama, produk)) {
            System.out.println("Nama barang sudah digunakan produk lain.");
            return;
        }

        int harga = bacaHarga(input);
        produk.perbarui(nama, harga);
        System.out.println("Barang berhasil diubah.");
    }

    public static void hapusProduk(Scanner input) {
        Produk produk = cariDanPilihProduk(input);
        if (produk == null) {
            return;
        }

        System.out.print("Hapus " + produk.getNama() + "? (y/n): ");
        String konfirmasi = input.nextLine().trim();
        if (konfirmasi.equalsIgnoreCase("y")) {
            PRODUK.remove(produk);
            System.out.println("Barang berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    public static void jalankan(Scanner input) {
        int pilihan;
        do {
            System.out.println("\nMenu Admin");
            System.out.println("1. Tampilkan barang");
            System.out.println("2. Tambah barang");
            System.out.println("3. Ubah barang (cari terlebih dahulu)");
            System.out.println("4. Hapus barang");
            System.out.println("5. Kembali");
            System.out.print("Pilih menu: ");
            pilihan = bacaPilihan(input);

            switch (pilihan) {
                case 1:
                    tampilkanProduk();
                    break;
                case 2:
                    tambahProduk(input);
                    break;
                case 3:
                    ubahProduk(input);
                    break;
                case 4:
                    hapusProduk(input);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
    }

    private static Produk cariDanPilihProduk(Scanner input) {
        System.out.print("Cari barang berdasarkan nama: ");
        String kataKunci = input.nextLine().trim();
        if (kataKunci.isEmpty()) {
            System.out.println("Kata kunci pencarian tidak boleh kosong.");
            return null;
        }

        ArrayList<Produk> hasil = new ArrayList<>();
        for (Produk produk : PRODUK) {
            if (produk.getNama().toLowerCase().contains(kataKunci.toLowerCase())) {
                hasil.add(produk);
            }
        }
        if (hasil.isEmpty()) {
            System.out.println("Barang tidak ditemukan.");
            return null;
        }

        System.out.println("Hasil pencarian:");
        for (int i = 0; i < hasil.size(); i++) {
            Produk produk = hasil.get(i);
            System.out.println((i + 1) + ". " + produk.getNama()
                    + " - Rp" + produk.getHarga());
        }

        System.out.print("Pilih nomor barang: ");
        int pilihan = bacaPilihan(input);
        if (pilihan < 1 || pilihan > hasil.size()) {
            System.out.println("Nomor barang tidak valid.");
            return null;
        }
        return hasil.get(pilihan - 1);
    }

    private static boolean namaSudahAda(String nama, Produk yangDikecualikan) {
        for (Produk produk : PRODUK) {
            if (produk != yangDikecualikan
                    && produk.getNama().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    private static int bacaHarga(Scanner input) {
        while (true) {
            System.out.print("Harga barang (lebih dari 0): Rp");
            int harga = bacaPilihan(input);
            if (harga > 0) {
                return harga;
            }
            System.out.println("Harga harus lebih dari 0.");
        }
    }

    private static int bacaPilihan(Scanner input) {
        int nilai = kasir.bacaInt(input);
        input.nextLine();
        return nilai;
    }
}

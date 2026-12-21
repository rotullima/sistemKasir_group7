import java.util.Scanner;

public class App {

    public static boolean login(Scanner input) {
        final int PIN = 123;
        for (int percobaan = 1; percobaan <= 3; percobaan++) {
            System.out.print("Masukkan PIN: ");
            if (kasir.bacaInt(input) == PIN) {
                System.out.println("Selamat Datang");
                return true;
            }
            System.out.println("PIN salah (" + percobaan + "/3)");
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Kasir Sate Abah");

        if (login(input)) {
            int pilihan;
            do {
                System.out.println("\nPilih layanan");
                System.out.println("1. Kasir");
                System.out.println("2. Admin");
                System.out.println("3. Owner");
                System.out.println("4. Keluar");
                System.out.print("Pilih menu: ");
                pilihan = kasir.bacaInt(input);

                if (pilihan == 1) {
                    kasir.jalankan(input);
                } else if (pilihan == 2) {
                    Admin.jalankan(input);
                } else if (pilihan == 3) {
                    Owner.jalankan(input);
                } else if (pilihan != 4) {
                    System.out.println("Pilihan tidak valid.");
                }
            } while (pilihan != 4);
        } else {
            System.out.println("Akses ditolak.");
        }

        input.close();
    }
}
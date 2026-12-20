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
            kasir.jalankan(input);
        } else {
            System.out.println("Akses ditolak.");
        }

        input.close();
    }
}
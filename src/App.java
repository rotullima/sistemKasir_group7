import java.util.Scanner;

public class App {

    public static int login(Scanner input) {
        for (int percobaan = 1; percobaan <= 3; percobaan++) {
            System.out.print("Masukkan PIN: ");
            int pin = input.nextInt();

            if (pin == 123) {
                System.out.println("Selamat Datang, Kasir!");
                return 1;
            }
            if (pin == 456) {
                System.out.println("Selamat Datang, Admin!");
                return 2;
            }
            if (pin == 789) {
                System.out.println("Selamat Datang, Owner!");
                return 3;
            }
            System.out.println("PIN salah. Percobaan ke-" + percobaan + " dari 3.");
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Kasir Sate Abah");

        int role = login(input);
        if (role == 1) {
            kasir.jalankan(input);
        } else if (role == 2) {
            Admin.jalankan(input);
        } else if (role == 3) {
            Owner.jalankan(input);
        } else {
            System.out.println("Akses ditolak.");
        }

        input.close();
    }
}
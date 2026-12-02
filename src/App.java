import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pin, pilih, total = 0, harga = 0, sub = 0, addon = 0, jumlah, uang = 0, tambahan;
        System.out.println("Kasir Sate Abah");
        do {
            System.out.print("Masukkan PIN: ");
            pin = input.nextInt();
        } while (pin != 123);
        System.out.println("Selamat Datang");
        do {
            System.out.println("Menu Barang");
            System.out.println("1.Sate Ayam\n2.Sate Kambing\n3.Sate Kelinci\n4.Sate Sapi\n5.Sate Usus");
            System.out.println("6.Selesai");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            switch (pilih) {
                case 1:
                    System.out.print("SATE AYAM \nJumllah tusuk= ");
                    jumlah = input.nextInt();
                    harga = 1500;
                    System.out.println("SATE AYAM \n1.Sate saja\n2.Sate Lontong\n3.Sate Nasi");
                    System.out.print("Silahkan masukkan pilihan= ");
                    int pilih2 = input.nextInt();
                    if (pilih2 == 1) {
                        addon = 0;
                    } else if (pilih2 == 2) {
                        addon = 3000;
                    } else if (pilih2 == 3) {
                        addon = 4000;
                    }
                    sub = harga * jumlah + addon;
                    total += sub;
                    break;
                case 2:
                    System.out.print("SATE KAMBING \nJumlah tusuk= ");
                    jumlah = input.nextInt();
                    harga = 3000;
                    System.out.println("SATE KAMBING \n1.Sate saja\n2.Sate Lontong\n3.Sate Nasi");
                    System.out.print("Silahkan masukkan pilihan= ");
                    int pilih3 = input.nextInt();
                    if (pilih3 == 1) {
                        addon = 0;
                    } else if (pilih3 == 2) {
                        addon = 3000;
                    } else if (pilih3 == 3) {
                        addon = 4000;
                    }
                    sub = harga * jumlah + addon;
                    total += sub;
                    break;
                case 3:
                    System.out.print("SATE KELINCI \nJumlah tusuk= ");
                    jumlah = input.nextInt();
                    harga = 3000;
                    System.out.println("SATE KELINCI \n1.Sate saja\n2.Sate Lontong\n3.Sate Nasi");
                    System.out.print("Silahkan masukkan pilihan= ");
                    int pilih4 = input.nextInt();
                    if (pilih4 == 1) {
                        addon = 0;
                    } else if (pilih4 == 2) {
                        addon = 3000;
                    } else if (pilih4 == 3) {
                        addon = 4000;
                    }
                    sub = harga * jumlah + addon;
                    total += sub;
                    break;
                case 4:
                    System.out.print("SATE SAPI \nJumlah tusuk= ");
                    jumlah = input.nextInt();
                    harga = 4000;
                    System.out.println("SATE SAPI \n1.Sate saja\n2.Sate Lontong\n3.Sate Nasi");
                    System.out.print("Silahkan masukkan pilihan= ");
                    int pilih5 = input.nextInt();
                    if (pilih5 == 1) {
                        addon = 0;
                    } else if (pilih5 == 2) {
                        addon = 3000;
                    } else if (pilih5 == 3) {
                        addon = 4000;
                    }
                    sub = harga * jumlah + addon;
                    total += sub;
                    break;
                case 5:
                    System.out.print("SATE USUS \nJumlah tusuk= ");
                    jumlah = input.nextInt();
                    harga = 2000;
                    System.out.println("SATE USUS \n1.Sate saja\n2.Sate Lontong\n3.Sate Nasi");
                    System.out.print("Silahkan masukkan pilihan= ");
                    int pilih6 = input.nextInt();
                    if (pilih6 == 1) {
                        addon = 0;
                    } else if (pilih6 == 2) {
                        addon = 3000;
                    } else if (pilih6 == 3) {
                        addon = 4000;
                    }
                    sub = harga * jumlah + addon;
                    total += sub;
                    break;
                case 6:
                    System.out.println("==============================");
                    System.out.println("Total pembayaran: Rp" + total);

                    do {
                        System.out.print("Masukkan uang pembayaran: Rp");
                        tambahan = input.nextInt();

                        uang += tambahan;

                        if (uang < total) {
                            System.out.println("Total uang terkumpul: Rp" + uang);
                            System.out.println("Uang kurang Rp" + (total - uang));
                            System.out.println("Silakan masukkan uang tambahan.");
                        }

                    } while (uang < total);

                    System.out.println("Total uang: Rp" + uang);
                    System.out.println("Kembalian: Rp" + (uang - total));
                    System.out.println("Terima kasih telah berbelanja!");
                    break;
                default:
                    System.out.println("Tidak valid");
            }
        } while (pilih != 6);
    }

}

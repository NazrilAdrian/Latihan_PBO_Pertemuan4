import java.util.Scanner;

public class MainPolymorphism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Polymorphism: Balok & Kubus ===");
        System.out.println("Pilih bentuk:");
        System.out.println("1. Balok");
        System.out.println("2. Kubus");
        System.out.print("Pilihan (1/2): ");
        int pilihan = sc.nextInt();

        BangunRuang bentuk = null;

        if (pilihan == 1) {
            System.out.print("Masukkan panjang: ");
            double p = sc.nextDouble();
            System.out.print("Masukkan lebar  : ");
            double l = sc.nextDouble();
            System.out.print("Masukkan tinggi : ");
            double t = sc.nextDouble();
            bentuk = new Balok(p, l, t);
        } else if (pilihan == 2) {
            System.out.print("Masukkan sisi: ");
            double s = sc.nextDouble();
            bentuk = new Kubus(s);
        } else {
            System.out.println("Pilihan tidak valid.");
            sc.close();
            return;
        }

        System.out.println();
        // memanfaatkan polymorphism: variabel tipe BangunRuang memanggil implementasi child
        bentuk.cetakHasil();

        sc.close();
    }
}

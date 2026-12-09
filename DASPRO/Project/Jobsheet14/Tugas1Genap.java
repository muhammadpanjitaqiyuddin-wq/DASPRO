import java.util.Scanner;

public class Tugas1Genap {

    static int jumlahGenapRekursif(int n) {
        if (n == 1) {
            System.out.print("2");
            return 2;
        }
        int total = jumlahGenapRekursif(n - 1);
        System.out.print(" + " + (2 * n));
        return total + (2 * n);
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int bilangan = 2 * i;
            total = total + bilangan;
            if (i == 1) {
                System.out.print(bilangan);
            } else {
                System.out.print(" + " + bilangan);
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.print("\nRekursif : ");
        int hasilRekursif = jumlahGenapRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.print("\nIteratif : ");
        int hasilIteratif = jumlahGenapIteratif(n);
        System.out.println(" = " + hasilIteratif);

        sc.close();
    }
}

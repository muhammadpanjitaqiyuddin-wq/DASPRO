
import java.util.Scanner;

public class Tugas1Ganjil {

    static int jumlahGanjilRekursif(int n) {
        if (n == 1) {
            System.out.print("1");
            return 1;
        }
        int total = jumlahGanjilRekursif(n - 1);
        System.out.print(" + " + (2 * n - 1));
        return total + (2 * n - 1);
    }

    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int bilangan = 2 * i - 1;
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

        System.out.println("\nRekursif : ");
        int hasilRekursif = jumlahGanjilRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println("\nIteratif : ");
        int hasilIteratif = jumlahGanjilIteratif(n);
        System.out.println(" = " + hasilIteratif);

        sc.close();
    }
}


import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextInt();
        System.out.print("Lamanya investasi (tahun) :");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.println(hitungLaba(saldoAwal, tahun));
    }
}


// MODIFIKASI SOAL NOMOR 4 PERCOBAAN 3

// import java.util.Scanner;

// public class Percobaan3 {

//     // Fungsi rekursif dengan parameter persentase laba
//     static double hitungLaba(double saldo, int tahun, double persentase) {

//         if (tahun == 0) {
//             return saldo;
//         } else {
//             return (1 + persentase) * hitungLaba(saldo, tahun - 1, persentase);
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         double saldoAwal;
//         double persentase;
//         int tahun;

//         System.out.print("Jumlah saldo awal: ");
//         saldoAwal = sc.nextDouble();

//         System.out.print("Persentase laba (%): ");
//         persentase = sc.nextDouble();

//         System.out.print("Lamanya investasi (tahun): ");
//         tahun = sc.nextInt();

//         if (tahun < 0 || persentase < 0) {
//             System.out.println("Input tidak boleh negatif.");
//         } else {
//             double bunga = persentase / 100;

//             double hasil = hitungLaba(
//                     saldoAwal, tahun, bunga);

//             System.out.println("Saldo setelah " + tahun + " tahun: Rp" + String.format("%.2f", hasil));
//         }

//     }

// }

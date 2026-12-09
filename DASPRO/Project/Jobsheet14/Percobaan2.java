import java.util.Scanner;

public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * hitungPangkat(x, y - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bilangan yang dihitung : ");
        int bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        int pangkat = sc.nextInt();

        System.out.println(hitungPangkat(bilangan, pangkat));
        sc.close();
    }
}


// Fungsi mencetak deret perhitungan pangkat
// Modifikasi Pertanyaan 3 Percobaan 2
// static String deretPangkat(int x, int y) {
//     if (y == 0) {
//         return "1";
//     } else {
//         return x + "x" + deretPangkat(x, y - 1);
//     }
// }

// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);

//     int bilangan, pangkat;

//     System.out.print("Bilangan yang dihitung: ");
//     bilangan = sc.nextInt();

//     System.out.print("Pangkat: ");
//     pangkat = sc.nextInt();

//     if (pangkat < 0) {
//         System.out.println("Pangkat tidak boleh negatif.");
//     } else {
//         System.out.println("Deret perhitungan:");
//         System.out.println(deretPangkat(bilangan, pangkat) + " = " + hitungPangkat(bilangan, pangkat));
//     }
// }
// }


// Fungsi menghitung pangkat secara iteratif
// Modifikasi Pertanyaan 4 Percobaan 2
// static int hitungPangkatIteratif(int x, int y) {
//     int hasil = 1;

//     for (int i = 1; i <= y; i++) {
//         hasil = hasil * x;
//     }

//     return hasil;
// }

// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);

//     int bilangan, pangkat;

//     System.out.print("Bilangan yang dihitung: ");
//     bilangan = sc.nextInt();

//     System.out.print("Pangkat: ");
//     pangkat = sc.nextInt();

//     if (pangkat < 0) {
//         System.out.println("Pangkat tidak boleh negatif.");
//     } else {

//         System.out.println("\nPerhitungan Rekursif:");
//         System.out.println(deretPangkat(bilangan, pangkat)
//                 + " = " + hitungPangkat(bilangan, pangkat));

//         System.out.println("\nPerhitungan Iteratif:");
//         System.out.println(hitungPangkatIteratif(
//                 bilangan, pangkat));
//         }
//     }
// }   


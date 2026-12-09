public class Percobaan1 {
    
    static int faktorialRekursif(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktorialRekursif(n - 1);
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }
}

//     //Pertanyaan 2
//        public static void main(String[] args) {
//         int[] angka = {0, 1, 5};

//         for (int i = 0; i < angka.length; i++) {
//             System.out.println("n = " + angka[i]);
//             System.out.println("Rekursif : " + faktorialRekursif(angka[i]));
//             System.out.println("Iteratif : " + faktorialIteratif(angka[i]));
//             System.out.println();
//         }
//     }
// }

//Pertanyaan 4 Percobaan 1
//   static int faktorialRekursif(int n) {
//         if (n == 0) {
//             return (1);
//         } else {
//             return (n * faktorialRekursif(n + 1)); // seharusnya n - 1
//         }
//     }

// public class Percobaan1 {
    
//     static int faktorialRekursif(int n) {
//         if (n == 0) {
//             return 1;
//         } else {
//             return n * faktorialRekursif(n - 1);
//         }
//     }

//     static int faktorialIteratif(int n) {
//         int faktor = 1;
//         for (int i = n; i >= 1; i--) {
//             faktor = faktor * i;
//         }
//         return faktor;
//     }

//     public static void main(String[] args) {
//         System.out.println(faktorialRekursif(5));
//         System.out.println(faktorialIteratif(5));
//     }
// }
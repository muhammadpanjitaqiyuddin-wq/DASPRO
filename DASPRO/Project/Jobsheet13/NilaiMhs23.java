import java.util.Scanner;

public class NilaiMhs23 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    static double bacaNilai(Scanner input, String label) {
        while (true) {
            System.out.print(label + " (0-100): ");
            double nilai = input.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            } else {
                System.out.println("Nilai tidak valid, ulangi!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String jawab;

        do {
            System.out.print("Nama mahasiswa: ");
            String nama = input.nextLine();

            double kuis = bacaNilai(input, "Nilai Kuis");
            double uts = bacaNilai(input, "Nilai UTS");
            double uas = bacaNilai(input, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                totalTugas += bacaNilai(input, "Nilai Tugas " + (i + 1));
            }
            double rataTugas = totalTugas / 5;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println();
            System.out.println("Nama        : " + nama);
            System.out.println("Rata Tugas  : " + rataTugas);
            System.out.println("Nilai Akhir : " + nilaiAkhir);
            System.out.println("Status      : " + status);
            System.out.println();

            System.out.print("Tambah mahasiswa? (y/t): ");
            jawab = input.next();
            input.nextLine();
            System.out.println();

        } while (jawab.equalsIgnoreCase("y"));

        System.out.println("===== Rekap Akhir =====");
        System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        input.close();
    }
}

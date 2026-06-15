import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // Soal 1: buat 5 objek Mahasiswa di dalam array
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Andi Pratama",   "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso",   "2440002", "Sistem Informasi",   3.40);
        daftar[2] = new Mahasiswa("Citra Lestari",  "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri",    3.00);
        daftar[4] = new Mahasiswa("Bulan Suci",     "2440005", "Akuntansi",          3.20);

        // Soal 1: tampilkan semua mahasiswa pakai loop
        System.out.println("=== Data Mahasiswa ===");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
            System.out.println();
        }

        // Soal 2: minta input NIM + IPK baru, lalu update salah satu mahasiswa
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine();

        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();

        // cari mahasiswa yang NIM-nya cocok
        Mahasiswa ditemukan = null;
        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i].getNim().equals(nimCari)) {
                daftar[i].updateIpk(ipkBaru);
                ditemukan = daftar[i];
                break;
            }
        }

        if (ditemukan != null) {
            System.out.println("Data berhasil diperbarui!");
            System.out.println();
            System.out.println("=== Data Mahasiswa ===");
            ditemukan.tampilkanInfo();
            System.out.println("Status: " + ditemukan.cekKelulusan());      // Soal 2: tampilkan status
            System.out.println("Predikat: " + ditemukan.hitungPredikat());  // Soal 3: tampilkan predikat
        } else {
            System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
        }

        input.close();
    }
}
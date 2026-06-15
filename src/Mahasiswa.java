import java.util.Locale;

public class Mahasiswa {
    // Soal 1: atribut (ipk dijadikan private sesuai Soal 2)
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Soal 1: constructor untuk inisialisasi data
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Soal 2: getter & setter untuk ipk
    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {   // batasi 0 - 4
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid! Nilai harus di antara 0.0 - 4.0.");
        }
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    // Soal 1: tampilkan data mahasiswa ke konsol
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + String.format(Locale.US, "%.2f", ipk)); // Locale.US -> desimal pakai titik
    }

    // Soal 2: lulus kalau IPK minimal 3.00
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    // Soal 2: perbarui IPK mahasiswa
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // Soal 3: predikat berdasarkan rentang IPK
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }
}
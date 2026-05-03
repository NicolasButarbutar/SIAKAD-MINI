import model.*;
import service.*;
import util.DatabaseConnection;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MahasiswaService mhsService = new MahasiswaService();
    private static final MataKuliahService mkService = new MataKuliahService();
    private static final KrsService krsService = new KrsService();

    public static void main(String[] args) {
        DatabaseConnection.initializeDatabase();
        System.out.println("=== SIAKAD MINI - OOP + JDBC ===\n");

        while (true) {
            tampilkanMenu();
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (pilihan) {
                case 1 -> tambahMahasiswa();
                case 2 -> tampilkanMahasiswa();
                case 3 -> tambahMataKuliah();
                case 4 -> tampilkanMataKuliah();
                case 5 -> tambahKrs();
                case 6 -> inputNilai();
                case 7 -> tampilkanKhs();
                case 0 -> {
                    System.out.println("\nTerima kasih! Program selesai.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void tampilkanMenu() {
        System.out.println("\n==================================================");
        System.out.println("               MENU SIAKAD MINI");
        System.out.println("==================================================");
        System.out.println("1. Tambah Mahasiswa");
        System.out.println("2. Tampilkan Semua Mahasiswa");
        System.out.println("3. Tambah Mata Kuliah");
        System.out.println("4. Tampilkan Semua Mata Kuliah");
        System.out.println("5. Tambah KRS (Ambil Mata Kuliah)");
        System.out.println("6. Input Nilai");
        System.out.println("7. Lihat KHS + IPK");
        System.out.println("0. Keluar");
        System.out.println("==================================================");
        System.out.print("Pilih menu (0-7): ");
    }

    private static void tambahMahasiswa() {
        System.out.print("NIM       : ");
        String nim = scanner.nextLine();
        System.out.print("Nama      : ");
        String nama = scanner.nextLine();
        System.out.print("Email     : ");
        String email = scanner.nextLine();
        System.out.print("Jurusan   : ");
        String jurusan = scanner.nextLine();
        System.out.print("Angkatan  : ");
        int angkatan = scanner.nextInt();
        scanner.nextLine();

        Mahasiswa m = new Mahasiswa(nim, nama, email, jurusan, angkatan);
        mhsService.tambahMahasiswa(m);
    }

    private static void tampilkanMahasiswa() {
        List<Mahasiswa> list = mhsService.tampilkanSemua();
        if (list.isEmpty()) {
            System.out.println("Belum ada data mahasiswa.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static void tambahMataKuliah() {
        System.out.print("Kode MK   : ");
        String kode = scanner.nextLine();
        System.out.print("Nama MK   : ");
        String nama = scanner.nextLine();
        System.out.print("SKS       : ");
        int sks = scanner.nextInt();
        System.out.print("Semester  : ");
        int semester = scanner.nextInt();
        scanner.nextLine();

        MataKuliah mk = new MataKuliah(kode, nama, sks, semester);
        mkService.tambahMataKuliah(mk);
    }

    private static void tampilkanMataKuliah() {
        mkService.tampilkanSemua().forEach(System.out::println);
    }

    private static void tambahKrs() {
        System.out.print("NIM Mahasiswa : ");
        String nim = scanner.nextLine();

        Optional<Mahasiswa> opt = mhsService.cariByNim(nim);
        if (opt.isEmpty()) {
            System.out.println("❌ Mahasiswa dengan NIM tersebut tidak ditemukan!");
            return;
        }

        Mahasiswa mhs = opt.get();
        System.out.println("Mahasiswa ditemukan: " + mhs.getNama());

        System.out.print("ID Mata Kuliah : ");
        Long mkId = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Tahun Akademik (contoh: 2025/2026) : ");
        String ta = scanner.nextLine();
        System.out.print("Semester Aktif : ");
        int sem = scanner.nextInt();
        scanner.nextLine();

        Krs krs = new Krs(mhs.getId(), mkId, ta, sem);
        krsService.tambahKrs(krs);
    }

    private static void inputNilai() {
        System.out.print("ID KRS     : ");
        Long krsId = scanner.nextLong();
        System.out.print("Nilai (0-4): ");
        double nilai = scanner.nextDouble();
        scanner.nextLine();

        krsService.inputNilai(krsId, nilai);
    }

    private static void tampilkanKhs() {
        System.out.print("NIM Mahasiswa : ");
        String nim = scanner.nextLine();

        Optional<Mahasiswa> opt = mhsService.cariByNim(nim);
        if (opt.isEmpty()) {
            System.out.println("❌ Mahasiswa tidak ditemukan!");
            return;
        }

        Mahasiswa mhs = opt.get();
        System.out.println("\n=== KARTU HASIL STUDI (KHS) ===");
        System.out.println("Nama     : " + mhs.getNama());
        System.out.println("NIM      : " + mhs.getNim());
        System.out.println("Jurusan  : " + mhs.getJurusan());
        System.out.println("-----------------------------------");

        List<Krs> krsList = krsService.tampilkanKrsMahasiswa(mhs.getId());

        if (krsList.isEmpty()) {
            System.out.println("Belum ada KRS yang diambil.");
            return;
        }

        for (Krs k : krsList) {
            System.out.printf("MK ID: %d | Nilai: %.2f | TA: %s%n", 
                k.getMataKuliahId(), k.getNilai() != null ? k.getNilai() : 0.0, k.getTahunAkademik());
        }

        double ipk = krsService.hitungIpk(mhs.getId());
        System.out.println("-----------------------------------");
        System.out.printf("IPK Saat Ini: %.2f%n", ipk);
    }
}
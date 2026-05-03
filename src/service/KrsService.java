package service;

import model.Krs;
import repository.KrsRepository;

import java.util.List;

public class KrsService {

    private final KrsRepository repo = new KrsRepository();

    public void tambahKrs(Krs krs) {
        repo.save(krs);
        System.out.println("✅ KRS berhasil ditambahkan.");
    }

    public void inputNilai(Long krsId, double nilai) {
        if (nilai < 0 || nilai > 4.0) {
            System.out.println("❌ Nilai harus di antara 0.0 - 4.0");
            return;
        }
        repo.updateNilai(krsId, nilai);
        System.out.println("✅ Nilai berhasil diupdate.");
    }

    public List<Krs> tampilkanKrsMahasiswa(Long mahasiswaId) {
        return repo.findByMahasiswaId(mahasiswaId);
    }

    public double hitungIpk(Long mahasiswaId) {
        return repo.hitungIpk(mahasiswaId);
    }
}
package service;

import model.Mahasiswa;
import repository.MahasiswaRepository;

import java.util.List;
import java.util.Optional;

public class MahasiswaService {

    private final MahasiswaRepository repo = new MahasiswaRepository();

    public void tambahMahasiswa(Mahasiswa m) {
        if (repo.findByNim(m.getNim()).isPresent()) {
            System.out.println("❌ NIM sudah terdaftar!");
            return;
        }
        repo.save(m);
        System.out.println("✅ Mahasiswa berhasil ditambahkan dengan ID: " + m.getId());
    }

    public List<Mahasiswa> tampilkanSemua() {
        return repo.findAll();
    }

    public Optional<Mahasiswa> cariByNim(String nim) {
        return repo.findByNim(nim);
    }
}
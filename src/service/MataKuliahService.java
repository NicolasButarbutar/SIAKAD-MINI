package service;

import model.MataKuliah;
import repository.MataKuliahRepository;

import java.util.List;

public class MataKuliahService {

    private final MataKuliahRepository repo = new MataKuliahRepository();

    public void tambahMataKuliah(MataKuliah mk) {
        repo.save(mk);
        System.out.println("✅ Mata Kuliah berhasil ditambahkan dengan ID: " + mk.getId());
    }

    public List<MataKuliah> tampilkanSemua() {
        return repo.findAll();
    }
}
package model;

public class Krs {
    private Long id;
    private Long mahasiswaId;
    private Long mataKuliahId;
    private Double nilai;
    private String tahunAkademik;
    private int semesterAktif;

    public Krs() {}

    public Krs(Long mahasiswaId, Long mataKuliahId, String tahunAkademik, int semesterAktif) {
        this.mahasiswaId = mahasiswaId;
        this.mataKuliahId = mataKuliahId;
        this.tahunAkademik = tahunAkademik;
        this.semesterAktif = semesterAktif;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMahasiswaId() { return mahasiswaId; }
    public void setMahasiswaId(Long mahasiswaId) { this.mahasiswaId = mahasiswaId; }
    public Long getMataKuliahId() { return mataKuliahId; }
    public void setMataKuliahId(Long mataKuliahId) { this.mataKuliahId = mataKuliahId; }
    public Double getNilai() { return nilai; }
    public void setNilai(Double nilai) { this.nilai = nilai; }
    public String getTahunAkademik() { return tahunAkademik; }
    public void setTahunAkademik(String tahunAkademik) { this.tahunAkademik = tahunAkademik; }
    public int getSemesterAktif() { return semesterAktif; }
    public void setSemesterAktif(int semesterAktif) { this.semesterAktif = semesterAktif; }
}
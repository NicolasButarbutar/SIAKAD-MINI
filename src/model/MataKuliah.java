package model;

public class MataKuliah {
    private Long id;
    private String kodeMk;
    private String namaMk;
    private int sks;
    private int semester;

    public MataKuliah() {}
    
    public MataKuliah(String kodeMk, String namaMk, int sks, int semester) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
        this.semester = semester;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getKodeMk() { return kodeMk; }
    public void setKodeMk(String kodeMk) { this.kodeMk = kodeMk; }
    public String getNamaMk() { return namaMk; }
    public void setNamaMk(String namaMk) { this.namaMk = namaMk; }
    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    @Override
    public String toString() {
        return String.format("%s - %s (%d SKS)", kodeMk, namaMk, sks);
    }
}
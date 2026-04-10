public class dosen extends orang {
    private String nidn;
    private String tugasYangDiberikan;
    
    public void setNidn(String nidn) {
        this.nidn = nidn;
    }
    
    public String getNidn() {
        return nidn;
    }
    
    
    // Dosen memberi tugas
    public void beriTugas(String tugas) {
        this.tugasYangDiberikan = tugas;
        System.out.println("Dosen Dengan Nama " + getNama() + " Dengan No (NIDN: " + nidn + ") Memberikan Tugas: " + tugas);
    }
    
    public String getTugasYangDiberikan() {
        return tugasYangDiberikan;
    }
}
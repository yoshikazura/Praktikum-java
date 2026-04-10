public class mahasiswa extends orang {
    private String npm;
    private String tugasYangDikerjakan;
    private boolean sudahMengerjakan;
    
    public void setNpm(String npm) {
        this.npm = npm;
    }
    
    public String getNpm() {
        return npm;
    }
    
    // Mahasiswa mengerjakan tugas dari dosen
    public void kerjakanTugas(String tugasDariDosen) {
        this.tugasYangDikerjakan = tugasDariDosen;
        this.sudahMengerjakan = true;
        
        System.out.println("\n=== " + getNama() + " (NPM: " + npm + ") ===");
        System.out.println("Saya menerima tugas: " + tugasYangDikerjakan);
        System.out.println("Status: Saya SEDANG mengerjakan tugas ini!");
    }
    
    public void cekStatus() {
        if (sudahMengerjakan) {
            System.out.println(getNama() + " sudah mengerjakan tugas: " + tugasYangDikerjakan);
        } else {
            System.out.println(getNama() + " BELUM mengerjakan tugas!");
        }
    }
}
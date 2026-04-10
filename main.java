import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM DOSEN & MAHASISWA ===\n");
        
        // ========== INPUT DATA DOSEN ==========
        System.out.println("--- INPUT DATA DOSEN ---");
        dosen dosen1 = new dosen();
        
        System.out.print("Masukkan Nama Dosen: ");
        dosen1.setNama(input.nextLine());
        
        System.out.print("Masukkan NIDN Dosen: ");
        dosen1.setNidn(input.nextLine());
        System.out.print("Masukkan Tugas yang akan diberikan: ");
        String tugasDariDosen = input.nextLine();
        
        System.out.println("\n--- INPUT DATA MAHASISWA ---");
        mahasiswa mahasiswa1 = new mahasiswa();
        
        System.out.print("Masukkan Nama Mahasiswa: ");
        mahasiswa1.setNama(input.nextLine());
        
        System.out.print("Masukkan NPM Mahasiswa: ");
        mahasiswa1.setNpm(input.nextLine());
        
        // ========== PROSES ==========
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PROSES BERLANGSUNG:");
        System.out.println("=".repeat(50));
        
        // Step 1: Dosen memberi tugas
        dosen1.beriTugas(tugasDariDosen);
        
        // Step 2: Mahasiswa mengerjakan tugas yang diberikan dosen
        System.out.print("\nApakah mahasiswa mau mengerjakan tugas? (ya/tidak): ");
        String jawaban = input.nextLine();
        
        if (jawaban.equalsIgnoreCase("ya")) {
            mahasiswa1.kerjakanTugas(tugasDariDosen);
        } else {
            System.out.println("\n" + mahasiswa1.getNama() + " TIDAK mengerjakan tugas!");
        }
        
        // Step 3: Cek status
        System.out.println("\n" + "=".repeat(50));
        System.out.println("STATUS AKHIR:");
        System.out.println("=".repeat(50));
        mahasiswa1.cekStatus();
        
        input.close();
    }
}
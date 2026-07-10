/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas2;

/**
 *
 * @author Asus
 */
public class Tugas2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    System.out.println("=== APLIKASI TRACKER KEDALUWARSA SKINCARE ===\n");

        // 4. Buat object untuk tiap Constructor yang telah dibuat

        // Object 1: Menggunakan Constructor Pertama (Tanpa Parameter)
        TrackerSkincare produkBodyCare = new TrackerSkincare(); 
        
        System.out.println("[ Pengecekan Produk 1 ]");
        produkBodyCare.cekDetailProduk(); 
        
        // Memanggil method dengan nilai balik (Misal scrub sudah dipakai 2 bulan)
        int sisaAmanScrub = produkBodyCare.hitungSisaBulanAman(2);
        System.out.println("Status: Sisa masa pakai " + sisaAmanScrub + " bulan lagi.\n");

        // Object 2: Menggunakan Constructor Kedua (Dengan Parameter)
        TrackerSkincare produkWajah = new TrackerSkincare("Serum Wajah", "Niacinamide + Hyaluronate", 12);
        
        System.out.println("[ Pengecekan Produk 2 ]");
        produkWajah.cekDetailProduk(); 
        
        // Memanggil method dengan nilai balik (Misal serum baru dipakai 1 bulan)
        int sisaAmanSerum = produkWajah.hitungSisaBulanAman(1);
        System.out.println("Status: Sisa masa pakai " + sisaAmanSerum + " bulan lagi.");
    }
    
}

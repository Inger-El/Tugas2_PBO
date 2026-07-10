/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

/**
 *
 * @author Asus
 */

public class TrackerSkincare {
    
    // 1. Isi Atribut
    String jenisProduk;
    String kandunganUtama;
    int masaPAOBulan; // Period After Opening (batas aman pemakaian dalam bulan)

    // 2. Membuat 2 Constructor
    // Constructor Pertama (Tanpa Parameter / Default)
    public TrackerSkincare() {
        this.jenisProduk = "Body Scrub";
        this.kandunganUtama = "Scrub Lembut";
        this.masaPAOBulan = 6; 
    }

    // Constructor Kedua (Dengan Parameter)
    public TrackerSkincare(String jenisProduk, String kandunganUtama, int masaPAOBulan) {
        this.jenisProduk = jenisProduk;
        this.kandunganUtama = kandunganUtama;
        this.masaPAOBulan = masaPAOBulan;
    }

    // 3. Method tanpa nilai balik (menggunakan 'void')
    public void cekDetailProduk() {
        System.out.println("Kategori Produk: " + jenisProduk);
        System.out.println("Kandungan Utama: " + kandunganUtama);
        System.out.println("Batas Aman (PAO): " + masaPAOBulan + " bulan setelah segel dibuka");
    }

    // 3. Method dengan nilai balik (menggunakan 'return')
    public int hitungSisaBulanAman(int bulanSudahDipakai) {
        return masaPAOBulan - bulanSudahDipakai;
    }
}
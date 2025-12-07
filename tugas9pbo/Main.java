/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas9pbo;
import java.util.ArrayList;
public class Main {
    /**
     * @param args the command line arguments
     */
    static class KategoriHewan {
        private String jenis;
        private ArrayList<Hewan> daftarHewan;
        
        public KategoriHewan(String jenis) {
            this.jenis = jenis;
            this.daftarHewan = new ArrayList<>();
        }
        
        public void tambahHewan(String nama, int jumlahKaki) {
            daftarHewan.add(new Hewan(nama, jumlahKaki));
        }
        
        public String getDaftarNama() {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < daftarHewan.size(); i++) {
                result.append(daftarHewan.get(i).getNama());
                if (i < daftarHewan.size() - 1) {
                    result.append(", ");
                }
            }
            return result.toString();
        }
        
        public String getJenis() {
            return jenis;
        }
    }
    public static void main(String[] args) {
         System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
        
        System.out.println("\nContoh hewan:");
        
        // Membuat kategori hewan
        KategoriHewan hewanBerkakiDua = new KategoriHewan("hewan berkaki dua");
        hewanBerkakiDua.tambahHewan("kangguru", 2);
        hewanBerkakiDua.tambahHewan("ayam", 2);
        hewanBerkakiDua.tambahHewan("bebek", 2);
        hewanBerkakiDua.tambahHewan("dll", 2);
        
        KategoriHewan hewanBerkakiEnam = new KategoriHewan("hewan berkaki enam");
        hewanBerkakiEnam.tambahHewan("capung", 6);
        hewanBerkakiEnam.tambahHewan("nyamuk", 6);
        hewanBerkakiEnam.tambahHewan("kupu-kupu", 6);
        hewanBerkakiEnam.tambahHewan("dll", 6);
        
        KategoriHewan hewanBerkakiEmpat = new KategoriHewan("hewan berkaki empat");
        hewanBerkakiEmpat.tambahHewan("kucing", 4);
        hewanBerkakiEmpat.tambahHewan("anjing", 4);
        hewanBerkakiEmpat.tambahHewan("kuda", 4);
        hewanBerkakiEmpat.tambahHewan("dll", 4);
        
        KategoriHewan hewanBerkakiDelapan = new KategoriHewan("hewan berkaki delapan");
        hewanBerkakiDelapan.tambahHewan("kepiting", 8);
        hewanBerkakiDelapan.tambahHewan("belalang", 8);
        hewanBerkakiDelapan.tambahHewan("laba-laba", 8);
        hewanBerkakiDelapan.tambahHewan("dll", 8);
        
        // Menampilkan hasil
        System.out.println("- " + hewanBerkakiDua.getJenis() + ": " + hewanBerkakiDua.getDaftarNama());
        System.out.println("- " + hewanBerkakiEnam.getJenis() + ": " + hewanBerkakiEnam.getDaftarNama());
        System.out.println("- " + hewanBerkakiEmpat.getJenis() + ": " + hewanBerkakiEmpat.getDaftarNama());
        System.out.println("- " + hewanBerkakiDelapan.getJenis() + ": " + hewanBerkakiDelapan.getDaftarNama());
    }
    
}

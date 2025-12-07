/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal5dan6;

public class Produk {
    // Property protected agar bisa diakses subclass
    protected String judul;
    protected String penulis;
    
    // Constructor yang menerima parameter judul dan penulis
    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
    // Getter dan Setter
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    public String getPenulis() {
        return penulis;
    }
    
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    // Method getInfoProduk (akan di-override oleh subclass)
    public String getInfoProduk() {
        return "Judul: " + judul + "\nPenulis: " + penulis;
    }
    
    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println(getInfoProduk());
    }
}

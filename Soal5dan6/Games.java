/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal5dan6;

public class Games extends Produk{
    // Property khusus Games (Soal No. 6)
    private int waktuMain; // dalam jam
    
    // Constructor untuk Soal No. 5 (hanya judul dan penulis)
    public Games(String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = 0; // default value
    }
    
    // Constructor untuk Soal No. 6 (dengan waktu main)
    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    // Getter dan Setter untuk waktuMain
    public int getWaktuMain() {
        return waktuMain;
    }
    
    public void setWaktuMain(int waktuMain) {
        if (waktuMain >= 0) {
            this.waktuMain = waktuMain;
        }
    }
    
    // Method untuk konversi ke menit
    public int getWaktuMainMenit() {
        return waktuMain * 60;
    }
    
    // Method untuk mengecek jika waktu main panjang
    public boolean isGamePanjang() {
        return waktuMain > 20;
    }
    
    // Override method getInfoProduk
    @Override
    public String getInfoProduk() {
        if (waktuMain > 0) {
            return super.getInfoProduk() + 
                   "\nWaktu Main: " + waktuMain + " jam" +
                   "\n(" + getWaktuMainMenit() + " menit)" +
                   "\nGame Panjang: " + (isGamePanjang() ? "Ya" : "Tidak") +
                   "\nTipe: Game";
        } else {
            return super.getInfoProduk() + "\nTipe: Game";
        }
    }
    
    // Method khusus Games
    public String getRatingWaktu() {
        if (waktuMain == 0) return "Belum diketahui";
        if (waktuMain < 10) return "Pendek";
        if (waktuMain < 30) return "Sedang";
        return "Sangat Panjang";
    }
}

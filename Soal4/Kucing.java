/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal4;

public class Kucing extends Hewan1{
    private String warnaBulu;
    private int jumlahNyawa;
    
    // Constructor
    public Kucing(String nama, String warnaBulu) {
        super(nama); // Memanggil constructor superclass
        this.warnaBulu = warnaBulu;
        this.jumlahNyawa = 9; // Kucing punya 9 nyawa
    }
    
    // Constructor dengan semua parameter
    public Kucing(String nama, String warnaBulu, int jumlahNyawa) {
        super(nama);
        this.warnaBulu = warnaBulu;
        this.jumlahNyawa = jumlahNyawa;
    }
    
    // Getter dan Setter khusus
    public String getWarnaBulu() {
        return warnaBulu;
    }
    
    public void setWarnaBulu(String warnaBulu) {
        this.warnaBulu = warnaBulu;
    }
    
    public int getJumlahNyawa() {
        return jumlahNyawa;
    }
    
    public void setJumlahNyawa(int jumlahNyawa) {
        if (jumlahNyawa >= 0 && jumlahNyawa <= 9) {
            this.jumlahNyawa = jumlahNyawa;
        }
    }
    
    // Method khusus kucing
    public void mengeong() {
        System.out.println(nama + " mengeong: Meoww... ");
    }
    
    public void menggaruk() {
        System.out.println(nama + " sedang menggaruk...");
    }
    
    // Override method bersuara dari superclass
    @Override
    public void bersuara() {
        mengeong();
    }
    
    // Method display yang mengembalikan nilai nama hewan (sesuai soal)
    public String displayInfo() {
        return "Kucing bernama: " + nama + 
               "\nWarna bulu: " + warnaBulu + 
               "\nJumlah nyawa: " + jumlahNyawa;
    }
    
    // Method display dengan parameter (overloading)
    public String display(boolean detail) {
        if (detail) {
            return displayInfo() + 
                   "\nStatus: " + (jumlahNyawa > 0 ? "Hidup" : "Mati");
        }
        return "Kucing: " + nama;
    }
    
    // Method untuk mengejar tikus
    public void kejarTikus() {
        if (jumlahNyawa > 0) {
            System.out.println(nama + " mengejar tikus! ");
        } else {
            System.out.println(nama + " tidak bisa mengejar tikus (sudah mati)");
        }
    }
}

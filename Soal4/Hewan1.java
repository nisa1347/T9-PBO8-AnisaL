/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal4;

public class Hewan1 {
    protected String nama;
    
    // Constructor
    public Hewan1(String nama) {
        this.nama = nama;
    }
    
    // Getter untuk nama
    public String getNama() {
        return nama;
    }
    
    // Setter untuk nama
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    // Method umum untuk hewan
    public void makan() {
        System.out.println(nama + " sedang makan...");
    }
    
    // Method tidur
    public void tidur() {
        System.out.println(nama + " sedang tidur... 💤");
    }
    
    // Method bersuara (akan di-override oleh subclass)
    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara...");
    }
    
    // Method display (dasar)
    public void display() {
        System.out.println("Hewan: " + nama);
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal2;

public class Segitiga extends BangunDatar{
    public Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }
    
    // Constructor tanpa parameter
    public Segitiga() {
        super();
    }
    
    // Method menghitung luas
    public double hitungLuas() {
        // Bisa langsung akses variabel protected dari superclass
        return (alas * tinggi) / 2;
    }
    
    // Method untuk input data
    public void inputData(double alas, double tinggi) {
        this.alas = alas; // Akses langsung karena protected
        this.tinggi = tinggi; // Akses langsung karena protected
    }
    
    // Method untuk menampilkan hasil
    public void tampilkanHasil() {
        System.out.println("Segitiga dengan:");
        System.out.println("Alas = " + alas);
        System.out.println("Tinggi = " + tinggi);
        System.out.println("Luas = " + hitungLuas());
        System.out.println();
    }
}

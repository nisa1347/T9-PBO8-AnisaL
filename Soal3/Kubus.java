/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal3;

public class Kubus {
    private double sisi;
    
    // Constructor PUBLIC
    public Kubus(double sisi) {
        setSisi(sisi); // Menggunakan setter untuk validasi
    }
    
    // Constructor default PUBLIC
    public Kubus() {
        this.sisi = 0;
    }
    
    // Getter PUBLIC untuk mengakses nilai sisi
    public double getSisi() {
        return this.sisi;
    }
    
    // Setter PUBLIC dengan validasi
    public void setSisi(double sisi) {
        if (sisi > 0) {
            this.sisi = sisi;
        } else {
            System.out.println("[ERROR] Sisi harus lebih besar dari 0!");
            this.sisi = 0;
        }
    }
    
    // Method PUBLIC untuk menghitung volume
    public double hitungVolume() {
        return Math.pow(this.sisi, 3); // sisi³
    }
    
    // Method PUBLIC untuk menghitung luas permukaan
    public double hitungLuasPermukaan() {
        return 6 * Math.pow(this.sisi, 2); // 6 × sisi²
    }
    
    // Method PUBLIC untuk menampilkan informasi
    public void tampilkanInfo() {
        System.out.println("|==========================|");
        System.out.println("|         DATA KUBUS       |");
        System.out.println("|==========================|");
        System.out.printf("| Sisi            : %8.2f  |\n", this.sisi);
        System.out.printf("| Volume          : %8.2f  |\n", hitungVolume());
        System.out.printf("| Luas Permukaan  : %8.2f  |\n", hitungLuasPermukaan());
        System.out.println("|==========================|");
    }
    
    // Method tambahan PUBLIC
    public double hitungDiagonalRuang() {
        return this.sisi * Math.sqrt(3);
    }
    
    public double hitungDiagonalSisi() {
        return this.sisi * Math.sqrt(2);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal2;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=================================");
        System.out.println("PROGRAM MENGHITUNG LUAS SEGITIGA");
        System.out.println("Menggunakan tingkat akses protected");
        System.out.println("=================================\n");
        
        // Contoh 1: Menggunakan constructor
        System.out.println("Contoh 1: Menggunakan constructor");
        Segitiga segitiga1 = new Segitiga(10, 5);
        segitiga1.tampilkanHasil();
        
        // Contoh 2: Menggunakan setter
        System.out.println("Contoh 2: Menggunakan setter");
        Segitiga segitiga2 = new Segitiga();
        segitiga2.setAlas(7.5);
        segitiga2.setTinggi(4.2);
        segitiga2.tampilkanHasil();
        
        // Contoh 3: Input dari user
        System.out.println("Contoh 3: Input dari pengguna");
        System.out.print("Masukkan alas segitiga: ");
        double alas = scanner.nextDouble();
        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = scanner.nextDouble();
        
        Segitiga segitiga3 = new Segitiga(alas, tinggi);
        segitiga3.tampilkanHasil();
        
        // Contoh 4: Mengakses langsung variabel protected melalui subclass
        System.out.println("Contoh 4: Mengakses variabel protected");
        Segitiga segitiga4 = new Segitiga(12, 8);
        
        // Ini bisa dilakukan karena variabel alas dan tinggi adalah protected
        System.out.println("Mengakses alas langsung: " + segitiga4.alas);
        System.out.println("Mengakses tinggi langsung: " + segitiga4.tinggi);
        System.out.println("Luas segitiga: " + segitiga4.hitungLuas());
        
        scanner.close();
    }
}

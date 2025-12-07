/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal3;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Header program
        tampilkanHeader();
        
        // Menu utama
        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu (1-4): ");
            pilihan = input.nextInt();
            
            switch (pilihan) {
                case 1:
                    contohOtomatis();
                    break;
                case 2:
                    hitungManual(input);
                    break;
                case 3:
                    demoAksesPrivate();
                    break;
                case 4:
                    System.out.println("\nTerima kasih telah menggunakan program!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
            
            System.out.println();
        } while (pilihan != 4);
        
        input.close();
    }
    
    // Method untuk menampilkan header
    private static void tampilkanHeader() {
        System.out.println("================================================");
        System.out.println("      PROGRAM MENGHITUNG VOLUME KUBUS           ");
        System.out.println("  Menggunakan Tingkat Akses PRIVATE dan PUBLIC  ");
        System.out.println("================================================\n");
    }
    
    // Method untuk menampilkan menu
    private static void tampilkanMenu() {
        System.out.println("MENU UTAMA:");
        System.out.println("1. Lihat Contoh Otomatis");
        System.out.println("2. Hitung Kubus Manual");
        System.out.println("3. Demonstrasi Akses Private");
        System.out.println("4. Keluar");
    }
    
    // Method untuk contoh otomatis
    private static void contohOtomatis() {
        System.out.println("\n=== CONTOH OTOMATIS ===");
        
        // Contoh 1: Menggunakan constructor
        System.out.println("\n1. Kubus dengan sisi 5 (constructor):");
        Kubus k1 = new Kubus(5);
        k1.tampilkanInfo();
        
        // Contoh 2: Menggunakan setter
        System.out.println("\n2. Kubus dengan sisi 2.5 (setter):");
        Kubus k2 = new Kubus();
        k2.setSisi(2.5);
        k2.tampilkanInfo();
        
        // Contoh 3: Error handling
        System.out.println("\n3. Validasi sisi negatif:");
        Kubus k3 = new Kubus();
        k3.setSisi(-10); // Akan muncul error
        System.out.print("   Status: ");
        k3.tampilkanInfo();
        
        // Contoh 4: Perhitungan tambahan
        System.out.println("\n4. Perhitungan tambahan untuk kubus pertama:");
        System.out.printf("   Diagonal ruang: %.2f\n", k1.hitungDiagonalRuang());
        System.out.printf("   Diagonal sisi: %.2f\n", k1.hitungDiagonalSisi());
    }
    
    // Method untuk perhitungan manual
    private static void hitungManual(Scanner input) {
        System.out.println("\n=== HITUNG MANUAL ===");
        
        System.out.print("Masukkan panjang sisi kubus: ");
        double sisi = input.nextDouble();
        
        // Membuat objek kubus
        Kubus kubus = new Kubus(sisi);
        
        System.out.println("\nHasil perhitungan:");
        kubus.tampilkanInfo();
        
        // Menampilkan perhitungan tambahan
        System.out.println("\nPerhitungan tambahan:");
        System.out.printf("- Diagonal ruang: %.2f\n", kubus.hitungDiagonalRuang());
        System.out.printf("- Diagonal sisi: %.2f\n", kubus.hitungDiagonalSisi());
        
        // Opsi untuk mengubah sisi
        System.out.print("\nUbah sisi kubus? (y/n): ");
        char ubah = input.next().charAt(0);
        
        if (ubah == 'y' || ubah == 'Y') {
            System.out.print("Masukkan sisi baru: ");
            double sisiBaru = input.nextDouble();
            kubus.setSisi(sisiBaru);
            
            System.out.println("\nSetelah diubah:");
            kubus.tampilkanInfo();
        }
    }
    
    // Method untuk demonstrasi akses private
    private static void demoAksesPrivate() {
        System.out.println("\n=== DEMONSTRASI AKSES PRIVATE ===");
        
        // Membuat objek kubus
        Kubus kubus = new Kubus(10);
        
        System.out.println("Membuat kubus dengan sisi = 10");
        System.out.println("\n1. Menggunakan GETTER (boleh):");
        System.out.println("   kubus.getSisi() = " + kubus.getSisi());
        
        System.out.println("\n2. Menggunakan SETTER (boleh):");
        System.out.println("   kubus.setSisi(15)");
        kubus.setSisi(15);
        System.out.println("   Sisi sekarang: " + kubus.getSisi());
        
        System.out.println("\n3. Coba akses langsung variabel private (TIDAK BOLEH):");
        System.out.println("   Kode: kubus.sisi = 20;");
        System.out.println("   ERROR: The field Kubus.sisi is not visible");
        
        System.out.println("\n4. Coba ubah melalui method yang valid:");
        System.out.println("   Mengubah sisi menjadi 8:");
        kubus.setSisi(8);
        kubus.tampilkanInfo();
        
        System.out.println("\nKesimpulan:");
        System.out.println("- Variabel 'sisi' bersifat PRIVATE");
        System.out.println("- Hanya bisa diakses melalui GETTER/SETTER");
        System.out.println("- Ini adalah konsep ENCAPSULATION dalam OOP");
    }
}

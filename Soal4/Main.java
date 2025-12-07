/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal4;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Header program
        System.out.println("=".repeat(50));
        System.out.println("    PROGRAM INHERITANCE HEWAN DAN KUCING");
        System.out.println("=".repeat(50));
        
        // Membuat beberapa kucing
        Kucing kucing1 = new Kucing("Kitty", "Putih");
        Kucing kucing2 = new Kucing("Milo", "Oren", 7);
        Kucing kucing3 = new Kucing("Snowy", "Abu-abu", 3);
        
        // List untuk menyimpan semua hewan
        ArrayList<Hewan1> daftarHewan = new ArrayList<>();
        daftarHewan.add(kucing1);
        daftarHewan.add(kucing2);
        daftarHewan.add(kucing3);
        
        boolean running = true;
        while (running) {
            System.out.println("\n MENU UTAMA:");
            System.out.println("1. Tampilkan semua hewan");
            System.out.println("2. Tampilkan detail kucing");
            System.out.println("3. Demonstrasi method");
            System.out.println("4. Buat kucing baru");
            System.out.println("5. Demonstrasi inheritance");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (pilihan) {
                case 1:
                    tampilkanSemuaHewan(daftarHewan);
                    break;
                case 2:
                    tampilkanDetailKucing(kucing1, kucing2, kucing3);
                    break;
                case 3:
                    demonstrasiMethod(kucing1, kucing2, kucing3);
                    break;
                case 4:
                    buatKucingBaru(scanner, daftarHewan);
                    break;
                case 5:
                    demonstrasiInheritance();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        
        scanner.close();
    }
    
    // Method untuk menampilkan semua hewan
    private static void tampilkanSemuaHewan(ArrayList<Hewan1> daftarHewan) {
        System.out.println("\n🐾 DAFTAR SEMUA HEWAN:");
        System.out.println("-".repeat(30));
        
        for (int i = 0; i < daftarHewan.size(); i++) {
            Hewan1 hewan = daftarHewan.get(i);
            System.out.println((i + 1) + ". " + hewan.getNama());
        }
    }
    
    // Method untuk menampilkan detail kucing
    private static void tampilkanDetailKucing(Kucing k1, Kucing k2, Kucing k3) {
        System.out.println("\n DETAIL KUCING:");
        System.out.println("=".repeat(30));
        
        System.out.println("\n1. Kucing 1:");
        System.out.println(k1.displayInfo());
        
        System.out.println("\n2. Kucing 2:");
        System.out.println(k2.display(true));
        
        System.out.println("\n3. Kucing 3:");
        System.out.println(k3.displayInfo());
    }
    
    // Method untuk mendemonstrasikan berbagai method
    private static void demonstrasiMethod(Kucing k1, Kucing k2, Kucing k3) {
        System.out.println("\n DEMONSTRASI METHOD:");
        System.out.println("=".repeat(30));
        
        // Method dari superclass (Hewan)
        System.out.println("\n Method dari superclass Hewan:");
        k1.makan();
        k2.tidur();
        
        // Method dari subclass (Kucing)
        System.out.println("\n Method dari subclass Kucing:");
        k1.mengeong();
        k3.menggaruk();
        
        // Override method
        System.out.println("\n Method override (bersuara):");
        k1.bersuara();
        k2.bersuara();
        
        // Method khusus
        System.out.println("\n Method khusus kucing:");
        k1.kejarTikus();
    }
    
    // Method untuk membuat kucing baru
    private static void buatKucingBaru(Scanner scanner, ArrayList<Hewan1> daftarHewan) {
        System.out.println("\n BUAT KUCING BARU:");
        
        System.out.print("Masukkan nama kucing: ");
        String nama = scanner.nextLine();
        
        System.out.print("Masukkan warna bulu: ");
        String warna = scanner.nextLine();
        
        System.out.print("Masukkan jumlah nyawa (1-9): ");
        int nyawa = scanner.nextInt();
        
        // Validasi input
        if (nyawa < 1 || nyawa > 9) {
            nyawa = 9; // Default jika input salah
            System.out.println("Jumlah nyawa diatur ke 9 (default)");
        }
        
        Kucing kucingBaru = new Kucing(nama, warna, nyawa);
        daftarHewan.add(kucingBaru);
        
        System.out.println("\n✅ Kucing baru berhasil dibuat!");
        System.out.println(kucingBaru.displayInfo());
    }
    
    // Method untuk mendemonstrasikan konsep inheritance
    private static void demonstrasiInheritance() {
        System.out.println("\n DEMONSTRASI INHERITANCE:");
        System.out.println("=".repeat(30));
        
        // Membuat objek dengan tipe superclass
        Hewan1 hewanUmum = new Hewan1("Binatang");
        
        // Membuat objek kucing (subclass)
        Kucing kucing = new Kucing("Mimi", "Hitam-Putih");
        
        System.out.println("\n1. Mengakses property dari superclass:");
        System.out.println("Nama hewan umum: " + hewanUmum.getNama());
        System.out.println("Nama kucing: " + kucing.getNama());
        
        System.out.println("\n2. Kucing bisa mengakses method dari superclass:");
        kucing.makan();
        kucing.tidur();
        
        System.out.println("\n3. Method display() - overriding:");
        System.out.println("Display hewan umum:");
        hewanUmum.display();
        
        System.out.println("\nDisplay kucing (override):");
        System.out.println(kucing.displayInfo());
        
        System.out.println("\n4. Polimorfisme:");
        Hewan1 hewanSebagaiKucing = new Kucing("Tom", "Abu-abu");
        
        System.out.println("Tipe data: Hewan, objek: Kucing");
        System.out.println("Nama: " + hewanSebagaiKucing.getNama());
        hewanSebagaiKucing.bersuara(); // Akan memanggil method override
        
        System.out.println("\n5.Tidak bisa mengakses method khusus subclass:");
        System.out.println("Kode: hewanSebagaiKucing.mengeong();");
        System.out.println("ERROR: method mengeong() tidak ada di class Hewan");
    }
}

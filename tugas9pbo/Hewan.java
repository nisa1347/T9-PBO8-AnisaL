/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas9pbo;

public class Hewan {
    private String nama;
    private int jumlahKaki;
    
    public Hewan(String nama, int jumlahKaki) {
        this.nama = nama;
        this.jumlahKaki = jumlahKaki;
    }
    
    public String getNama() {
        return nama;
    }
    
    public int getJumlahKaki() {
        return jumlahKaki;
    }
    
    public String getJenisKaki() {
        return "berkaki " + jumlahKaki;
    }
}

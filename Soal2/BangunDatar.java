/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal2;

public class BangunDatar {
    protected double alas;
    protected double tinggi;
    
    // Constructor default
    public BangunDatar() {
        this.alas = 0;
        this.tinggi = 0;
    }
    
    // Constructor dengan parameter
    public BangunDatar(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    // Getter dan Setter
    public double getAlas() {
        return alas;
    }
    
    public void setAlas(double alas) {
        this.alas = alas;
    }
    
    public double getTinggi() {
        return tinggi;
    }
    
    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }
}

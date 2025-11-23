/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenperpustakaan;

/**
 *
 * @author Sani Rahmatani
 */
public class Buku {
    // 1. Atribut (Minimal 3, Private untuk Encapsulation)
    private String judul;
    private String penulis;
    private int tahunTerbit;
    
    // Atribut tambahan untuk status data
    private boolean isDipinjam;

    // 2. Constructor Berparameter (Minimal 1)
    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.isDipinjam = false; // Default: belum dipinjam
    }

    // 3. Getter dan Setter (Untuk menjaga Encapsulation)
    // Getter
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }
    
    public boolean getIsDipinjam() { // Cek status data
        return isDipinjam;
    }

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setIsDipinjam(boolean isDipinjam) { // Method untuk Ubah data/status
        this.isDipinjam = isDipinjam;
    }

    // 4. Method Tambahan (Minimal 2)
    
    // Method 1: Menampilkan informasi dasar buku
    public void tampilkanInfo() {
        System.out.println("  Judul: " + judul);
        System.out.println("  Penulis: " + penulis);
        System.out.println("  Tahun Terbit: " + tahunTerbit);
        // Method khusus untuk Cek status data
        System.out.println("  Status: " + (isDipinjam ? "Dipinjam" : "Tersedia"));
    }
    
    // Method 2: Mendapatkan jenis buku (akan di-override di Subclass)
    public String getJenisBuku() {
        return "Umum";
    }
}

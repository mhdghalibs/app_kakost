/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class Gambar {
    private int idGambar;
    private byte[] gambar;
    private byte[] gambar1;
    private byte[] gambar2;
    private byte[] gambar3;
    private String deskripsi;

    // Getter & Setter
    public int getIdGambar() { return idGambar; }
    public void setIdGambar(int idGambar) { this.idGambar = idGambar; }

    public byte[] getGambar() { return gambar; }
    public void setGambar(byte[] gambar) { this.gambar = gambar; }
    
    public byte[] getGambar1() { return gambar1; }
    public void setGambar1(byte[] gambar1) { this.gambar1 = gambar1; }
    
    public byte[] getGambar2() { return gambar2; }
    public void setGambar2(byte[] gambar2) { this.gambar2 = gambar2; }
    
    public byte[] getGamba3() { return gambar3; }
    public void setGambar3(byte[] gambar3) { this.gambar3 = gambar3; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}

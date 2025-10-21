/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author USER
 */
public class Konten {
    private int idKos;
    private int idGambar;
    private String namaKos;
    private String harga;
    private String noHp;
    private byte[] gambar1;
    private byte[] gambar2;
    private byte[] gambar3;
    private String deskripsi;

    
    public Konten(int idKos, String namaKos, String harga, String noHp, byte[] gambar1, byte[] gambar2, byte[] gambar3, String deskripsi) {
        this.idKos = idKos;
        this.namaKos = namaKos;
        this.harga = harga;
        this.noHp = noHp;
        this.gambar1 = gambar1;
        this.gambar2 = gambar2;
        this.gambar3 = gambar3;
        this.deskripsi = deskripsi;
    }

    public int getIdKos() { return idKos; }
    public int getIdGambar() { return idGambar; }
    public String getNamaKos() { return namaKos; }
    public String getHarga() { return harga; }
    public String getNoHp() { return noHp; }
    public byte[] getGambar1() { return gambar1; }
    public byte[] getGambar2() { return gambar2; }
    public byte[] getGambar3() { return gambar3; }
    public String getDeskripsi() { return deskripsi; }
}

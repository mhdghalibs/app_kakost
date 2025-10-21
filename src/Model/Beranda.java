package Model;

public class Beranda {
    private int idGambar;
    private byte[] gambar;
    private byte[] gambar1;
    private byte[] gambar2;
    private byte[] gambar3;
    private String deskripsi;
    private String namaKos;

    public Beranda() {}

    public Beranda(int idGambar, byte[] gambar,byte[] gambar1,byte[] gambar2,byte[] gambar3, String deskripsi, String namaKos) {
        this.idGambar = idGambar;
        this.gambar = gambar;
        this.gambar1 = gambar1;
        this.gambar2 = gambar2;
        this.gambar3 = gambar3;
        this.deskripsi = deskripsi;
        this.namaKos = namaKos;
    }

    // Getter dan Setter
    public int getIdGambar() {
        return idGambar;
    }

    public void setIdGambar(int idGambar) {
        this.idGambar = idGambar;
    }

    public byte[] getGambar() {
        return gambar;
    }
    
    public byte[] getGambar1() {
        return gambar1;
    }
    
    public byte[] getGambar2() {
        return gambar2;
    }
    
    public byte[] getGambar3() {
        return gambar3;
    }

    public void setGambar(byte[] gambar) {
        this.gambar = gambar;
    }
    
    public void setGambar1(byte[] gambar1) {
        this.gambar1 = gambar1;
    }
    
    public void setGambar2(byte[] gambar2) {
        this.gambar2 = gambar2;
    }
    
    public void setGambar3(byte[] gambar3) {
        this.gambar3 = gambar3;
    }
    
    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getNamaKos() {
        return namaKos;
    }

    public void setNamaKos(String namaKos) {
        this.namaKos = namaKos;
    }
}

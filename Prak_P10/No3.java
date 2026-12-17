package Prak_P10;

abstract class Produkk {          // nomor 6: jadi abstract
    private String judul;         // nomor 4: private
    private String penulis;       // nomor 4: private

    //No 3 buat method Override
    public Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // nomor 5: getter dan setter
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public String getPenulis() { return penulis; }
    public void setPenulis(String penulis) { this.penulis = penulis; }

    public void getInfoProduk() {
        System.out.println("Judul    : " + getJudul());
        System.out.println("Penulis  : " + getPenulis());
    }
}

class Komik extends Produkk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Judul   : " + getJudul());
        System.out.println("Penulis : " + getPenulis());
        System.out.println("Halaman : " + jumlahHalaman);
    }
}

class Games extends Produkk {
    private int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Judul      : " + getJudul());
        System.out.println("Penulis    : " + getPenulis());
        System.out.println("Waktu main : " + waktuMain + " jam");
    }
}

public class No3 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games game = new Games(30, "Minecraft", "Mojang");

        System.out.println("Komik");
        komik.getInfoProduk();
        System.out.println("Games");
        game.getInfoProduk();
    }
}
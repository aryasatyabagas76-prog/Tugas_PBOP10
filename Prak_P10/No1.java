package Prak_P10;

class Bentuk {
    public void Luas() {
        System.out.println("Hitung Luas");
    }
}

class PersegiPanjang extends Bentuk{
        int panjang;
        int lebar;
        int LuasPP;
        @Override
    public void Luas(){
        LuasPP = panjang * lebar;
        System.out.println("Luas Dari Persegi Panjang Adalah : " + LuasPP);
    }
}

class BujurSangkar extends Bentuk{
    int sisi;
    int LuasBS;
    @Override
    public void Luas(){
        LuasBS = sisi * sisi;
        System.out.println("Luas Dari Bujur Sangkar Adalah : " + LuasBS);
    }
}

class Segitiga extends Bentuk{
    double alas;
    double tinggi;
    double LuasS;
    @Override
    public void Luas(){
        LuasS = 0.5 * alas * tinggi;
        System.out.println("Luas Dari Segitiga Adalah : " + LuasS);
    }
}

class Lingkaran extends Bentuk{
    double r;
    double LuasL;
    @Override
    public void Luas(){
        LuasL = 3.14 * r * r;
        System.out.println("Luas Dari Lingkaran Adalah : " + LuasL);
    }
    
}

public class No1 {
    public static void main(String[] args) {
        Bentuk b;
        PersegiPanjang pp = new PersegiPanjang();
        pp.panjang = 10;
        pp.lebar = 5;
        b = pp;
        b.Luas();
        BujurSangkar bs = new BujurSangkar();
        bs.sisi = 4;
        b = bs;
        b.Luas();
        Segitiga s = new Segitiga();
        s.alas = 8;
        s.tinggi = 11;
        b = s;
        b.Luas();
        Lingkaran l = new Lingkaran();
        l.r = 5;
        b = l;
        b.Luas();
    }
}

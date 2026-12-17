package Prak_P10;

interface Universitas{
void tampilkanData();
}

class UniversitasCianjur implements Universitas{
    String namaUniv = "Universitas Suryakancana";
    String Alamat = "Pasir Gede";
    String no_telp = "08123-3210-3132";
    String Provinsi = "Jawa Barat";
    String Negara = "Indonesia";

    @Override
    public void tampilkanData() {
        System.out.println("Danta Universitas Cianjur");
        System.out.println("Nama Universitas    : " + namaUniv);
        System.out.println("Alamat              : " + Alamat);
        System.out.println("No Telpon           : " + no_telp);
        System.out.println("Provinsi            : " + Provinsi);
        System.out.println("Negara              : " + Negara);
    }
}



public class No2 {
    public static void main(String[] args) {
    Universitas data = new UniversitasCianjur();
    data.tampilkanData();
    }
}

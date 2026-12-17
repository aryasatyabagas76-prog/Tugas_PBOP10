package Prak_P10;

class Kendaraan {
    String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model : " + model);
    }
}

class Mobil extends Kendaraan {
    String nama;
    String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        super.informasi();
    }
}

class Pesawat extends Kendaraan {
    String nama;
    String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        super.informasi();
    }
}

class KapalLaut extends Kendaraan {
    String nama;
    String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        super.informasi();
    }
}

public class No7 {
    public static void main(String[] args) {
        Mobil m = new Mobil("2024", "Avanza", "Darat");
        Pesawat p = new Pesawat("A320", "Garuda", "Udara");
        KapalLaut k = new KapalLaut("Phinisi", "Kapal Pesiar", "Laut");

        m.informasi();
        p.informasi();
        k.informasi();
    }
}
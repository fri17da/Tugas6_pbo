// Parent Class
class Animal {
    public String nama;
    public int umur;

    public Animal(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void info() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
    }
}

// Child Class 1 - Carnivore
class Carnivore extends Animal {
    public String jenisMangsa;

    public Carnivore(String nama, int umur, String jenisMangsa) {
        super(nama, umur);
        this.jenisMangsa = jenisMangsa;
    }

    public void info() {
        System.out.println("=== Karnivora ===");
        super.info();
        System.out.println("Jenis Mangsa : " + jenisMangsa);
    }
}

// Multilevel: Carnivore → Lion
class Lion extends Carnivore {
    public String wilayah;

    public Lion(String nama, int umur, String jenisMangsa, String wilayah) {
        super(nama, umur, jenisMangsa);
        this.wilayah = wilayah;
    }
    public void info() {
        System.out.println(">> Lion");
        super.info();
        System.out.println("Wilayah : " + wilayah);
    }
}

// Multilevel: Lion → AfricanLion
class AfricanLion extends Lion {
    public String populasi;

    public AfricanLion(String nama, int umur, String jenisMangsa, String wilayah, String populasi) {
        super(nama, umur, jenisMangsa, wilayah);
        this.populasi = populasi;
    }

    public void info() {
        System.out.println(">> African Lion");
        super.info();
        System.out.println("Populasi : " + populasi);
    }
}

// Child Class 2 - Herbivore
class Herbivore extends Animal {
    public String jenisTumbuhan;

    public Herbivore(String nama, int umur, String jenisTumbuhan) {
        super(nama, umur);
        this.jenisTumbuhan = jenisTumbuhan;
    }
    
    public void info() {
        System.out.println("=== Herbivora ===");
        super.info();
        System.out.println("Jenis Tumbuhan : " + jenisTumbuhan);
    }
}

// Child Class 3 - Omnivore
class Omnivore extends Animal {
    public String makananFavorit;

    public Omnivore(String nama, int umur, String makananFavorit) {
        super(nama, umur);
        this.makananFavorit = makananFavorit;
    }

    public void info() {
        System.out.println("=== Omnivora ===");
        super.info();
        System.out.println("Makanan Favorit : " + makananFavorit);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        AfricanLion lionAfrika = new AfricanLion("Singa Afrika", 8, "Zebra & Kerbau", "Savanna Afrika", "20.000 ekor");
        Herbivore kuda = new Herbivore("Kuda", 7, "Rumput");
        Omnivore beruang = new Omnivore("Beruang", 10, "Ikan & Buah");

        System.out.println("=== DAFTAR HEWAN ===");
        lionAfrika.info();
        System.out.println("----------------------");
        kuda.info();
        System.out.println("----------------------");
        beruang.info();
    }
}

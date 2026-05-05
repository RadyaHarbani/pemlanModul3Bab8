public class Main {
    public static void main(String[] args) {

        System.out.println("\n-------------------------------------");
        System.out.println("Nama : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------\n");

        Rectangle kotak1 = new Rectangle("merah");
        Rectangle kotak2 = new Rectangle();
        Rectangle kotak3 = new Rectangle();

        kotak1.howToColor();
        kotak2.howToColor();

        kotak3.setKategori(4);
        kotak3.cekCat();
    }
}

interface Colorable {
    void howToColor();
}

class Rectangle implements Colorable {
    private String warna;
    private int kategori;

    public Rectangle() {
    }

    public Rectangle(String warna) {
        this.warna = warna;
    }

    public void howToColor() {
        if (this.warna == null) {
            System.out.println("tidak ada warna, warna bangun kotak masih polos");
        } else {
            System.out.println("bangun kotak sudah diwarnai dengan warna " + this.warna);
        }
    }

    public void setKategori(int kategori) {
        this.kategori = kategori;
    }

    public void cekCat() {
        if (this.kategori == 0) {
            System.out.println("ukuran cat yang cocok untuk bangun kotak dengan ukuran kategori "
                    + this.kategori + " yaitu 2.5L");
        } else {
            System.out.println("ukuran cat yang cocok untuk bangun kotak dengan ukuran kategori "
                    + this.kategori + " yaitu 6.5L");
        }
    }
}
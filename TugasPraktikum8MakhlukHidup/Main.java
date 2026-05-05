public class Main {
    public static void main(String[] args) {

        System.out.println("\n-------------------------------------");
        System.out.println("Nama : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------\n");

        Reptil reptil = new Reptil();

        reptil.makan();        
        reptil.bersuara();     
        reptil.berjalan();    

        reptil.gantiKulit();
        reptil.berjemur();
    }
}
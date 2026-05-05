public class Reptil extends Hewan {

    @Override
    public void bersuara() {
        System.out.println("Reptil mengeluarkan suara mendesis");
    }

    @Override
    public void makan() {
        System.out.println("Reptil memakan serangga");
    }

    public void berjemur() {
        System.out.println("Reptil sedang berjemur untuk mengatur suhu tubuh");
    }

    public void gantiKulit() {
        System.out.println("Reptil sedang melakukan proses pergantian kulit");
    }
}
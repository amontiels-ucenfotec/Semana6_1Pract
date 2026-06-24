
public class Main {
    public static void main(String[] args) {
        // 1 obbjeto de la subclase Gato
        Gato miGato = new Gato("Silvestre");

        // 2Invoca el metod
        System.out.println("--- Probando el sonido del gato ---");
        miGato.hacerSonido();
    }
}
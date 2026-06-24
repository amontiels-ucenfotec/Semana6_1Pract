public class Gato extends  Animal{

    // Constru Gato
    public Gato(String nombreObjeto) {
        // Usamos super()  enviar  nombre al constru clase madre Animal
        super(nombreObjeto);
    }

    // Sobreescribir  metod
    @Override
    public void hacerSonido() {
        // Tip : invoca metod de la clase madre primero
        super.hacerSonido();

        // Agregamos el comportamiento específico de esta subclase
        System.out.println("¡Miau, miau!");
    }
}

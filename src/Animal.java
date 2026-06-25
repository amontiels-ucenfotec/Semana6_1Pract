public abstract class Animal {
    // Atribut
    protected  String nombre;


    //Constru para objeto
    public Animal(String nombreObjeto) {
        this.nombre = nombreObjeto;
    }

    // Meto será heredado
    public void hacerSonido() {
        System.out.println("El animal " + this.nombre + " está haciendo un sonido...");
    }
}
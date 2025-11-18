public class Animal {

    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido generico");
    }

    public void describirAnimal() {
        System.out.println("Nombre del animal: " + nombre);
    }
}

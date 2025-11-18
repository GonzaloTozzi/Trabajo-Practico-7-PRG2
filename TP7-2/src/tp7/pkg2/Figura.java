public abstract class Figura {

    // Atributo protegido: accesible desde las subclases
    protected String nombre;

    // Constructor
    public Figura(String nombre) {
        this.nombre = nombre;
    }

    // Metodo abstracto
    public abstract double calcularArea();

    // Metodo comun
    public void mostrarNombre() {
        System.out.println("Figura: " + nombre);
    }
}

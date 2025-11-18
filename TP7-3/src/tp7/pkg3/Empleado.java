public abstract class Empleado {

    protected String nombre;
    protected String dni;

    public Empleado(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    // Metodo abstracto que cada subclase debe implementar
    public abstract double calcularSueldo();

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("DNI: " + dni);
    }
}

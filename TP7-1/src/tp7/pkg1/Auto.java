public class Auto extends Vehiculo {

    // Atributo propio del auto
    private int cantidadPuertas;

    // Constructor 
    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo); // Llamada al constructor Vehiculo
        this.cantidadPuertas = cantidadPuertas;
    }

    // Sobrescritura del metodo mostrarInfo()
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // reutiliza el metodo 
        System.out.println("Cantidad de puertas: " + cantidadPuertas);
    }
}

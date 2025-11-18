public class Vehiculo {

    // Atributos privados 
    private String marca;
    private String modelo;

    // Constructor: inicializa marca y modelo
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    // informacion
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }
}

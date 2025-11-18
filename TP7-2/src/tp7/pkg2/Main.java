public class Main {
    public static void main(String[] args) {

        // Array de figuras 
        Figura[] figuras = {
            new Circulo(5),
            new Rectangulo(4, 3)
        };

        // Recorrer y mostrar area de cada figura
        for (Figura f : figuras) {
            f.mostrarNombre();
            System.out.println("Area: " + f.calcularArea());
            System.out.println("----------------");
        }
    }
}

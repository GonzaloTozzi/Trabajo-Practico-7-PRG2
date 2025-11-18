public class EmpleadoTemporal extends Empleado {

    private double valorHora;
    private int horasTrabajadas;

    public EmpleadoTemporal(String nombre, String dni, double valorHora, int horasTrabajadas) {
        super(nombre, dni);
        this.valorHora = valorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return valorHora * horasTrabajadas;
    }
}

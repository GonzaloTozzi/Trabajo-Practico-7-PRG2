public class EmpleadoPlanta extends Empleado {

    private double sueldoMensual;

    public EmpleadoPlanta(String nombre, String dni, double sueldoMensual) {
        super(nombre, dni);
        this.sueldoMensual = sueldoMensual;
    }

    @Override
    public double calcularSueldo() {
        return sueldoMensual;
    }
}

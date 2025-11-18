import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        // Lista polimorfica de empleados
        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Juan Perez", "12345678", 250000));
        empleados.add(new EmpleadoTemporal("Maria Lopez", "87654321", 1200, 80));

        // Recorrer y mostrar sueldos 
        for (Empleado e : empleados) {
            e.mostrarDatos();
            System.out.println("Sueldo: " + e.calcularSueldo());
           
            if (e instanceof EmpleadoPlanta) {
                System.out.println("Tipo: Empleado de planta");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("Tipo: Empleado temporal");
            }

            System.out.println("-------------------------");
        }
    }
}

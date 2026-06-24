package EjercicioTres;

public class EmpleadoRH extends Empleado{

    // Constructor
    public EmpleadoRH(String nombre, String apellidos, String puesto) {
        super(nombre, apellidos, puesto);
    }

    // Métodos
    public void contratarEmpleado(Empleado empleado) {
        System.out.println("Empleado contratado.");
    }
}

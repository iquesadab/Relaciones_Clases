package EjercicioTres;

public class Empleado {

    // Atributos
    protected String nombre;
    protected String apellidos;
    protected String puesto;
    public static final int horasTrabajadasDia = 8;
    public static final double pagoHora = 4500.0;

    // Constructor
    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    // Métodos
    public void trabajar(){
        System.out.println(nombre + " está trabajando como " + puesto);
    }

    public double calcularSalario(){
        return horasTrabajadasDia * 5 * pagoHora * 4;
    }
}

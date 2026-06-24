package EjercicioTres;

public class Main {
    public static void main(String[] args){
        EmpleadoRH empleadoRH = new EmpleadoRH("Amanda","Alvarez Quesada","Supervisora");
        System.out.println("El empleado " + empleadoRH.nombre + " recibe un salario mensual de: " + empleadoRH.calcularSalario());
    }
}

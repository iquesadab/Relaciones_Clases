package EjercicioUno;

public class Animal {

    // Atributos
    protected String nombre;
    protected byte edad;
    protected String especie;
    protected double peso;

    // Constructor
    public Animal(String nombre, byte edad, String especie, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
        this.peso = peso;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public byte getEdad() {
        return edad;
    }

    public String getEspecie() {
        return especie;
    }

    public double getPeso() {
        return peso;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(byte edad) {
        this.edad = edad;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    // Métodos
    public void hacerSonido(){
        System.out.println("Cada animal tienen un sonido en particular");
    }
}

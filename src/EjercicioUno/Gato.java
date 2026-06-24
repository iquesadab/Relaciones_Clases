package EjercicioUno;

public class Gato extends Animal{

    // Atributos
    private String raza;

    // Constructor
    public Gato(String nombre, byte edad, String especie, double peso, String raza) {
        super(nombre, edad, especie, peso);
        this.raza = raza;
    }

    // Getter
    public String getRaza() {
        return raza;
    }

    // Setter
    public void setRaza(String raza) {
        this.raza = raza;
    }

    // Métodos
    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("El gato maulla y también ronronea");
    }
}


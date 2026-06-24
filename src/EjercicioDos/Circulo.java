package EjercicioDos;

public class Circulo extends Figura{

    // Atributos
    private double radio;

    // Constructor
    public Circulo(double radio) {
        this.radio = radio;
    }

    // Getter
    public double getRadio() {
        return radio;
    }

    // Setter
    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Métodos
    @Override
    public double calcularArea(){
        return Math.PI * radio * radio;
    }
    @Override
    public double calcularPerimetro(){
        return 2 * Math.PI * radio;
    }
}

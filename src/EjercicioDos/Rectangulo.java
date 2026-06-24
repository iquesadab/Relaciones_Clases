package EjercicioDos;

public class Rectangulo extends Figura{

    // Atributos
    private double base;
    private double altura;

    // Constructor
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Getters
    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    // Setters
    public void setBase(double base) {
        this.base = base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    // Métodos
    @Override // Sobrescribe el metodo de la clase Figura para calcular el área del rectángulo
    public double calcularArea(){
        return (base * altura);
    }
    @Override // Sobrescribe el metodo de la clase Figura para calcular el perímetro del rectángulo
    public double calcularPerimetro(){
        return 2 * (base + altura);
    }
}

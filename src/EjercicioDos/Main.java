package EjercicioDos;

public class Main {
    public static void main(String[] args){

    Rectangulo rectangulo = new Rectangulo(3, 5);
    System.out.println("El área del rectángulo es: " + rectangulo.calcularArea());
    System.out.println("El perímetro del rectángulo es: " + rectangulo.calcularPerimetro());

    Circulo circulo = new Circulo(4);
    System.out.println("El área del circulo es: " + circulo.calcularArea());
    System.out.println("El perímetro del circulo es: " + circulo.calcularPerimetro());
    }
}

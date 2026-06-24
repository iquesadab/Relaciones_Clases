package EjercicioCuatro;

public abstract class Cuenta {

    // Atributos
    protected double saldo;

    // Constructor
    public Cuenta(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
        }
    }

    // Getter
    public double getSaldo() {
        return saldo;
    }

    // Métodos
    public abstract double depositar(double monto);

    public abstract double retirar(double monto);
}

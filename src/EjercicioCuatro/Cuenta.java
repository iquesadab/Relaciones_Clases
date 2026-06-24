package EjercicioCuatro;

public class Cuenta {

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
    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito realizado. Saldo actual: $" + saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor a 0.");
        }
        return saldo;
    }

    public double retirar(double monto) {
        if (monto > saldo) {
            System.out.println("Fondos insuficientes.");
            return saldo;
        }
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return saldo;
        }
        saldo -= monto;
        return saldo;
    }
}

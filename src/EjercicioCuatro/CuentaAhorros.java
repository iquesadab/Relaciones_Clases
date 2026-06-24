package EjercicioCuatro;

public class CuentaAhorros extends Cuenta{

    // Constructor
    public CuentaAhorros(double saldo) {
        super(saldo);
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
        if ((saldo - monto) < 100) {
            System.out.println("Lo sentimos, este retiro dejaría su cuenta por debajo del saldo mínimo permitido de $100.");
            return saldo;
        }
        saldo -= monto;
        return saldo;
    }
}

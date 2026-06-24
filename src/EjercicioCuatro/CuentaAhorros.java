package EjercicioCuatro;

public class CuentaAhorros extends Cuenta{

    // Constructor
    public CuentaAhorros(double saldo) {
        super(saldo);
    }

    // Métodos
    public double retirar(double monto) {
        if ((saldo - monto) < 100) {
            System.out.println("Lo sentimos, este retiro dejaría su cuenta por debajo del saldo mínimo permitido de $100.");
            return saldo;
        }
        return super.retirar(monto);
    }
}

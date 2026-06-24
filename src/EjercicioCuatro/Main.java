package EjercicioCuatro;

public class Main {
    public static void main (String[] args){

        // Cuenta de ahorros
        CuentaAhorros cuentaAhorros = new CuentaAhorros(500);

        System.out.println("\n*** CUENTA DE AHORROS ***");
        System.out.println("Saldo inicial: $" + cuentaAhorros.getSaldo());

        cuentaAhorros.retirar(200);
        System.out.println("Saldo después del retiro: $" + cuentaAhorros.getSaldo());

        cuentaAhorros.retirar(250);
        System.out.println("Saldo después del intento de retiro: $" + cuentaAhorros.getSaldo());

        cuentaAhorros.depositar(100);
        System.out.println("Saldo después del depósito: $" + cuentaAhorros.getSaldo());
    }
}

public class Main {

    public static void main(String[] args) {

        // Crear dos cuentas bancarias
        CuentaBancaria cuenta1 = new CuentaBancaria(
                "Juan Pérez",
                "123456789",
                1000);

        CuentaBancaria cuenta2 = new CuentaBancaria(
                "María López",
                "987654321",
                2000);

        // Depósitos
        cuenta1.depositar(500);
        cuenta2.depositar(300);

        // Retiros con if-else
        if (cuenta1.retirar(800)) {
            System.out.println("Retiro exitoso en la cuenta 1.");
        } else {
            System.out.println("Saldo insuficiente en la cuenta 1.");
        }

        if (cuenta2.retirar(5000)) {
            System.out.println("Retiro exitoso en la cuenta 2.");
        } else {
            System.out.println("Saldo insuficiente en la cuenta 2.");
        }

        // Varias transacciones usando un ciclo
        double[] transacciones = {100, 200, 150};

        System.out.println("\nTransacciones adicionales:");

        for (double monto : transacciones) {
            cuenta1.depositar(monto);
        }

        // Mostrar saldos finales
        System.out.println("\nSaldo final cuenta 1: $" + cuenta1.consultarSaldo());
        System.out.println("Saldo final cuenta 2: $" + cuenta2.consultarSaldo());
    }
}
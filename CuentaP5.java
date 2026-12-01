package practica5;

/**
 * CuentaP5 - Administracion sincronizada del saldo.
 * Responsable: Gabi (rama feature/cuenta)
 *
 * Todos los metodos que leen o modifican el saldo son synchronized:
 * solo un hilo a la vez puede entrar a cualquiera de ellos sobre la
 * MISMA cuenta (el candado es el propio objeto cuenta).
 */
public class CuentaP5 {

    private final int numero;
    private final String titular;
    private double saldo;

    public CuentaP5(int numero, String titular, double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    /**
     * Retira la cantidad solo si hay saldo suficiente.
     * @return true si el retiro se realizo, false si fue rechazado.
     */
    public synchronized boolean retirar(double cantidad) {
        String hilo = Thread.currentThread().getName();
        if (cantidad <= 0) {
            System.out.println("[" + hilo + "] RETIRO RECHAZADO en cuenta " + numero
                    + ": cantidad invalida $" + cantidad);
            return false;
        }
        System.out.println("[" + hilo + "] Intenta retirar $" + cantidad
                + " de la cuenta " + numero + " (saldo actual $" + saldo + ")");
        if (cantidad > saldo) {
            System.out.println("[" + hilo + "] RETIRO RECHAZADO: saldo insuficiente en cuenta "
                    + numero + " (saldo $" + saldo + ")");
            return false;
        }
        pausa(); // simula el tiempo de procesamiento; nadie mas puede entrar mientras tanto
        saldo -= cantidad;
        System.out.println("[" + hilo + "] RETIRO EXITOSO de $" + cantidad
                + " en cuenta " + numero + " -> nuevo saldo $" + saldo);
        return true;
    }

    /** Deposita la cantidad (debe ser mayor que 0). */
    public synchronized void depositar(double cantidad) {
        String hilo = Thread.currentThread().getName();
        if (cantidad <= 0) {
            System.out.println("[" + hilo + "] DEPOSITO RECHAZADO en cuenta " + numero
                    + ": cantidad invalida $" + cantidad);
            return;
        }
        double anterior = saldo;
        pausa();
        saldo = anterior + cantidad;
        System.out.println("[" + hilo + "] DEPOSITO EXITOSO de $" + cantidad
                + " en cuenta " + numero + " -> nuevo saldo $" + saldo);
    }

    /** Devuelve el saldo actual de forma segura. */
    public synchronized double consultarSaldo() {
        return saldo;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    @Override
    public String toString() {
        return "Cuenta " + numero + " (" + titular + ")";
    }

    private void pausa() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

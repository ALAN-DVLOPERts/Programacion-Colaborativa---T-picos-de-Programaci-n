package practica5;

/**
 * DepositoP5 - Hilo que realiza un deposito.
 * Responsable: Gera (rama feature/depositos)
 */
public class DepositoP5 extends Thread {

    private final CuentaP5 cuenta;
    private final double cantidad;
    private final HistorialP5 historial;

    public DepositoP5(String nombre, CuentaP5 cuenta, double cantidad, HistorialP5 historial) {
        super(nombre);
        this.cuenta = cuenta;
        this.cantidad = cantidad;
        this.historial = historial;
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Hilo de DEPOSITO iniciado: $" + cantidad
                + " a la cuenta " + cuenta.getNumero());
        cuenta.depositar(cantidad);
        if (historial != null) {
            historial.registrar("DEPOSITO $" + cantidad + " cuenta " + cuenta.getNumero() + " -> EXITOSO");
        }
        System.out.println("[" + getName() + "] Hilo de DEPOSITO terminado");
    }
}

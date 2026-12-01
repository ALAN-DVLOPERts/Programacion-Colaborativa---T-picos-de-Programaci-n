package practica5;

/**
 * ConsultaP5 - Hilo que consulta el saldo varias veces mientras
 * otros hilos hacen operaciones.
 * Responsable: Jose (rama feature/consultas)
 */
public class ConsultaP5 extends Thread {

    private final CuentaP5 cuenta;
    private final int repeticiones;
    private final HistorialP5 historial;
    private boolean todasValidas = true;

    public ConsultaP5(String nombre, CuentaP5 cuenta, int repeticiones, HistorialP5 historial) {
        super(nombre);
        this.cuenta = cuenta;
        this.repeticiones = repeticiones;
        this.historial = historial;
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Hilo de CONSULTA iniciado sobre la cuenta " + cuenta.getNumero());
        for (int i = 1; i <= repeticiones; i++) {
            double saldo = cuenta.consultarSaldo();
            boolean valido = saldo >= 0;
            if (!valido) {
                todasValidas = false;
            }
            System.out.println("[" + getName() + "] Consulta " + i + "/" + repeticiones
                    + ": saldo de la cuenta " + cuenta.getNumero() + " = $" + saldo
                    + (valido ? " (valido)" : " (INVALIDO: negativo)"));
            if (historial != null) {
                historial.registrar("CONSULTA cuenta " + cuenta.getNumero() + " -> $" + saldo);
            }
            try {
                Thread.sleep(40);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("[" + getName() + "] Hilo de CONSULTA terminado");
    }

    /** true si ninguna consulta vio un saldo negativo. */
    public boolean isTodasValidas() {
        return todasValidas;
    }
}

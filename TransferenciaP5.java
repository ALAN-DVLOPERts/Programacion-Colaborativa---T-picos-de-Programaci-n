package practica5;

/**
 * TransferenciaP5 - Transferencia segura entre dos cuentas.
 * Responsable: Armando (rama feature/transferencias)
 *
 * PROBLEMA: si un hilo transfiere A->B y otro B->A al mismo tiempo, y cada uno
 * bloquea primero su cuenta origen, el primero espera a B y el segundo espera a A:
 * INTERBLOQUEO (deadlock), ninguno avanza nunca.
 *
 * SOLUCION: bloquear SIEMPRE las dos cuentas en el mismo orden (la de menor
 * numero primero). Asi es imposible que dos hilos se esperen en circulo.
 * Mientras se tienen ambos candados, el retiro y el deposito ocurren como una
 * sola operacion: nadie ve el dinero "a medio camino".
 */
public class TransferenciaP5 extends Thread {

    private final CuentaP5 origen;
    private final CuentaP5 destino;
    private final double cantidad;
    private final HistorialP5 historial;
    private boolean exitosa;

    public TransferenciaP5(String nombre, CuentaP5 origen, CuentaP5 destino,
                           double cantidad, HistorialP5 historial) {
        super(nombre);
        if (origen == destino) {
            throw new IllegalArgumentException("La cuenta origen y destino deben ser distintas");
        }
        this.origen = origen;
        this.destino = destino;
        this.cantidad = cantidad;
        this.historial = historial;
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Hilo de TRANSFERENCIA iniciado: $" + cantidad
                + " de la cuenta " + origen.getNumero() + " a la cuenta " + destino.getNumero());

        // Orden global de bloqueo: primero la cuenta con numero menor
        CuentaP5 primera = origen.getNumero() < destino.getNumero() ? origen : destino;
        CuentaP5 segunda = (primera == origen) ? destino : origen;

        synchronized (primera) {
            synchronized (segunda) {
                // retirar() y depositar() son synchronized sobre la misma cuenta;
                // como este hilo ya tiene el candado, puede entrar (son reentrantes).
                exitosa = origen.retirar(cantidad);
                if (exitosa) {
                    destino.depositar(cantidad);
                }
            }
        }

        String resultado = exitosa ? "EXITOSA" : "RECHAZADA (saldo insuficiente)";
        if (historial != null) {
            historial.registrar("TRANSFERENCIA $" + cantidad + " cuenta " + origen.getNumero()
                    + " -> cuenta " + destino.getNumero() + " -> " + resultado);
        }
        System.out.println("[" + getName() + "] Hilo de TRANSFERENCIA terminado: " + resultado);
    }

    public boolean isExitosa() {
        return exitosa;
    }
}

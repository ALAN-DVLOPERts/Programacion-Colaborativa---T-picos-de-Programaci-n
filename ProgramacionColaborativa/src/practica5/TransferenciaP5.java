package practica5;

/**
 * Hilo que transfiere una cantidad entre dos cuentas.
 * Para evitar interbloqueos, siempre adquiere los monitores en orden
 * ascendente por número de cuenta.
 */
public class TransferenciaP5 extends Thread {
    private final CuentaP5 origen;
    private final CuentaP5 destino;
    private final double cantidad;
    private final HistorialP5 historial;
    private volatile boolean exitoso;

    public TransferenciaP5(String nombre, CuentaP5 origen, CuentaP5 destino,
                           double cantidad, HistorialP5 historial) {
        super(nombre);
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Las cuentas de origen y destino son obligatorias.");
        }
        if (historial == null) {
            throw new IllegalArgumentException("El historial es obligatorio.");
        }
        this.origen = origen;
        this.destino = destino;
        this.cantidad = cantidad;
        this.historial = historial;
    }

    @Override
    public void run() {
        if (origen == destino) {
            exitoso = false;
            historial.registrar(getName() + " | transferencia de $" + cantidad
                    + " cancelada: origen y destino son la misma cuenta.");
            return;
        }

        CuentaP5 primera = origen.getNumero() < destino.getNumero() ? origen : destino;
        CuentaP5 segunda = primera == origen ? destino : origen;

        synchronized (primera) {
            synchronized (segunda) {
                // La validación y ambos cambios ocurren bajo los dos bloqueos.
                if (Double.isFinite(cantidad) && cantidad > 0
                        && origen.retirar(cantidad)) {
                    destino.depositar(cantidad);
                    exitoso = true;
                } else {
                    exitoso = false;
                }
            }
        }

        if (exitoso) {
            historial.registrar(getName() + " | transferencia de $" + cantidad
                    + " de la cuenta " + origen.getNumero() + " a la cuenta "
                    + destino.getNumero() + " completada.");
        } else {
            historial.registrar(getName() + " | transferencia de $" + cantidad
                    + " de la cuenta " + origen.getNumero() + " a la cuenta "
                    + destino.getNumero() + " rechazada: cantidad inválida o saldo insuficiente.");
        }
    }

    public boolean fueExitoso() {
        return exitoso;
    }
}

package practica5;

/*
 * PRÁCTICA 5 — PROGRAMACIÓN CONCURRENTE Y DESARROLLO COLABORATIVO CON GITHUB
 * Caso: sistema bancario con operaciones concurrentes.
 *
 * Clases que vamos a trabajar en este paquete (cada quien en su rama):
 *
 *  1. CuentaP5        - Gabriela Santander   (feature/cuenta)
 *     Administración sincronizada del saldo.
 *       public CuentaP5(int numero, double saldoInicial)
 *       public int getNumero()
 *       public synchronized boolean retirar(double cantidad)
 *       public synchronized void depositar(double cantidad)
 *       public synchronized double consultarSaldo()
 *
 *  2. RetiroP5        - Gerardo Cansino      (feature/retiros)
 *     Hilo (extends Thread) que solicita retiros.
 *       public RetiroP5(String nombre, CuentaP5 cuenta, double cantidad, HistorialP5 historial)
 *       public boolean fueExitoso()
 *
 *  3. DepositoP5      - Armando Vicuña       (feature/depositos)
 *     Hilo (extends Thread) que realiza depósitos.
 *       public DepositoP5(String nombre, CuentaP5 cuenta, double cantidad, HistorialP5 historial)
 *       public boolean fueExitoso()
 *
 *  4. ConsultaP5      - José Vigueras        (feature/consultas)
 *     Hilo (extends Thread) que consulta el saldo mientras otros operan.
 *       public ConsultaP5(String nombre, CuentaP5 cuenta, int veces, HistorialP5 historial)
 *
 *  5. TransferenciaP5 - Kevin Guerrero       (feature/transferencias)
 *     Hilo (extends Thread) que transfiere entre dos cuentas sin interbloqueos
 *     (bloquear siempre primero la cuenta con número menor).
 *       public TransferenciaP5(String nombre, CuentaP5 origen, CuentaP5 destino, double cantidad, HistorialP5 historial)
 *       public boolean fueExitoso()
 *
 *  6. HistorialP5     - Yareli Gaspar        (feature/historial)
 *     Registro de operaciones protegido frente a escrituras simultáneas.
 *       public synchronized void registrar(String movimiento)
 *       public synchronized List<String> obtenerMovimientos()
 *       public synchronized int totalMovimientos()
 *
 *  7. MainP5          - Alan Alvarado (líder) (feature/simulacion)
 *     Integración: crea las cuentas, lanza los hilos con start(), espera con join()
 *     y ejecuta las pruebas de concurrencia.
 *
 * Reglas:
 *  - Nadie modifica main directamente; cada quien trabaja en su rama y abre un Pull Request.
 *  - Los hilos extienden Thread, sobrescriben run() y se inician con start().
 *  - Las modificaciones del saldo van con synchronized y un retiro nunca deja saldo negativo.
 *  - Cada mensaje en consola indica el hilo, la operación y el resultado.
 *  - Orden de merge: CuentaP5 y HistorialP5, luego las operaciones y al final MainP5.
 *
 * Pruebas a realizar en MainP5:
 *  - PRUEBA OBLIGATORIA: saldo inicial $1,000 y dos hilos que retiran $700 cada uno;
 *    solo debe completarse un retiro y quedar $300.
 *  - Dos retiros que juntos exceden el saldo: no se retira más de lo disponible.
 *  - Dos depósitos simultáneos: ambos importes se suman.
 *  - Retiro y depósito simultáneos: saldo final consistente.
 *  - Varias operaciones concurrentes: no se pierde ni duplica dinero.
 *  - Consultas durante operaciones: saldo válido y consistente.
 *  - Transferencias entre dos cuentas e historial concurrente.
 */
public class mainP5 {

	public static void main(String[] args) {
		// TODO: aquí se integrarán las operaciones y las pruebas (feature/simulacion).
		System.out.println("Práctica 5: sistema bancario con operaciones concurrentes");
	}
}

package practica5;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * HistorialP5 - Registro seguro de operaciones.
 * Responsable: Yareli (rama feature/historial)
 *
 * Varios hilos escriben al mismo tiempo. ArrayList NO es seguro para hilos,
 * por eso todos los metodos son synchronized: asi no se pierden registros
 * ni se corrompe la lista.
 */
public class HistorialP5 {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private final List<String> registros = new ArrayList<>();
    private int contador = 0;

    /** Agrega una operacion al historial (seguro con varios hilos). */
    public synchronized void registrar(String operacion) {
        contador++;
        String linea = String.format("#%03d %s [%s] %s",
                contador,
                LocalTime.now().format(FORMATO),
                Thread.currentThread().getName(),
                operacion);
        registros.add(linea);
    }

    /** Devuelve una COPIA de los registros para que nadie modifique la lista original. */
    public synchronized List<String> obtenerRegistros() {
        return new ArrayList<>(registros);
    }

    public synchronized int totalRegistros() {
        return registros.size();
    }

    public synchronized void limpiar() {
        registros.clear();
        contador = 0;
    }

    public synchronized void imprimir() {
        System.out.println("----- HISTORIAL DE OPERACIONES (" + registros.size() + " registros) -----");
        for (String r : registros) {
            System.out.println(r);
        }
        System.out.println("------------------------------------------------------------");
    }
}

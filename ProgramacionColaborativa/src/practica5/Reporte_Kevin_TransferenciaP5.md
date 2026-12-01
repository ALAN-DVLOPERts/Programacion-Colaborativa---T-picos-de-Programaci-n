# Aportación de Kevin Guerrero — TransferenciaP5

## Objetivo

Implementar el hilo `TransferenciaP5`, encargado de mover dinero entre dos instancias de `CuentaP5` sin que transferencias simultáneas en sentidos opuestos provoquen un interbloqueo.

## Funcionamiento

La clase extiende `Thread` y recibe nombre, cuenta de origen, cuenta destino, cantidad e historial. En `run()`, toma los monitores de ambas cuentas en orden ascendente según su número. De esta manera, cualquier par de transferencias concurrentes intenta adquirir los mismos bloqueos en el mismo orden. Mientras sostiene ambos bloqueos, valida que la cantidad sea positiva y finita, retira el importe de la cuenta origen y lo deposita en la cuenta destino. Si el retiro falla, el depósito no se realiza. Las cuentas iguales y cantidades inválidas también se rechazan.

El resultado queda disponible mediante `fueExitoso()`. Al terminar, el hilo registra en el historial si la transferencia se completó o por qué fue rechazada. Para usarlo, la integración crea el objeto y lo inicia con `start()`; el hilo principal debe esperar su término con `join()` antes de consultar el resultado o el saldo final.

## Sincronización y consistencia

El orden estable de bloqueos elimina el ciclo de espera que podría causar un deadlock. La sección crítica conjunta hace que el retiro y el depósito se comporten como una sola operación respecto de otras transferencias que respetan los mismos monitores. La consulta de saldos individuales continúa protegida por los métodos sincronizados de `CuentaP5`. Se asume que `retirar` rechaza saldos insuficientes y que `depositar` aplica las validaciones propias de la clase de cuenta.

## Pruebas de integración sugeridas

1. Transferencia válida: origen con $1,000, transferir $350; verificar origen $650, destino incrementado en $350 e historial actualizado.
2. Saldo insuficiente: intentar transferir más de lo disponible; verificar que el destino no aumente.
3. Transferencias inversas concurrentes: iniciar A→B y B→A a la vez, unir ambos hilos y confirmar que terminan y que el total de ambas cuentas se conserva.
4. Cantidad nula, negativa o no finita: verificar rechazo sin cambio de saldo.
5. Mismo objeto como origen y destino: verificar rechazo sin modificación.

## Evidencia

La evidencia de ejecución se completa al integrar esta clase con `CuentaP5` y `HistorialP5` en el repositorio del equipo. En este espacio de trabajo esas clases y el remoto GitHub de la práctica no están disponibles, así que no se atribuyen resultados de ejecución que todavía no se observaron.

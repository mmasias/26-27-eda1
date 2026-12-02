# Reto 006: máquinas expendedoras

La tabla de modelado se entrega antes del código en [modelo.md](./modelo.md). Las observaciones e hipótesis de la fase 1 están en [observaciones.md](./observaciones.md).

## Ejecutar

Con Java instalado, desde esta carpeta:

```text
javac *.java
java -ea Main
```

`Main` ejecuta y muestra las comprobaciones. `-ea` activa las precondiciones de las estructuras propias.

## Fase 4: decisiones y casos límite

| Caso | Decisión | Comportamiento que imprime `Main` |
|---|---|---|
| Saldo insuficiente | No vende; pide más dinero o permite cancelar y conserva el saldo | Saldo y precio, con indicación de insertar dinero o cancelar |
| Canal agotado | No vende y no pierde el saldo | Canal agotado; saldo conservado |
| Código inexistente | No vende y no pierde el saldo | Código inexistente; saldo conservado |
| Sin monedas para el cambio | Rechaza la venta y devuelve todas las monedas pendientes | Venta rechazada; monedas devueltas y saldo cero |
| Tubo lleno | Rechaza la moneda antes de sumarla al saldo | Moneda rechazada; saldo sin cambios |
| Cancelación | Devuelve las monedas pendientes, no monedas inventadas del monedero | Compra cancelada; monedas devueltas y saldo cero |
| Cambio que derrota al método voraz | Busca otra combinación exacta antes de rechazar | Para 60 c con una moneda de 50 c y tres de 20 c, devuelve tres monedas de 20 c |
| Venta normal y reposición | Dispensa una unidad y devuelve cambio disponible; FIFO conserva el orden | Venta con cambio y comprobación de que la unidad más antigua sale primero |

Todos los precios y saldos se representan en céntimos enteros; los precios son múltiplos de 5 porque esa es la moneda de menor valor aceptada. Una moneda aceptada reserva un hueco de su tubo; ese hueco se libera al cancelar o se ocupa al completar la venta. Así, la capacidad no se excede al liquidar el pago.

## Fase 5: alcance y nota final

No implementé tarjeta, historial ni categorías: son extensiones y no hacen falta para demostrar el núcleo solicitado. Tampoco usé árbol: la búsqueda lineal por código es suficiente para el tamaño supuesto.

**Decisión ajustada al implementar:** para mantener el ejemplo pequeño, todos los tubos reciben una misma capacidad configurable, en vez de configurar un límite distinto para cada denominación. Cada tipo sigue separado y limitado.

**Decisión mantenida aunque cueste:** usé nodos enlazados propios para `Lista`, `Cola` y `Pila`, en lugar de las colecciones listas del lenguaje. La búsqueda de cambio también evita el atajo voraz y examina combinaciones acotadas sin recursión. Esa elección hace visible cómo se guardan y extraen los datos y permite respetar la capacidad real.

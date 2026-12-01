# Reto 006: Máquinas expendedoras

Todos los importes del modelo se expresan en céntimos de euro para trabajar con enteros exactos (`200` = 2 €, `100` = 1 €, `50` = 50 cts, `20` = 20 cts, `10` = 10 cts, `5` = 5 cts).

## Fase 1: Observación

```
+----------------------+--------------+
|  [33]   [34]   [35]  |   Pantalla   |
|  [43]   [44]   [45]  |   Teclado    |
|  [53]   [54]   [55]  |  (O) Monedas |
|                      |  [Cancelar]  |
|   [ Cajón salida ]   | [Devolución] |
+----------------------+--------------+
```

- **Interior y reposición:** La máquina contiene varios canales identificados por un código numérico. Cada canal guarda unidades de un único producto con un precio fijo. Al reponer, el técnico carga las unidades nuevas detrás de las que ya había, de modo que una unidad repuesta ayer sale siempre antes que una repuesta hoy.
- **Monedas y cancelación:** Solo se aceptan monedas de 5, 10, 20 y 50 céntimos, y de 1 y 2 euros; cualquier otra se rechaza al instante. Cada moneda aceptada suma al saldo mostrado en pantalla y queda retenida aparte mientras no se confirme la compra. Si el usuario pulsa cancelar, recupera las monedas que acaba de introducir.
- **Situaciones anómalas y cambio:** Si el código pulsado no existe, el canal está vacío o el saldo no alcanza, la máquina avisa en pantalla sin hacer perder el saldo al cliente. El cambio sale de tubos independientes por tipo de moneda con capacidad máxima; si no hay monedas suficientes para formar el cambio exacto, la venta se rechaza y se devuelve lo insertado. Cuando el tubo de una moneda está lleno, las monedas que sobran pasan a una caja de recaudación aparte que nunca se usa para dar cambio.

## Fase 2: Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Unidades de un canal (`unidades`) | Por detrás, al reponer un lote indicando el día | Por delante, al dispensar en cada venta | `Cola` | `Pila`: saldría primero la unidad recién repuesta y las más antiguas quedarían al fondo sin venderse |
| Monedas introducidas por el cliente (`monedasInsertadas`) | Una a una cuando el usuario inserta una moneda válida | Al cancelar salen hacia el usuario en orden inverso; al vender pasan a los tubos | `Pila` | Solo un entero `saldo`: sabríamos cuánto dinero hay, pero al cancelar habría que sacar monedas de los tubos de cambio y quizá no coincidan con lo insertado |
| Monedas de un tubo de cambio (`monedas` en `Tubo`) | Por la boca superior del tubo, hasta llegar a su capacidad máxima | Por la misma boca al entregar el cambio | `Pila` | `Cola`: al tener el mismo valor todas las monedas de un tubo también funcionaría, pero la pila refleja mejor que entran y salen por el mismo extremo |
| Canales de la máquina (`canales`) | Al montar la máquina, comprobando que no se repita el código | Se recorren uno a uno buscando el código seleccionado | `Lista` | Árbol binario de búsqueda: una máquina tiene pocos canales, el recorrido lineal es instantáneo y evita implementar y mantener un árbol sin recursión |
| Tubos de monedas (`tubos`) | Al construir la máquina, ordenados de 2 € a 5 céntimos | Se recorren en ese orden para buscar un tubo o entregar cambio | `Lista` | Seis variables sueltas (`tubo200`, `tubo100`, ...) o un árbol: con variables sueltas se duplica código con `switch` en cada operación; con un árbol no ganamos nada porque siempre son 6 denominaciones fijas |
| Caja de sobrantes (`cajaSobrantes`) | Cuando tras una venta una moneda no cabe en su tubo porque está lleno | No sale para dar cambio; solo se consulta el importe acumulado | Entero (`int`) | `Pila` o `Cola`: esas monedas no se reutilizan en la operación normal de la máquina, así que no importa su orden individual sino solo cuánto se ha acumulado |

Además, la máquina mantiene un entero derivado `saldo` actualizado al insertar o devolver monedas para consultar el importe acumulado sin vaciar `monedasInsertadas`.

### Decisión sobre los árboles

En este núcleo **no se utiliza árbol**. Ningún elemento obligatorio de la máquina tiene una relación jerárquica: los canales forman una colección pequeña y plana que se consulta por código, y los seis tubos de monedas son fijos y se recorren siempre de mayor a menor valor. Introducir un árbol sin recursión aumentaría la complejidad del código sin aportar una mejora real al modelo. El árbol sí tendría sentido natural en la extensión opcional del menú por categorías (por ejemplo, Bebidas -> Frías -> Agua), que no se incluye para mantener un núcleo pequeño y fácil de defender.

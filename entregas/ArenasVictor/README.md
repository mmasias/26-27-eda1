# Reto 006: máquinas expendedoras (Arenas Victor)

## Tabla de modelado

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Unidades de un canal (`unidades`)|Por detrás de la espiral, al reponer|Por delante, al vender|`Cola`|`Pila`: saldría antes la unidad repuesta hoy que la de ayer|
|Monedas de un tubo de cambio (`monedas` de `TuboMonedas`)|Al cobrar una venta, si el tubo no está lleno|De una en una, al dar cambio|`Pila` (la capacidad la controla el tubo)|`Cola`: todas las monedas de un tubo valen lo mismo, así que el orden no cambia nada. La pila es lo más simple y su tamaño indica si el tubo está lleno|
|Monedas insertadas en la compra actual (`monedasInsertadas`)|Al insertar cada moneda|Al cancelar se devuelven al usuario; al vender pasan a los tubos|`Pila`|`Cola`: también devolvería las mismas monedas, solo que en el orden en que entraron. Al usuario no le importa el orden de la devolución, así que basta la pila, que es la más simple (con ella salen en orden inverso, caso 6). Solo un número con el saldo: sabríamos cuánto devolver pero no con qué monedas, y la máquina tendría que fabricar cambio|
|Canales de la máquina (`canales`)|Al montar la máquina, cada uno con su código|Se buscan por código en cada selección y se listan en orden en la pantalla|`ArbolCanales` (árbol binario de búsqueda por código)|`Lista`: para encontrar un código hay que recorrerla desde el principio, y para mostrarla en orden hay que mantenerla ordenada a mano. El árbol hace las dos cosas por cómo está construido, siempre que los canales se instalen empezando por los códigos centrales|
|Tubos de cambio (`tubos`)|Uno por cada valor (2 €, 1 €, 50, 20, 10, 5), al montar la máquina|Se recorren de mayor a menor valor al calcular el cambio|`Lista` ordenada de mayor a menor|`Pila` o `Cola`: solo dejan ver el primer elemento, y para dar cambio hay que mirar todos los tubos en orden sin sacarlos|
|Cajón de recaudación (`cajonRecaudacion`)|Cuando una moneda llega a un tubo lleno|Nunca durante el uso; solo lo vacía el técnico|Ninguna, basta un total acumulado|`Pila`: nunca se saca nada de él para dar cambio, así que no importa el orden ni qué monedas son|


### Salida del programa

```

PANTALLA - CANALES EN ORDEN DE CODIGO (RECORRIDO DEL ARBOL)
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
Canal 12 - Cafe - 60c - Quedan: 0
Canal 23 - Chicle - 40c - Quedan: 2
Canal 33 - Agua - 80c - Quedan: 3
Canal 43 - Chocolatina - 1,30€ - Quedan: 2

VENTA NORMAL - Agua (80c) pagando con 1€
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
2,00€:[0] | 1,00€:[0] | 50c:[0] | 20c:[2] | 10c:[2] | 5c:[0] | Cajon: 0c
  PANTALLA > Saldo: 1,00€
  PANTALLA > Dispensado: Agua (repuesta el dia 1)
  PANTALLA > Cambio 20c: 20c
2,00€:[0] | 1,00€:[1] | 50c:[0] | 20c:[1] | 10c:[2] | 5c:[0] | Cajon: 0c

REPOSICION - Lo repuesto ayer sale antes que lo de hoy
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
  PANTALLA > Saldo: 50c
  PANTALLA > Saldo: 70c
  PANTALLA > Saldo: 80c
  PANTALLA > Dispensado: Agua (repuesta el dia 1)
  PANTALLA > Pago exacto: no hay cambio que devolver
  PANTALLA > Saldo: 50c
  PANTALLA > Saldo: 70c
  PANTALLA > Saldo: 80c
  PANTALLA > Dispensado: Agua (repuesta el dia 2)
  PANTALLA > Pago exacto: no hay cambio que devolver

CASO 1 - SALDO INSUFICIENTE - Se pide mas dinero y el saldo se conserva
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
  PANTALLA > Saldo: 50c
  PANTALLA > Agua cuesta 80c. Faltan 30c
  PANTALLA > Saldo: 1,00€
  PANTALLA > Dispensado: Agua (repuesta el dia 1)
  PANTALLA > Cambio 20c: 20c

CASO 2 - CANAL AGOTADO - No se dispensa nada y el saldo se conserva
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
  PANTALLA > Saldo: 1,00€
  PANTALLA > Cafe (12) agotado. Saldo conservado: 1,00€
  PANTALLA > Dispensado: Agua (repuesta el dia 1)
  PANTALLA > Cambio 20c: 20c

CASO 3 - CODIGO INEXISTENTE - El saldo no se pierde
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
  PANTALLA > Saldo: 1,00€
  PANTALLA > El codigo 99 no existe. Saldo conservado: 1,00€
  PANTALLA > Devueltas: 1,00€

CASO 4 - SIN MONEDAS PARA EL CAMBIO - No se vende y se devuelve lo insertado
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
2,00€:[0] | 1,00€:[0] | 50c:[0] | 20c:[0] | 10c:[0] | 5c:[0] | Cajon: 0c
  PANTALLA > Saldo: 2,00€
  PANTALLA > No hay cambio para 1,20€. Use importe exacto
  PANTALLA > Devueltas: 2,00€
2,00€:[0] | 1,00€:[0] | 50c:[0] | 20c:[0] | 10c:[0] | 5c:[0] | Cajon: 0c

2THINK - Cambio de 60c con 50c:[1] y 20c:[3]: la moneda mayor primero no llega
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
2,00€:[0] | 1,00€:[0] | 50c:[1] | 20c:[3] | 10c:[0] | 5c:[0] | Cajon: 0c
  PANTALLA > Saldo: 1,00€
  PANTALLA > No hay cambio para 60c. Use importe exacto
  PANTALLA > Devueltas: 1,00€

CASO 5 - TUBO LLENO - La moneda que sobra va al cajon y no sirve para cambio
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
2,00€:[0] | 1,00€:[0] | 50c:[1] | 20c:[0] | 10c:[0] | 5c:[0] | Cajon: 0c
  PANTALLA > Saldo: 50c
  PANTALLA > Saldo: 1,00€
  PANTALLA > Dispensado: Galletas (repuesta el dia 1)
  PANTALLA > Pago exacto: no hay cambio que devolver
  PANTALLA > Tubo de 50c lleno: la moneda va al cajon de recaudacion
  PANTALLA > Tubo de 50c lleno: la moneda va al cajon de recaudacion
2,00€:[0] | 1,00€:[0] | 50c:[1] | 20c:[0] | 10c:[0] | 5c:[0] | Cajon: 1,00€
  PANTALLA > Saldo: 1,00€
  PANTALLA > Dispensado: Caramelos (repuesta el dia 1)
  PANTALLA > Cambio 50c: 50c
2,00€:[0] | 1,00€:[1] | 50c:[0] | 20c:[0] | 10c:[0] | 5c:[0] | Cajon: 1,00€
  PANTALLA > Saldo: 1,00€
  PANTALLA > No hay cambio para 50c. Use importe exacto
  PANTALLA > Devueltas: 1,00€
2,00€:[0] | 1,00€:[1] | 50c:[0] | 20c:[0] | 10c:[0] | 5c:[0] | Cajon: 1,00€

CASO 6 - CANCELAR A MITAD - Se devuelven las mismas monedas insertadas
- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
  PANTALLA > Saldo: 20c
  PANTALLA > Saldo: 70c
  PANTALLA > Saldo: 80c
  PANTALLA > Devueltas: 10c 50c 20c
2,00€:[0] | 1,00€:[0] | 50c:[0] | 20c:[2] | 10c:[2] | 5c:[0] | Cajon: 0c
```

## Nota

**¿Qué decisión de modelado cambié al implementar?**

1. **La capacidad del tubo.** En la tabla pensé en una `Pila` "con capacidad". Al programarla vi que la capacidad no es propia de la pila, sino una regla del tubo de la máquina. La pila se quedó como la de clase y `TuboMonedas` compara su tamaño con la capacidad. Así la estructura no cambia y la regla de la realidad está en la clase del dominio.
2. **De dónde sale el cambio.** Primero programé que el cambio pudiera salir también de las monedas recién insertadas, como en una máquina real. Funcionaba, pero para contarlas había que vaciar la pila de insertadas en otra auxiliar y volver a llenarla, y era la parte más difícil de explicar. Decidí simplificarlo: el cambio se paga solo con lo que la máquina ya tenía en los tubos, y las monedas insertadas se guardan después. El enunciado no obliga a hacerlo así; es una decisión mía para que la regla se explique en una frase. Tiene un coste: algunas ventas se rechazan aunque una máquina real las haría: por ejemplo, un Cafe de 60c pagado con cuatro monedas de 20c y los tubos vacíos se rechaza, aunque bastaría con devolver una de las monedas insertadas.
3. **No reutilicé las estructuras del reto 005.** Allí la pila estaba hecha con una cola y la cola con dos pilas. Aquí necesitaba que cada estructura se comportara tal como dice la tabla, sin nada escondido debajo, y que guardara objetos (`Unidad`, `NodoArbol`), así que las escribí de nuevo, directas y genéricas.

**¿Qué decisión mantuve aunque costara?**

1. **El árbol para los canales.** Con pocos canales, una lista habría sido más corta. Lo mantuve porque buscar por código es la operación más repetida y porque el recorrido en orden da la pantalla ya ordenada. El coste fue escribir todo sin recursión: buscar e insertar con un bucle que baja por el árbol, y el recorrido en orden con una `Pila` de nodos pendientes. Al revisarlo vi además un límite: si los canales se instalan en orden de código, el árbol degenera en una lista. Lo mantuve igualmente, con la condición de instalar los canales empezando por los códigos centrales.
2. **Las monedas insertadas en una `Pila`.** Un simple número de saldo habría sido más fácil, pero no permitiría devolver las mismas monedas al cancelar. El coste es que una pila solo deja ver la cima, y por eso al cancelar las monedas salen en orden inverso al de entrada (caso 6).
3. **No vender si el cambio falla.** Dar el cambio empezando por la moneda mayor puede fallar con tubos casi vacíos: para devolver 60c con una moneda de 50 y tres de 20, coge la de 50 y ya no puede pagar los 10c que faltan, aunque tres de 20 sí servían (apartado 2THINK de la salida). Esto pasa porque las existencias de los tubos son limitadas: con monedas ilimitadas, los valores del euro hacen que empezar por la moneda mayor siempre acierte. En lugar de buscar un algoritmo mejor, mantuve el simple: la máquina simula el cambio antes de vender y, si no puede pagarlo, rechaza la venta y lo devuelve todo. Es lo que hace una máquina real con el aviso de "importe exacto".

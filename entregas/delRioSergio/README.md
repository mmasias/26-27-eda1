# Reto 006 - Máquinas expendedoras

Ejecutar: `javac *.java` y `java -ea Ejemplo`

## Fase 1 - Observación

```
reponedor --> [ canal 45:  martes martes lunes lunes ] --> bandeja
                entra por detrás           sale por delante

ranura --> monedas insertadas --(venta)--> tubo de su valor --(lleno)--> cajón
                  |                              |
              (cancelar)                     (cambio)
                  +----------> cubeta <----------+
```

- **Qué guarda.** Canales (espirales) con un solo producto cada uno, un código de dos cifras y el precio en la etiqueta. Por dentro, un tubo de cambio para cada moneda y un cajón cerrado.
- **Reposición.** Las unidades nuevas entran por detrás de la espiral. Delante quedan las de ayer, que salen antes.
- **Insertar moneda.** La pantalla suma el saldo. Acepta monedas de 5, 10, 20 y 50 céntimos, de 1 € y de 2 €.
- **Cancelar.** Caen a la cubeta las monedas que se metieron. Se deduce que esperan aparte hasta que se compra algo.
- **Sin cambio.** Pide importe exacto y no vende. Cancelando se recupera lo metido.
- **Producto agotado.** Avisa de que está agotado y el saldo sigue en pantalla para elegir otro.
- **Código inexistente.** Avisa de que la selección no vale y el saldo no se pierde.

## Fase 2 - Tabla de modelado

<div align=center>

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Unidades de un canal (`unidades`)|Por detrás, al reponer|Por delante, al vender|**Cola**: las unidades se venden en el orden en que se repusieron|Pila: la unidad repuesta hoy saldría antes que la de ayer, que se quedaría al fondo|
|Canales de la máquina (`canales`)|Al instalar la máquina, uno por código|No salen: se buscan por su código en cada selección|**Lista**: los canales no se gastan, se consultan una y otra vez por su código, y cuántos hay depende de cómo se configure la máquina|Matriz indexada por código: los códigos están dispersos (23, 33, 45) y casi todas las posiciones quedarían vacías. Árbol binario de búsqueda por código: con unas decenas de canales no compensa y, como se instalan bandeja a bandeja en orden de código, sin equilibrar degeneraría en una lista. Cola o pila: para encontrar un canal habría que sacarlos todos|
|Tubos de cambio (`tubos`)|Vienen con la máquina, uno por moneda aceptada|No salen: el cambio los recorre de 2 € a 5c|**Matriz** de 6, de mayor a menor valor: siempre son los mismos seis y se recorren siempre en el mismo orden|Lista: nunca se añade ni se quita un tubo, así que enlazarlos no aporta nada|
|Monedas de un tubo (`monedas`)|Una a una, al cerrar una venta si caben, o al cargar cambio|Una a una, al dar cambio|**Pila**: en un tubo todas las monedas valen lo mismo y entran y salen por el mismo hueco, da igual cuál salga|Cola: todas las monedas de un tubo valen lo mismo, así que el orden en que llegaron no importa; basta con la estructura que solo usa un extremo, como la boca del tubo|
|Monedas insertadas en la operación en curso (`monedasInsertadas`)|Una a una, al insertarlas|Todas juntas: a la cubeta si se cancela; si se vende, a los tubos, o al cajón si su tubo está lleno|**Pila**: al cancelar hay que devolver las mismas monedas, y el orden da igual porque caen todas a la vez|Solo el saldo (un int): las monedas irían directas a los tubos y al cancelar se devolvería el importe con lo que hubiera allí, no las mismas monedas. Cola: el orden de inserción no sirve para nada|
|Monedas que no caben en su tubo (`cajon`)|Al cerrar una venta, si el tubo de esa moneda está lleno|Nunca para dar cambio: no sale durante la simulación; en la máquina real lo vacía el reponedor|**Contador** del importe (int): de ahí no vuelve a salir ninguna moneda suelta, solo importa cuánto suma|Pila de monedas: guardaría una a una monedas que nadie va a sacar una a una|

</div>

El saldo no es una fila más: es la suma de `monedasInsertadas`.

**¿Y el árbol?** En este modelo no tiene sitio. Nada de lo que guarda la máquina es jerárquico, y lo único que se busca es un canal por su código, entre unas pocas decenas: por eso el árbol de búsqueda queda como alternativa descartada en la fila de los canales.

## Fase 3 - Núcleo

- Estructuras como las del parcial, con `<T>` para guardar en cada una lo que dice la tabla: `Nodo`, `Cola` (`Cola<Producto>`), `Pila` (`Pila<Moneda>`) y `Lista` (`Lista<Canal>`). Sin `java.util` y sin recursión.
- Dominio: `Moneda`, `Tubo`, `Producto`, `Canal` y `Maquina`. `Ejemplo` ejecuta cada caso con su propia máquina.
- Limitación asumida: `Lista` solo se recorre con `obtener(i)`, que empieza cada vez desde la cabeza. Con unas decenas de canales no se nota.
- Los mensajes del programa van sin tildes y con `EUR`. Así se ven igual compilando con `javac *.java` en cualquier sistema (Java 17 en Windows lee los fuentes en Cp1252).

## Fase 4 - Casos límite

<div align=center>

|Caso|Decisión|Por qué|
|-|-|-|
|Saldo insuficiente|Se pide más dinero: se muestra lo que falta y el saldo se conserva|Lo normal es que falte una moneda. Rechazar obligaría a empezar de cero; quien no quiera seguir, cancela|
|Canal agotado|No se vende ni se devuelve nada; se imprime "canal agotado" y el saldo queda para otro código|El dinero sigue siendo del usuario: elige otro producto o cancela|
|Código inexistente|El saldo no se pierde; se imprime "codigo inexistente"|Un error al teclear no puede costar dinero|
|Sin monedas para el cambio|No se vende. El saldo se conserva y al cancelar se devuelven las mismas monedas. Con importe exacto sí se vende|Vender sin el cambio completo es quedarse con dinero del usuario, y el cambio no puede salir de monedas que no hay|
|Tubo de monedas lleno|La moneda va al cajón, que no da cambio|El tubo tiene un tope físico, y lo del cajón no vuelve a salir durante la simulación (en la máquina real lo retira el reponedor)|
|Cancelar a mitad de operación|Se devuelven las mismas monedas que se insertaron|Esperan en `monedasInsertadas` hasta que se cierra la venta, así que cancelar no depende de los tubos|

</div>

Salida de `java -ea Ejemplo` (venta normal y los seis casos):

```
Reto 006 - Maquinas expendedoras

== Venta normal: orden de reposicion y cambio ==
(Canal 45 Agua 0,90 EUR: 2 repuestas el lunes y 2 el martes. Tubos: 10c x3)
  Inserta 1EUR -> saldo 1,00 EUR
  Pulsa 45 -> sale Agua del lunes
  Cambio de 0,10 EUR: 10c
  Inserta 50c -> saldo 0,50 EUR
  Inserta 50c -> saldo 1,00 EUR
  Pulsa 45 -> sale Agua del lunes
  Cambio de 0,10 EUR: 10c
  Inserta 2EUR -> saldo 2,00 EUR
  Pulsa 45 -> sale Agua del martes
  Cambio de 1,10 EUR: 1EUR 10c
  Tubos: 2EUR=1/5 1EUR=0/5 50c=2/5 20c=0/5 10c=0/5 5c=0/5 | Cajon: 0,00 EUR

== Caso 1 - Saldo insuficiente ==
(Canal 33 Patatas 1,20 EUR. Tubos: 20c x2, 10c x2)
  Inserta 50c -> saldo 0,50 EUR
  Pulsa 33 -> saldo insuficiente, faltan 0,70 EUR
  Inserta 1EUR -> saldo 1,50 EUR
  Pulsa 33 -> sale Patatas del lunes
  Cambio de 0,30 EUR: 20c 10c

== Caso 2 - Canal agotado ==
(Canal 23 Galletas 0,80 EUR con 1 unidad. Canal 45 Agua 0,90 EUR. Tubos: 20c x2, 10c x2)
  Inserta 1EUR -> saldo 1,00 EUR
  Pulsa 23 -> sale Galletas del lunes
  Cambio de 0,20 EUR: 20c
  Inserta 1EUR -> saldo 1,00 EUR
  Pulsa 23 -> canal agotado. Saldo conservado: 1,00 EUR
  Pulsa 45 -> sale Agua del lunes
  Cambio de 0,10 EUR: 10c

== Caso 3 - Codigo inexistente ==
(Canal 45 Agua 0,90 EUR. Tubos: 10c x2. El canal 99 no existe)
  Inserta 1EUR -> saldo 1,00 EUR
  Pulsa 99 -> codigo inexistente. Saldo conservado: 1,00 EUR
  Pulsa 45 -> sale Agua del lunes
  Cambio de 0,10 EUR: 10c

== Caso 4 - Sin monedas para el cambio ==
(Canal 33 Patatas 1,20 EUR. Tubos vacios)
  Inserta 2EUR -> saldo 2,00 EUR
  Pulsa 33 -> sin cambio para 0,80 EUR, no se vende. Saldo conservado: 2,00 EUR
  Cancela -> devuelve 2,00 EUR: 2EUR
  Inserta 1EUR -> saldo 1,00 EUR
  Inserta 20c -> saldo 1,20 EUR
  Pulsa 33 -> sale Patatas del lunes

== Caso 5 - Tubo de monedas lleno ==
(Canal 33 Patatas 1,20 EUR. Cada tubo admite 5 monedas y el de 50c ya esta lleno)
  Tubos: 2EUR=0/5 1EUR=0/5 50c=5/5 20c=0/5 10c=0/5 5c=0/5 | Cajon: 0,00 EUR
  Inserta 50c -> saldo 0,50 EUR
  Inserta 50c -> saldo 1,00 EUR
  Inserta 20c -> saldo 1,20 EUR
  Pulsa 33 -> sale Patatas del lunes
  Tubo de 50c lleno -> la moneda va al cajon
  Tubo de 50c lleno -> la moneda va al cajon
  Tubos: 2EUR=0/5 1EUR=0/5 50c=5/5 20c=1/5 10c=0/5 5c=0/5 | Cajon: 1,00 EUR

== Caso 6 - Cancelar a mitad de operacion ==
(Canal 33 Patatas 1,20 EUR. Tubos vacios)
  Inserta 50c -> saldo 0,50 EUR
  Inserta 20c -> saldo 0,70 EUR
  Pulsa 33 -> saldo insuficiente, faltan 0,50 EUR
  Cancela -> devuelve 0,70 EUR: 20c 50c
  Tubos: 2EUR=0/5 1EUR=0/5 50c=0/5 20c=0/5 10c=0/5 5c=0/5 | Cajon: 0,00 EUR
  Cancela -> nada que devolver
```

## 2Think

Sí falla cuando los tubos van escasos. Cambio de 0,60 € con un 50c, tres 20c y ninguno de 10c ni de 5c: el voraz coge el 50c, le faltan 10c y no tiene con qué. Con 20c + 20c + 20c salía. La máquina rechaza una venta que podía hacer:

```
== 2Think - Cambio voraz ==
(Canal 12 Zumo 1,40 EUR. Tubos: 50c x1, 20c x3, ninguna de 10c ni de 5c)
  Inserta 2EUR -> saldo 2,00 EUR
  Pulsa 12 -> sin cambio para 0,60 EUR, no se vende. Saldo conservado: 2,00 EUR
(El voraz coge 50c y le faltan 10c; con 20c + 20c + 20c si habia cambio)
  Cancela -> devuelve 2,00 EUR: 2EUR
```

Con monedas de sobra en todos los tubos no falla: con la serie 5c-10c-20c-50c-1 €-2 € el voraz da siempre el cambio con el mínimo de monedas.

¿Importa en esta máquina? Poco. Solo pasa cuando se vacían los tubos de monedas pequeñas, es decir, cuando la máquina ya va justa de cambio. Y nunca cuesta dinero: no se vende y el usuario recupera sus monedas al cancelar. Arreglarlo obliga a probar combinaciones (por ejemplo, repetir con una moneda menos del valor más alto), mucho código para un caso raro. Se mantiene el voraz y queda declarado.

## Nota final

**Qué cambió al implementar.** El orden dentro de la venta. La idea era guardar primero las monedas insertadas en los tubos y dar el cambio después, para que las del usuario también sirvieran de cambio. Al escribir `vender` vi que eso puede estropear el voraz: si alguien paga 1,40 € con 1 € + 50c + 50c y en los tubos solo hay tres de 20c, con sus dos 50c ya dentro el voraz coge un 50c y se atasca, y sin ellos da 20c + 20c + 20c. Ahora `seleccionar` comprueba el cambio con lo que ya estaba guardado y `vender` lo da antes de meter las monedas insertadas en su tubo o en el cajón. Así también se cumple al pie de la letra que el cambio sale de las monedas guardadas:

```
== Nota final - Primero el cambio, despues se guardan las monedas insertadas ==
(Canal 12 Zumo 1,40 EUR. Tubos: 20c x3, ninguna de 50c, 10c ni 5c)
  Inserta 1EUR -> saldo 1,00 EUR
  Inserta 50c -> saldo 1,50 EUR
  Inserta 50c -> saldo 2,00 EUR
  Pulsa 12 -> sale Zumo del lunes
  Cambio de 0,60 EUR: 20c 20c 20c
  Tubos: 2EUR=0/5 1EUR=1/5 50c=2/5 20c=0/5 10c=0/5 5c=0/5 | Cajon: 0,00 EUR
(Si los dos 50c hubieran entrado antes en su tubo, el voraz habria cogido uno y se habria atascado)
```

Al implementar también aparecieron dos contadores que no están en la tabla. `Tubo` necesita un int `cantidad` para saber si está lleno, porque la `Pila`, igual que la `Cola` del parcial, no dice cuántos elementos tiene. Y el saldo, que es la suma de `monedasInsertadas`, se lleva aparte porque sumar la pila obliga a vaciarla.

**Qué se mantuvo aunque costara.** Que las monedas insertadas esperen aparte y no sirvan de cambio en su propia venta. Cuesta ventas: si un producto vale 1,00 €, alguien mete 1 € + 20c y en los tubos no hay ni 20c ni monedas más pequeñas, la máquina dice que no tiene cambio aunque el 20c del usuario está ahí. Se mantiene porque a cambio cancelar siempre devuelve exactamente lo que se metió, sin depender de los tubos ni del cajón. Con la otra opción, cancelar devolvería el importe con lo que hubiera en los tubos, no necesariamente con las mismas monedas: quien mete cuatro de 50c podría llevarse una de 2 €.

También se mantuvo el cambio voraz, aun sabiendo que falla (ver 2Think). Y la pila en los tubos, aunque un contador sería más simple. La fila 4 de la tabla modela monedas que entran y salen una a una por la boca del tubo; con un contador, el código dejaría de hacer lo que dice esa fila, y eso es justo lo que el enunciado valora en «Coherencia»: que el código haga lo que dice la tabla. El coste asumido es más código que un simple int: `Tubo` lleva la `Pila<Moneda>` y, al lado, el int `cantidad`, que por sí solo ya bastaría para contar las monedas.

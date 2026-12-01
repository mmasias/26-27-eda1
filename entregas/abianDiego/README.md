# Reto 006: máquinas expendedoras

Todo el dinero lo he puesto en céntimos, es decir 200 son 2 € y 50 son 50 céntimos.

## Fase 1: observación

```
+------------------+----------+
| [33] [34] [35]   | pantalla |
| [43] [44] [45]   | teclado  |
|                  | monedas  |
| cajón de salida  | cancelar |
+------------------+----------+
```

La máquina tiene por dentro canales con un número cada uno y en cada canal solo hay un producto con su precio, además de las monedas que usa para dar el cambio. Cuando el reponedor la rellena mete las unidades nuevas detrás de las que ya había, por eso lo que se puso ayer sale antes que lo de hoy.

Cada vez que metes una moneda el saldo de la pantalla sube y si la moneda no vale se cae directamente a la devolución. Si le das a cancelar te devuelve las mismas monedas que has metido. Si el código no existe o el producto se ha acabado te avisa en la pantalla y el saldo se queda como estaba, y si no tiene cambio no te vende nada y te devuelve el dinero, algunas máquinas ponen "introduzca importe exacto".

Como el cambio sale en monedas concretas tiene que haber dentro un tubo para cada tipo de moneda y cuando un tubo se llena las monedas que sobran se van a otro sitio.

## Fase 2: tabla de modelado

|Qué se guarda|Entra|Sale|Estructura|Descartada|
|-|-|-|-|-|
|Unidades de un canal (`unidades`)|Por detrás, al reponer|Por delante, al vender|Cola|Pila, porque el último bocadillo que mete el reponedor sería el primero en venderse y el del fondo acabaría caducado|
|Monedas de un tubo (`monedas`)|Por la boca del tubo, hasta que se llena|Por la misma boca, al dar cambio|Pila|Cola, que también valdría porque en un tubo todas las monedas son iguales, pero me quedé con la pila porque las monedas entran y salen por el mismo sitio como en el tubo de verdad|
|Monedas del usuario (`monedasDelCliente`)|Una a una|Al cancelar vuelven al usuario y al vender pasan a los tubos|Pila|Un contador de saldo, que te dice cuánto dinero hay pero al cancelar la máquina tendría que sacar esa cantidad de los tubos y a lo mejor no tiene esas monedas|
|Canales (`canales`)|Al montar la máquina|Se busca el que tiene el código pulsado mirándolos uno a uno|Lista|Árbol de búsqueda, porque una máquina tiene pocos canales y mirarlos uno a uno no se nota además de que la lista es la mitad de código|
|Tubos de monedas (`tubosDeCambio`)|Se crean al montar la máquina, del de 2 € al de 5 céntimos|Se miran en ese orden cada vez que hay que dar cambio|Lista|Árbol, porque los seis tubos no cambian nunca y siempre se miran en el mismo orden así que no hay nada que buscar|
|Caja de sobrantes (`cajaDeSobrantes`)|Cuando una moneda llega a un tubo que ya está lleno|No sale, solo la vacía el técnico cuando abre la máquina|Ninguna, es un número que va sumando|Pila, porque esas monedas no se usan nunca para el cambio y lo único que me interesa es cuánto dinero ha caído ahí|

El árbol no lo he usado porque nada de lo que guarda la máquina tiene niveles, los canales se encuentran por su código y los tubos son siempre los mismos seis. Donde sí tendría sentido es en un menú por categorías (Bebidas y dentro Agua y Cola) pero esa extensión no la he hecho.

## Fase 4: casos límite

- Saldo insuficiente: la pantalla te dice cuánto falta y el dinero se queda dentro para que metas más monedas.
- Canal agotado: avisa de que no quedan unidades y puedes elegir otro código con el mismo saldo.
- Código inexistente: avisa y no te cobra nada, el saldo sigue igual.
- Sin monedas para el cambio: no vende y te devuelve todo lo que has metido, porque prefiero perder la venta a quedarme con dinero del usuario.
- Tubo de monedas lleno: la moneda que no cabe va a la caja de sobrantes y esa caja no se usa para dar cambio.
- Cancelar a mitad: te devuelve las monedas que has metido empezando por la última, porque salen de una pila.

Para dar el cambio solo cuento las monedas que la máquina tenía antes de la venta y las del usuario entran en los tubos cuando la venta ya está hecha, así cuando compruebo si hay cambio y cuando lo doy estoy mirando las mismas monedas.

## 2Think

Empezar siempre por la moneda más grande no siempre funciona aunque haya monedas suficientes. Por ejemplo si hay que devolver 80 y la máquina tiene una moneda de 50 y cuatro de 20, coge la de 50, luego una de 20 y se queda con 10 por devolver que no puede pagar, cuando con las cuatro de 20 lo tenía. En esta máquina sí que pasa porque los tubos se pueden quedar casi vacíos y entonces rechaza ventas que sí podría hacer, pero aun así lo he dejado así porque con las monedas del euro falla muy pocas veces y es fácil de seguir. Este caso es la última prueba del programa.

## Cómo se ejecuta

```
javac *.java
java -ea CasosLimite
```

La salida está en `SALIDA.txt`.

La nota con las decisiones que cambié y las que mantuve está en `NOTA.md`.

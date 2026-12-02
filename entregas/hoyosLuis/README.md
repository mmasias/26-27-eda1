# Reto 006 - Máquinas expendedoras

Los precios y las monedas los manejo en céntimos (200 = 2 €, 5 = 5 céntimos) para no tener problemas con decimales.

## Fase 1: lo que vi en la máquina

```
 +-----------------------+--------------+
 |  [12]   [23]   [33]   |   pantalla   |
 |  [45]   [..]   [..]   |   teclado    |
 |                       |  ranura (o)  |
 |                       |  [cancelar]  |
 |   [  cajón salida  ]  | [devolución] |
 +-----------------------+--------------+
```

- Cada espiral tiene su número y un solo producto. Cuando viene el que la rellena, pone lo nuevo detrás de lo que queda, así que lo primero que cae es lo más viejo.
- Meto una moneda y el saldo sube en la pantalla. Las de 1 y 2 céntimos no las coge, caen directo a la devolución.
- Si le doy a cancelar me salen las mismas monedas que metí, no otras. O sea que las guarda aparte hasta que compro algo.
- Si pongo un número que no existe o un producto que se acabó, sale un aviso y el saldo sigue ahí.
- Cuando no tiene cambio sale "importe exacto" y no vende.
- Lo de dentro no lo vi, pero si el cambio sale en monedas concretas tiene que haber un tubo por cada moneda, y cuando se llena las que sobran se van a una caja aparte.

```
  canal 33:  [hoy] [hoy] [ayer] -> cae

  tubo 0,20:  | 20 |  <- entran y salen por arriba
              | 20 |
              | 20 |
              +----+  (abajo está cerrado)
```

## Fase 2: tabla de modelado

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Unidades de un canal (`unidades` en `Canal`)|Por detrás, cuando se repone (guardo el día)|Por delante, en cada venta|Cola|Pila: lo que se repone hoy taparía lo de ayer y lo de ayer se quedaría al fondo hasta caducar|
|Monedas de un tubo (`monedas` en `Tubo`)|Por arriba, hasta que el tubo se llena|Por arriba, cuando hay que dar cambio|Pila (con capacidad)|Cola: como todas las monedas del tubo valen lo mismo también funcionaría, pero el tubo real tiene una sola boca y la pila se parece más. Un contador también serviría, pero no se vería que el tubo tiene tope|
|Monedas que mete el cliente (`monedasInsertadas`)|Una por una|Todas juntas: a los tubos si compra, de vuelta al cliente si cancela|Pila|Solo un `int saldo`: sabría cuánto hay pero no qué monedas, y al cancelar tendría que sacarlas de los tubos, que a lo mejor no tienen|
|Canales (`canales`)|Al montar la máquina (sin repetir código)|No salen, se recorren buscando el código|Lista|Árbol de búsqueda: son pocos canales y siempre los mismos, buscarlos uno por uno no se nota y el árbol sin recursión es mucho más código|
|Tubos (`tubos`)|Al montar la máquina, del de 2 € al de 5 céntimos|No salen, se recorren en ese orden para dar cambio|Lista|Seis variables sueltas: tendría que repetir el mismo código seis veces para dar el cambio|
|Hucha (`hucha`)|Cuando una moneda llega a un tubo lleno|Solo la vacía el técnico|Ninguna, es un `int` que va sumando|Pila: esas monedas no se vuelven a usar, solo me importa cuánto dinero hay ahí|

¿Árbol sí o no? No. Lo pensé para buscar canales por código, pero con tan pocos canales no gano nada. Donde sí lo veo es en el menú por categorías (bebidas > agua, refrescos...), pero esa extensión no la hice.

## Fase 3: código

Java normal, sin `java.util` ni recursión. Las estructuras son las de clase: `Nodo`, `Lista`, `Pila` y `Cola`. Después están `Canal`, `Tubo` y `Maquina`, y `Ejemplo` lanza todos los casos uno detrás de otro.

Antes de vender miro si puedo dar el cambio (`hayCambio`), sin tocar los tubos. Si se puede, vendo y ahí sí saco las monedas. Para el cambio solo uso lo que había en los tubos antes de la compra; las monedas del cliente entran después. Así nunca doy una moneda que no tengo.

Cómo se ejecuta:

```
javac *.java
java -ea Ejemplo
```

La salida completa está en [`SALIDA.txt`](SALIDA.txt).

## Fase 4: casos límite

|Caso|Qué decidí|
|-|-|
|Saldo insuficiente|Dice cuánto falta y se queda con el saldo para que meta más|
|Canal agotado|Avisa y el saldo se queda, así puedo elegir otro o cancelar|
|Código inexistente|No se pierde nada, el saldo sigue igual|
|Sin monedas para el cambio|No vende y devuelve todo lo que metí. Prefiero perder la venta antes que quedarme con dinero del cliente. Con el importe exacto sí vende|
|Tubo lleno|La moneda va a la hucha y ya no sirve para cambio|
|Cancelar a mitad|Devuelve las mismas monedas que metí (salen al revés porque es una pila, pero da igual)|

También puse que no se puedan meter dos canales con el mismo código y que las monedas que no acepta salgan por la bandeja.

## 2Think

Sí puede fallar. Si la máquina tiene una moneda de 50 y tres de 20 y tiene que devolver 60, coge la de 50 primero y después le faltan 10 que no tiene, entonces dice que no hay cambio. Pero con las tres de 20 sí podía. Está al final de la salida.

¿Importa? Con monedas de sobra casi nunca pasa, pero en la máquina los tubos se van vaciando, así que alguna vez va a rechazar una venta que sí podía hacer. Lo dejé así porque lo peor que pasa es que no vende; nunca da un cambio mal.

## Nota final

Está en [`NOTA.md`](NOTA.md).

Extensiones: ninguna. Preferí dejar el núcleo bien hecho y que lo pueda explicar.

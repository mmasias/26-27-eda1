# Reto 006 - Máquina expendedora

## 1. Objetivo

El objetivo de este reto es simular una máquina expendedora utilizando las estructuras de datos estudiadas en EDA1.

Antes de comenzar a programar, voy a definir cómo se almacenan los productos y las monedas, cómo entran y salen, y qué estructura resulta más adecuada para cada caso.

## 2. Observación de la máquina

La máquina tendrá varios canales identificados por códigos. Cada canal contendrá unidades de un único producto y tendrá un precio.

Los productos se repondrán por detrás y se venderán por delante, para que las unidades más antiguas salgan primero.

El usuario podrá introducir monedas, seleccionar un producto, recibir el cambio o cancelar la operación.

## 3. Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Unidades de cada canal | Al reponer productos | Al vender una unidad | Cola | Pila: saldría primero el producto más reciente |
| Canales de productos | Al configurar la máquina | Se consultan mediante su código | Lista enlazada | Pila: dificulta buscar un canal concreto |
| Monedas de la compra actual | Cuando el usuario introduce dinero | Al cancelar o confirmar la compra | Pila | Cola: no necesitamos mantener el orden original de inserción para cancelar |
| Monedas disponibles para cambio | Al cargar la máquina o confirmar una compra | Al devolver cambio | Depósitos separados por valor, con capacidad limitada | Una pila única: dificultaría seleccionar las denominaciones necesarias |

### ¿Utilizaría un árbol?

No utilizaría un árbol en esta primera versión porque la máquina tendrá pocos canales.

La lista enlazada permite buscarlos recorriendo sus códigos. Aunque un árbol de búsqueda podría resultar útil para muchos canales, aquí añadiría complejidad innecesaria.

## 4. Decisiones de funcionamiento

- Los precios y saldos se representarán en céntimos utilizando `int`.
- Se aceptarán monedas de 5, 10, 20 y 50 céntimos, y de 1 y 2 euros.
- Si falta saldo, se permitirá introducir más monedas.
- Si un canal no existe o está agotado, se informará al usuario sin perder el saldo.
- Si no existe cambio exacto disponible, se rechazará la compra y se permitirá cancelar.
- Los depósitos tendrán una capacidad máxima para cada denominación.
- Si un depósito está lleno, la moneda sobrante se guardará separadamente y no se utilizará para cambio.
- Al cancelar se devolverán las mismas monedas introducidas durante la operación.
- No se dispensará ningún producto hasta comprobar que la compra puede completarse.

## 5. Diseño inicial

La máquina utilizará una lista enlazada para los canales y una cola para almacenar las unidades de cada canal.

Las monedas introducidas durante una compra se guardarán en una pila hasta confirmar la operación o cancelarla.

Los depósitos de cambio tendrán contadores por denominación y capacidad máxima.

No se utilizarán colecciones de Java que sustituyan las estructuras de datos propias ni recursión.

## 6. Pruebas previstas

Se comprobarán los seis casos límite del enunciado:

1. Saldo insuficiente.
2. Canal agotado.
3. Código inexistente.
4. Falta de monedas para el cambio.
5. Tubo de monedas lleno.
6. Cancelación a mitad de operación.

## 7. Implementación

Una vez definido el modelo, se desarrollarán las clases Java y se comprobará que su comportamiento coincide con las decisiones tomadas en esta tabla.

### Nota final

### Desarrollo del reto

Para hacer este reto, primero he pensado qué estructuras de datos eran más adecuadas para cada parte de la máquina expendedora. Después he ido creando las clases por separado y comprobando que funcionaban.

He utilizado una cola para los productos, porque el primero que se introduce es el primero que se vende. También he usado una lista enlazada para guardar los canales y una pila para almacenar las monedas que introduce el usuario.

Para gestionar el cambio, he creado depósitos que guardan la cantidad de monedas disponibles de cada valor.

### Pruebas realizadas

He comprobado los seis casos principales: saldo insuficiente, canal agotado, código inexistente, falta de cambio, depósito lleno y cancelación de compra.

También he añadido una prueba para comprobar que la máquina puede encontrar distintas combinaciones de monedas al devolver el cambio.

### Dificultades y mejoras

Lo que más me ha costado ha sido calcular el cambio, porque no siempre sirve con elegir las monedas de mayor valor.

Como mejora, podría evitar repetir algunos datos de los productos en diferentes clases y añadir un menú para que el usuario pueda interactuar con la máquina.

### Decisiones durante la implementación

Una decisión que cambié fue guardar por separado los datos de los canales, como el nombre y el precio, porque necesitaba consultarlos antes de dispensar un producto.

Una decisión que mantuve fue utilizar una cola para los productos, ya que me parecía importante respetar el orden de reposición.

También mantuve la idea de calcular el cambio con las monedas disponibles, aunque fue una de las partes que más me costó implementar.

### Conclusión

Este reto me ha ayudado a entender mejor cómo utilizar varias estructuras de datos en un mismo programa. También he practicado cómo organizar el código en clases y comprobar que funciona mediante pruebas.
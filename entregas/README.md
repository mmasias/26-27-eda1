# Máquinas expendedoras – Modelado de estructuras

## 1. Elección de estructuras

| Elemento | Entrada de datos | Salida de datos | Estructura utilizada | Otras opciones |
|---|---|---|---|---|
| Canales | Al añadirlos a la máquina | Al consultar un código | Lista enlazada | Una cola o pila no facilitaría la búsqueda por código. |
| Productos | Al rellenar un canal | Cuando se realiza una venta | Cola | Una pila cambiaría el orden de salida de los productos. |
| Dinero del cliente | Al introducir monedas | Al comprar o recuperar el saldo | Pila | Una cola devolvería primero la moneda más antigua. |
| Reserva de monedas | Al guardar las monedas aceptadas | Al necesitar cambio | Array | Una pila obligaría a gestionar por separado cada denominación. |

## 2. Uso de árboles

No he utilizado árboles porque los canales se pueden almacenar y localizar mediante una lista enlazada.

En este ejercicio no necesito realizar búsquedas más complejas, por lo que un árbol añadiría dificultad innecesaria.

## 3. Funcionamiento del modelo

- Los canales contienen un único producto y su precio.
- Las unidades se almacenan en una cola para respetar el orden de reposición.
- Las monedas introducidas se guardan en una pila.
- La máquina controla sus monedas mediante un array con seis posiciones.
- Cada tipo de moneda tiene un límite de almacenamiento.
- Antes de completar una venta se comprueba que se puede devolver el cambio.
- Si se cancela una operación, se devuelve el dinero introducido.

## 4. Comprobación del cambio

Para calcular el cambio no basta con seleccionar siempre la moneda más grande.

Por ejemplo, para devolver 60 céntimos, si solo tenemos monedas de 50 y de 20 céntimos, utilizar la de 50 no permitiría completar la devolución.

Sin embargo, utilizando tres monedas de 20 céntimos sí conseguiríamos devolver la cantidad exacta.

Por eso he implementado `calcularCambio(int cantidad)`, que busca una combinación válida utilizando las monedas disponibles.

---

# Nota final – Desarrollo de la máquina expendedora

## 1. Cambios realizados durante la implementación

Durante el desarrollo decidí utilizar un array para controlar las monedas almacenadas en la máquina. Cada posición representa una denominación diferente y permite consultar cuántas monedas hay disponibles.

También tuve que plantear una forma de calcular el cambio que no dependiera únicamente del valor de las monedas, sino de las combinaciones que realmente se pueden formar.

## 2. Estructuras que conservé

He mantenido las estructuras principales que había elegido inicialmente:

- Lista enlazada para organizar los canales.
- Cola para controlar los productos de cada canal.
- Pila para almacenar y devolver el dinero del cliente.
- Array para controlar las reservas de monedas.

También he conservado una variable `saldo` para consultar el dinero acumulado durante una operación.

## 3. Valoración personal

Este ejercicio me ha servido para comprender mejor cómo se pueden aplicar las estructuras de datos a una situación real.

La parte más complicada ha sido conseguir que la devolución del cambio funcione correctamente, teniendo en cuenta las monedas disponibles y sus cantidades.

He aprendido que antes de programar es importante pensar cómo se van a almacenar y utilizar los datos, ya que una buena elección de estructuras facilita bastante el desarrollo.
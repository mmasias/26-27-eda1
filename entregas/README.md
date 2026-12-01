
# Máquina expendedora

## Fase 2 - Selección y modelado de estructuras de datos

### Introducción

En esta segunda fase se analiza cómo debe organizarse la
información de una máquina expendedora, teniendo en cuenta
su comportamiento en la realidad.

El objetivo es seleccionar las estructuras de datos que
mejor representen el almacenamiento de productos, la gestión
del dinero y las operaciones realizadas por el comprador.

## Tabla de modelado

| Elemento | Incorporación | Extracción o consulta | Estructura seleccionada | Justificación y alternativas |
|---|---|---|---|---|
| Existencias de un producto | Se incorporan nuevas unidades al final del canal durante la reposición. | Se entrega la unidad situada al principio del canal. | Cola | Permite respetar el orden de llegada de los productos. Una pila provocaría que los últimos productos repuestos fueran los primeros en venderse. |
| Canales de venta | Se añaden durante la configuración de la máquina. | Se localizan mediante su código identificativo. | Lista enlazada | Facilita el almacenamiento y recorrido secuencial. Un árbol añadiría complejidad innecesaria para una cantidad reducida de canales. |
| Monedas de cada denominación | Se depositan en el extremo superior del tubo si existe espacio. | Se extraen desde ese mismo extremo para devolver el cambio. | Pila limitada | Representa el funcionamiento físico del depósito y permite controlar su capacidad. Una cola no aportaría ventajas porque las monedas tienen el mismo valor. |
| Conjunto de depósitos | Se crean al configurar las denominaciones admitidas. | Se recorren desde la moneda de mayor valor hasta la de menor valor. | Lista de tubos | Mantiene los depósitos separados y ordenados. Una estructura con monedas mezcladas dificultaría la gestión del cambio. |
| Dinero de la compra actual | Se almacena cada moneda introducida por el comprador. | Se devuelve al cancelar o se distribuye entre los depósitos al finalizar la compra. | Pila | Conserva las monedas introducidas individualmente. Guardar únicamente el importe total impediría conocer las denominaciones originales. |
| Dinero sobrante | Se añade cuando el depósito correspondiente alcanza su capacidad máxima. | Se retira durante la recaudación. | Lista enlazada | Permite conservar las monedas que no pueden almacenarse en los tubos. Eliminarlas supondría una pérdida del dinero cobrado. |

## Estructuras de datos utilizadas

### Cola (FIFO)

La cola se utiliza para gestionar las unidades disponibles
en cada canal de venta.

Las primeras unidades almacenadas son las primeras que
deben entregarse al comprador.

Operaciones principales:

- Encolar una unidad durante la reposición.
- Desencolar una unidad durante la venta.
- Consultar las existencias disponibles.
- Comprobar si el canal está vacío.

### Pila (LIFO)

La pila se utiliza para representar los depósitos de monedas
y el dinero introducido durante una operación.

Las monedas se incorporan y se extraen desde el mismo
extremo de la estructura.

Operaciones principales:

- Apilar una moneda.
- Desapilar una moneda.
- Comprobar si la pila está vacía.
- Comprobar si se ha alcanzado la capacidad máxima.

### Lista enlazada

La lista permite organizar los canales, los tubos de monedas
y el dinero excedente.

Su recorrido secuencial permite localizar los elementos
necesarios sin utilizar algoritmos recursivos.

Operaciones principales:

- Incorporar elementos.
- Consultar elementos.
- Recorrer la estructura.
- Vaciar la lista durante la recaudación.

## Organización de las clases

| Clase | Responsabilidad |
|---|---|
| Nodo | Representar un elemento enlazado con el siguiente. |
| Cola | Gestionar las unidades de los productos. |
| Pila | Almacenar monedas con una capacidad determinada. |
| Lista | Organizar los elementos de la máquina. |
| Producto | Representar una unidad disponible para la venta. |
| Canal | Gestionar el código, precio y existencias de un producto. |
| Tubo | Almacenar monedas de una misma denominación. |
| MaquinaExpendedora | Coordinar las operaciones de compra y gestión del dinero. |
| Main | Permitir la interacción con el sistema mediante un menú. |

## Funcionamiento de la máquina

### Reposición de productos

Las nuevas unidades se incorporan al final de la cola
del canal correspondiente, manteniendo el orden de
almacenamiento.

### Introducción de dinero

Cada moneda válida se almacena temporalmente en una pila
y su valor se añade al saldo de la operación.

Las denominaciones admitidas son:

- 5 céntimos.
- 10 céntimos.
- 20 céntimos.
- 50 céntimos.
- 1 euro.
- 2 euros.

### Compra de un producto

1. El comprador selecciona un producto mediante su código.
2. La máquina comprueba que existen unidades disponibles.
3. Se verifica que el saldo cubre el precio.
4. Se comprueba la disponibilidad del cambio exacto.
5. Se extrae la primera unidad de la cola.
6. Se devuelve el cambio correspondiente.
7. Las monedas introducidas se distribuyen entre los tubos.
8. Se reinicia el saldo de la operación.

### Cancelación de una compra

Si el comprador cancela la operación, se extraen todas
las monedas almacenadas temporalmente y se devuelven.

El saldo vuelve a cero y las existencias permanecen
sin modificaciones.

### Gestión del excedente

Cuando un tubo alcanza su capacidad máxima, las monedas
adicionales se almacenan en una lista independiente.

Este dinero permanece guardado hasta que se realiza
la operación de recaudación.

## Restricciones de la implementación

- No se utilizan algoritmos recursivos.
- Las estructuras de datos se implementan mediante nodos.
- Se respeta el orden de entrada y salida de los productos.
- Cada tubo tiene una capacidad limitada.
- Las monedas se clasifican según su denominación.
- El dinero se representa mediante cantidades enteras
  expresadas en céntimos.
- No se entrega un producto si no se puede devolver
  el cambio exacto.

## Conclusión

La utilización de colas, pilas y listas enlazadas permite
representar el comportamiento de una máquina expendedora
de forma organizada.

Cada estructura se ha seleccionado según las necesidades
de almacenamiento, acceso y extracción de sus elementos,
manteniendo una relación directa entre el modelo de la
realidad y su implementación en Java.

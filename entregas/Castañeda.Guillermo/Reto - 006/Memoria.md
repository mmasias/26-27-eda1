# Máquinas expendedoras

## Fase 1. Observar la máquina

La máquina expendedora que he observado se encuentra en la planta -2. Tiene diferentes filas de productos, como patatas, chocolatinas, galletas y bebidas.

Cada producto está situado en un canal identificado mediante un código numérico. Cada canal contiene unidades de un mismo producto y tiene un precio.

### Observaciones

- Los productos están organizados en canales.
- Cada canal tiene un código.
- Los productos se reponen cuando se agotan.
- El usuario introduce monedas y selecciona un producto.
- Si la compra se realiza correctamente, se entrega el producto y se devuelve el cambio.
- Si se cancela, se devuelve el dinero introducido.

## Fase 2. Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales | Al configurar la máquina | Se consultan por código | Lista | Cola: no necesitamos recorrerlos por orden. |
| Productos | Al reponer el canal | Al vender | Cola | Pila: saldrían primero los últimos productos introducidos. |
| Monedas del usuario | Al introducirlas | Al cancelar | Pila | Cola: devolvería primero la moneda más antigua. |
| Monedas de la máquina | Se almacenan según su valor | Se utilizan para el cambio | Contadores independientes | Cola: interesa controlar la cantidad de cada moneda, no su orden. |
| Saldo | Al introducir monedas | Al comprar o cancelar | Variable numérica | Lista: solo necesitamos guardar una cantidad. |

### Justificación de las estructuras

- **Lista:** permite almacenar los canales y buscarlos mediante su código.
- **Cola:** almacena los productos de cada canal siguiendo FIFO, por lo que el primero en entrar es el primero en salir.
- **Pila:** almacena las monedas introducidas por el usuario siguiendo LIFO, permitiendo devolverlas en orden inverso.
- **Contadores:** permiten controlar cuántas monedas hay de cada valor y su capacidad máxima.

### ¿Utilizaría árboles?

No utilizaría árboles porque la máquina tiene pocos canales y una lista es suficiente para buscar los productos mediante su código. Un árbol añadiría complejidad innecesaria.

## Fase 3. Implementación

El programa se desarrolla en Java mediante las siguientes clases:

| Clase | Función |
|---|---|
| `Producto` | Guarda el nombre y el precio. |
| `Canal` | Representa un canal de la máquina. |
| `ListaCanales` | Almacena los canales. |
| `ColaProductos` | Almacena los productos de cada canal. |
| `PilaMonedas` | Guarda las monedas del usuario. |
| `TuboMonedas` | Controla las monedas de cada valor. |
| `Maquina` | Gestiona las compras y devoluciones. |

Las estructuras de lista, cola y pila se implementan manualmente mediante nodos, sin utilizar colecciones prediseñadas de Java.

Los precios se almacenan en céntimos para evitar errores con los decimales.

## Fase 4. Casos límite

| Caso | Resultado |
|---|---|
| Saldo insuficiente | Se solicita introducir más dinero. |
| Canal agotado | Se informa al usuario y se conserva el saldo. |
| Código inexistente | Se informa del error y se conserva el saldo. |
| Sin monedas para el cambio | Se rechaza la venta y se devuelve el dinero. |
| Tubo lleno | Se rechaza y devuelve la moneda. |
| Cancelar | Se devuelven todas las monedas mediante la pila. |

### Pregunta 2Think

El método de elegir siempre la moneda más grande puede fallar.

Por ejemplo, para devolver 60 céntimos, si tenemos una moneda de 50 céntimos y tres de 20 céntimos, elegir la de 50 nos dejaría sin poder devolver los 10 restantes.

Sin embargo, podemos devolver el cambio utilizando tres monedas de 20 céntimos.

Por eso utilizamos un algoritmo que comprueba las combinaciones posibles de monedas.

## Fase 5. Reflexión final

Durante este proyecto he aprendido que es importante elegir las estructuras de datos según el funcionamiento del problema.

La decisión más importante fue utilizar una cola para los productos, ya que permite que los primeros productos repuestos sean los primeros en venderse.

También utilicé una pila para las monedas del usuario, porque permite devolverlas en orden inverso cuando se cancela una compra.

Para las monedas de la máquina utilicé contadores independientes, ya que cada tipo tiene una capacidad limitada.

Finalmente, decidí no utilizar árboles porque una lista es suficiente para buscar los canales.

Este proyecto me ha permitido comprender mejor cómo aplicar listas, pilas y colas para representar situaciones reales mediante programación.
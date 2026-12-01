# Máquinas expendedoras

## Fase 1. Observación

La máquina expendedora tiene varios canales, cada uno con un código diferente. En cada canal se guarda un único tipo de producto, con su precio y la cantidad disponible.

El usuario puede introducir monedas de 5, 10, 20 y 50 céntimos, y de 1 y 2 euros. El dinero se va sumando hasta que el usuario compra un producto o cancela la operación.

Cuando el usuario selecciona un producto, la máquina comprueba que el código existe, que quedan productos y que tiene suficiente dinero. También comprueba que puede devolver el cambio.

Si el usuario cancela, la máquina le devuelve las monedas que había introducido. Si un compartimento de monedas está lleno, la máquina devuelve la moneda que acaba de introducir.

## Fase 2. Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Otra estructura descartada y por qué |
|---|---|---|---|---|
| Canales de la máquina | Al preparar la máquina | Al buscar un canal por su código | Lista | Árbol: no necesitamos tanta organización para buscar los canales. |
| Productos de cada canal | Al reponer por detrás | Al vender por delante | Cola | Pila: saldría primero el producto más nuevo y queremos vender primero el más antiguo. |
| Monedas de la máquina | Cuando se guardan las monedas | Cuando se devuelve el cambio | Pilas separadas por valor | Cola: no necesitamos respetar el orden en el que entraron las monedas. |
| Monedas del usuario | Cuando introduce dinero | Cuando compra o cancela | Pila | Estructura descartada: Cola, porque queremos trabajar con las monedas siguiendo el orden LIFO (última en entrar, primera en salir). |
| Saldo del usuario | Al introducir cada moneda | Al comprar o cancelar | Variable | Lista: no hace falta guardar otra lista porque ya tenemos las monedas en una cola. |

### ¿Por qué hemos elegido estas estructuras?

**Lista:**

La utilizamos para guardar los canales de la máquina. Así podemos recorrerlos y buscar el que tenga el código que ha introducido el usuario.

**Cola:**

La utilizamos para guardar los productos porque queremos que salga primero el que lleva más tiempo dentro. También la usamos para guardar las monedas del usuario y devolvérselas en el mismo orden en el que las introdujo.

**Pila:**

La utilizamos para guardar las monedas de la máquina que se utilizarán para devolver el cambio. Tendremos una pila diferente para cada tipo de moneda. También la utilizamos para guardar las monedas que introduce el usuario, de manera que la última moneda introducida será la primera en devolverse si cancela la operación

### ¿Por qué no utilizamos árboles?

Hemos decidido no utilizar árboles porque no los necesitamos para este programa. Con una lista podemos guardar todos los canales y encontrar el que buscamos recorriéndola. Utilizar un árbol haría el programa más complicado sin ser necesario.

## Decisiones sobre el funcionamiento

- Si el usuario no tiene suficiente dinero, se le pide que introduzca más.
- Si el canal está vacío, se muestra un aviso y no se pierde el dinero.
- Si el código no existe, se muestra un aviso y se mantiene el saldo.
- Si la máquina no tiene monedas suficientes para devolver el cambio, se cancela la compra y se devuelve el dinero.
- Si un compartimento de monedas está lleno, se devuelve la moneda y se avisa al usuario.
- Si el usuario pulsa cancelar, se le devuelven todas las monedas que había introducido.

El saldo se guardará en céntimos mediante una variable entera para evitar problemas con los decimales.

## Cómo se devolverá el cambio

La máquina intentará devolver primero las monedas de mayor valor y después las más pequeñas.

Sin embargo, este método no siempre encuentra la mejor combinación. Por eso, antes de completar una venta, la máquina tendrá que comprobar que puede devolver exactamente el cambio necesario.

## Conclusión

Para hacer este programa hemos elegido listas, colas y pilas porque cada una sirve para guardar una parte diferente de la máquina.

Hemos intentado utilizar las estructuras más adecuadas para cada situación y evitar complicar el programa con otras que no son necesarias.

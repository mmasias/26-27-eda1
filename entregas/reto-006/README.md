# Reto 006 - Máquinas expendedoras

## 1. Modelado

| Elemento | Qué elementos entran y salen | Estructura elegida | Por qué |
|---|---|---|---|
| Canales | Se añaden canales y se buscan por su código. | Lista | Porque necesito guardar varios canales y poder recorrerlos para encontrar uno. |
| Productos | Se añaden productos al reponer y se sacan al vender. | Cola | Porque los productos tienen que salir en el mismo orden en el que se han metido. |
| Monedas del usuario | Se guardan cuando se introducen y se recuperan al comprar o cancelar. | Pila | Porque puedo recuperar las monedas que ha introducido el usuario. |
| Monedas de la máquina | Se guardan cuando la máquina acepta monedas y se utilizan para devolver el cambio. | Pilas | Utilizo una pila para cada tipo de moneda para tenerlas separadas. |

## 2. Uso de árboles

No he utilizado árboles porque para este ejercicio no los veo necesarios. Con una lista puedo guardar los canales y buscar el que necesito recorriéndola.

## 3. Otras decisiones de diseño

- Cada canal tiene un código, un nombre, un precio y una cola de productos.
- Los productos se venden siguiendo el orden en el que se han repuesto.
- Las monedas de la máquina están separadas según su valor.
- Cada tipo de moneda tiene una capacidad máxima.
- Si un tubo está lleno, la máquina no puede guardar más monedas de ese tipo.
- El saldo se va actualizando cada vez que el usuario introduce una moneda.
- Antes de realizar una compra se comprueba que exista el canal, que tenga productos, que haya saldo suficiente y que se pueda devolver el cambio.
- Si el usuario cancela la compra, se le devuelven las monedas que había introducido.

## 4. Gestión del saldo

La máquina guarda el saldo en una variable. Cada vez que el usuario introduce una moneda válida, se suma su valor. Cuando se devuelve dinero, se resta la cantidad correspondiente.

Así no hace falta recorrer todas las monedas cada vez que quiero saber cuánto dinero lleva introducido el usuario.

## 5. Devolución del cambio (2Think)

Para devolver el cambio no siempre se puede elegir primero la moneda de mayor valor.

Por ejemplo, si hay que devolver 60 céntimos y la máquina tiene monedas de 50 y de 20 céntimos, pero no tiene monedas de 10 ni de 5, elegir primero la de 50 no serviría porque después no podría devolver los 10 céntimos restantes.

Por eso hay que comprobar si existe una combinación de monedas que permita devolver el cambio exacto. Si no se puede devolver, la máquina no debe completar la venta y tiene que devolver el dinero al usuario.
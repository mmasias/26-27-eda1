# Fase 2. Tabla de modelado – Máquinas expendedoras

## 1. Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales de la máquina | Cuando se crea o se añade un canal | Cuando el usuario introduce un código y hay que buscarlo | Lista enlazada | No utilizaría una pila porque no necesito sacar primero el último canal que he introducido. Tampoco utilizaría una cola porque no necesito seguir el orden de entrada para buscar un canal. |
| Productos de cada canal | Cuando se reponen los productos | Cuando se vende un producto | Cola | No utilizaría una pila porque saldría primero el producto que se ha repuesto más recientemente, y lo que queremos es que salga primero el más antiguo. |
| Monedas del usuario | Cuando el usuario introduce una moneda | Cuando realiza una compra o cancela y recupera su dinero | Pila | No utilizaría una cola porque quiero poder recuperar primero la última moneda que ha introducido el usuario. |
| Monedas que guarda la máquina | Cuando la máquina acepta monedas para guardarlas en su reserva | Cuando necesita devolver el cambio | Una pila para cada tipo de moneda | No utilizaría una única pila para todas las monedas porque tendría monedas de diferentes valores mezcladas. Prefiero tener una pila para los 5 céntimos, otra para los 10, otra para los 20 y así con cada tipo de moneda, tenerlo todo en una misma pila dificultaría dar el cambio al cliente. |

## 2. Decisión sobre los árboles

En este ejercicio he decidido no utilizar árboles porque no los necesito para representar los canales de la máquina.

Con una lista enlazada puedo guardar todos los canales y recorrerlos hasta encontrar el código que ha introducido el usuario.

Utilizar un árbol en este caso complicaría el diseño sin que me aporte una ventaja necesaria.

## 3. Otras decisiones del modelo

- Cada canal tendrá un código, un precio y una cola donde guardar las unidades de un único producto.
- Cada tipo de moneda tendrá su propia pila y una capacidad máxima para no almacenar más monedas de las permitidas.
- Si llega una moneda a un tipo de pila que ya está lleno, la máquina deberá rechazarla y devolvérsela al usuario.
- Cuando el usuario introduzca monedas, estas se irán guardando en una pila y se irá acumulando el saldo.
- Antes de entregar un producto, la máquina tendrá que comprobar que el código existe, que quedan unidades, que el usuario tiene dinero suficiente y que puede devolver el cambio completo.
- Si la máquina no puede formar el cambio, cancelará la compra y devolverá al usuario todo el dinero que había introducido.
- Si el usuario cancela la compra, podrá recuperar todas las monedas que había introducido mediante operaciones de desapilar().
- Los productos saldrán respetando el orden en el que fueron repuestos, de manera que los más antiguos salgan primero.

## 4. Gestión del saldo

Mi idea es tener un atributo `saldo` que vaya acumulando el dinero que introduce el usuario.

Cada vez que el usuario introduzca una moneda, actualizaré el saldo sumando su valor. Cuando se devuelva una moneda, restaré su valor.

Así no tendré que recorrer toda la pila cada vez que quiera saber cuánto dinero lleva introducido el usuario.

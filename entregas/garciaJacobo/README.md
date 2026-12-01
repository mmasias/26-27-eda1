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

## 5. Gestión del cambio (2Think)

Mi idea inicial era recorrer las pilas de monedas empezando por la moneda de mayor valor, es decir, la de 2 euros, y continuar hasta llegar a la de 5 céntimos.

Para comprobar si tengo cambio utilizaré un método llamado `tieneCambio(int cambio)`, que consultará la cantidad de monedas que tiene cada pila sin necesidad de desapilar ninguna.

Sin embargo, me he dado cuenta de que utilizar siempre la moneda de mayor valor puede dar problemas.

Por ejemplo, si tengo que devolver 60 céntimos y dispongo de:

- Una moneda de 50 céntimos.
- Tres monedas de 20 céntimos.
- Ninguna moneda de 10 ni de 5 céntimos.

Si utilizo primero la moneda de 50 céntimos, me faltarían 10 céntimos que no podría devolver.

En cambio, si utilizo las tres monedas de 20 céntimos, sí podría devolver el cambio completo.

Por lo tanto, tendré que comprobar otras combinaciones de monedas antes de decidir que la máquina no tiene cambio.

Si ninguna combinación es posible, cancelaré la compra y devolveré al cliente el dinero que había introducido, ya que no puedo dejar al cliente sin su cambio.
# Nota final – Máquinas expendedoras

## 1. Decisiones de modelado que cambié al implementar

Durante la implementación tuve que adaptar algunas decisiones iniciales para conseguir que la máquina funcionara correctamente.

Una de las principales dificultades fue la gestión del cambio. Mi primera idea era utilizar directamente las monedas de mayor valor para devolver el dinero. Sin embargo, me di cuenta de que esta solución no siempre encontraba una combinación válida, aunque la máquina tuviera monedas suficientes.

Por este motivo, cambié el planteamiento e implementé el método `tieneCambio(int cambio)`, que comprueba diferentes combinaciones de monedas hasta encontrar una que permita devolver la cantidad exacta.

También añadí varios métodos auxiliares, como `introducirMonedas()`, `extraerMonedas()` y `devolverCambio()`, para evitar repetir código y separar las responsabilidades de cada operación.

Otra adaptación fue incorporar métodos para consultar las unidades disponibles de cada canal y mostrar el estado de la máquina durante las pruebas.

Por último, quedó pendiente la gestión de las monedas que no caben en las reservas cuando se completa una compra. Aunque el método `reponerMonedas()` permite detectar cuántas monedas han sido rechazadas, no he terminado de implementar su devolución al usuario en esa situación. Por tanto, lo dejo indicado como una limitación del proyecto.

## 2. Decisiones que mantuve durante la implementación

Mantuve la utilización de una cola para almacenar los productos de cada canal, porque quería respetar el orden de reposición. De esta manera, el producto que lleva más tiempo dentro de la máquina es el primero que sale.

También mantuve una lista enlazada para almacenar los canales, ya que necesitaba poder recorrerlos y buscar un canal mediante su código.

Para las monedas mantuve una pila independiente para cada denominación, evitando mezclar monedas de diferentes valores. Además, utilicé otra pila para guardar las monedas introducidas por el usuario, lo que permite devolverlas cuando cancela una compra.

Por último, mantuve el atributo `saldo` para conocer directamente cuánto dinero ha introducido el usuario, sin tener que recorrer toda la pila cada vez que necesito consultar su importe.

## 3. Conclusión

La parte que más me costó fue implementar la comprobación del cambio, porque tuve que entender cómo probar diferentes combinaciones de monedas sin modificar las pilas de la máquina.

Con este proyecto he aprendido que elegir una estructura de datos no consiste solamente en saber utilizarla, sino en entender qué comportamiento necesito representar y justificar por qué esa estructura es la adecuada.

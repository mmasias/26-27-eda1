| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Unidades de un canal | Se reponen por detrás del canal | Sale primero la unidad más antigua | **Cola** | **Pila**, porque sacaría primero la unidad repuesta más recientemente y no respetaría el orden de reposición |
| Canales de la máquina | Se cargan/configuran en la máquina | Se busca un canal mediante su código | **Lista** | **Árbol**, porque hay pocos canales y una lista permite realizar la búsqueda de forma sencilla sin añadir complejidad innecesaria |
| Saldo de monedas insertadas | El usuario introduce monedas | Se utiliza para pagar o se devuelve al cancelar | **Pila** | **Cola**, porque no necesitamos respetar el orden de introducción de las monedas |
| Monedas para dar cambio | Se introducen en el tubo correspondiente a su valor | Se extraen cuando la máquina necesita dar cambio | **Pila** | **Cola**, porque interesa acceder a una moneda disponible del valor necesario, no respetar el orden de llegada |


**Sobre el arbol** yo justificaría no utilizarlo en el núcleo. Un árbol podría servir para buscar rápidamente un canal por código, pero para una máquina con pocos canales una lista es más sencilla y suficiente. Además, el objetivo del ejercicio es elegir la estructura por el comportamiento que necesitamos, no utilizar todas porque sí.

| Caso | Decisión del modelo | Qué ocurre |
|---|---|---|
| Saldo insuficiente | Se rechaza temporalmente la compra y se permite introducir más monedas o cancelar | La máquina no dispensa el producto hasta que el saldo sea suficiente |
| Canal agotado | Se rechaza la compra | Se informa de que el producto está agotado y se devuelve el saldo insertado |
| Código inexistente | Se rechaza la operación | Se informa de que el código no existe y el saldo no se pierde; se devuelve al usuario |
| Sin monedas para el cambio | No se realiza la venta si no se puede devolver el cambio exacto | Se informa de que no se puede realizar la operación y se devuelve el saldo |
| Tubo de monedas lleno | La moneda no se almacena en ese tubo | Se rechaza o devuelve la moneda que no puede almacenarse, manteniendo la capacidad máxima del tubo |
| Cancelar a mitad de operación | Se cancela la compra y se devuelve todo el saldo | La máquina extrae las monedas del saldo y las devuelve al usuario |
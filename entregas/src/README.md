# Nota final

## ¿Qué decisión de modelado se cambió al implementar?

En la tabla, los tubos de monedas (fila 3) eran pilas puras: solo se podía meter y sacar por arriba. Al implementar el cambio me di cuenta de que eso no bastaba. Para saber si la máquina puede dar el cambio hay que **comprobarlo antes de sacar ninguna moneda**. Si se sacan monedas sobre la marcha y a mitad de cálculo resulta que no alcanzan, el tubo queda a medias y habría que deshacer lo hecho.

Lo resolví añadiendo a la pila una consulta de cuántas monedas tiene (`tamaño()`), sin modificarla. Así el cálculo del cambio primero se hace "en seco" recorriendo la lista de tubos de mayor a menor valor, y solo si es posible se sacan las monedas de verdad. Si no es posible, se rechaza la venta y se devuelve lo insertado, como decidí en el caso límite "sin monedas para el cambio". La estructura sigue siendo una pila, pero ya no es tan "pura" como decía la tabla.

## ¿Qué decisión se mantuvo aunque costara?

Mantuve la **cola** para las unidades de cada canal (fila 1). Costó más código que una pila o que un simple contador: hay que llevar el extremo de entrada y el de salida, y cuidar el caso de la cola vacía y el de la cola de un solo elemento. Pero es la única que respeta la regla de que una unidad repuesta hoy no salga antes que una repuesta ayer, así que no tenía una alternativa honesta.

También mantuve la decisión de **no usar árbol**. Fue tentador para buscar canales por código, pero con tan pocos canales una búsqueda en lista da el mismo resultado con menos complejidad, y el ejercicio prohíbe la recursión que un árbol pediría.
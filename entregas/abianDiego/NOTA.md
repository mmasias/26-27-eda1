# Nota del reto 006

## Qué decisión cambié al implementar

La primera es que al principio iba a hacer las tres extensiones en el orden que pide el enunciado, es decir primero el pago con tarjeta, luego el historial de ventas y por último el menú por categorías con un árbol, y de hecho llegué a programarlas. Pero al ver el código entero me di cuenta de que era bastante largo y había muchas cosas que luego no iba a saber explicar bien, así que las quité y me quedé solo con el núcleo, que funciona y que puedo explicar línea por línea.

La segunda es que la pila y la cola las hice primero para que pudieran guardar cualquier tipo de dato, pero luego vi que no hacía falta porque en un canal lo único que guardo de cada unidad es el día en que se repuso y en un tubo lo único que importa de cada moneda es lo que vale, así que las dejé con números enteros como las que hacemos en clase. La lista sí la dejé para cualquier tipo porque tiene que guardar canales y tubos.

Y la tercera es que pensé en hacer un menú por consola para ir metiendo monedas y pulsando códigos a mano, pero el enunciado lo que pide es la salida de cada caso límite y con un menú cada vez que se ejecuta sale una cosa distinta, por eso al final hice un programa que va lanzando los casos uno detrás de otro y siempre imprime lo mismo.

## Qué decisión mantuve aunque costara

Usar una lista para los canales y no un árbol. Con el árbol habría usado las cuatro estructuras de la asignatura y queda más completo, pero una máquina de estas tiene pocos canales y buscarlos uno a uno no se nota nada, además de que el árbol sin recursión es bastante más código y más difícil de seguir. Me costó porque parece que se queda corto, pero prefiero poner en la tabla por qué no lo uso antes que meterlo solo por meterlo.

También mantuve los tubos de monedas dentro de una lista en vez de tener seis variables sueltas, una para cada moneda. Con las variables sueltas al principio parece más fácil, pero luego para dar el cambio tienes que escribir lo mismo seis veces, mientras que con la lista es un solo bucle que va del tubo de 2 € al de 5 céntimos. Me costó más porque tuve que hacer la clase Tubo y buscar el tubo de cada moneda recorriendo la lista, pero el código del cambio quedó mucho más corto.

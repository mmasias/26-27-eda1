# Modelado de una máquina expendedora

A lo largo de este trabajo he tenido que tomar distintas decisiones para representar el funcionamiento de una máquina expendedora utilizando estructuras de datos.

Una de las decisiones que mantuve desde el principio fue utilizar una cola para almacenar las unidades de productos de cada canal. Esto se debe a que los productos deben salir en el mismo orden en el que fueron repuestos. Aunque una pila podría haber sido más sencilla de implementar en algunos aspectos, no habría representado correctamente el funcionamiento de la máquina, ya que las últimas unidades introducidas saldrían antes que las anteriores.

También decidí utilizar listas para almacenar los canales y los tipos de moneda. En ambos casos necesito recorrer los elementos para encontrar uno concreto, ya sea mediante el código del canal o el valor de la moneda.

Otra decisión importante fue utilizar una pila para guardar temporalmente las monedas que introduce el usuario. De esta manera, cuando se cancela una operación, puedo devolverlas en orden inverso al de entrada sin tener que modificar las reservas de cambio de la máquina.

Durante la implementación también tuve que concretar algunos detalles del modelo. Por ejemplo, decidí representar el saldo mediante una variable entera que almacena céntimos, evitando así posibles problemas de precisión al trabajar con números decimales. También utilicé una clase genérica Nodo para construir mis propias estructuras enlazadas.

Una de las partes que más trabajo me dio fue la devolución del cambio. Al principio podía parecer suficiente utilizar primero las monedas de mayor valor, pero comprobé que este método no siempre encuentra una combinación válida. Por eso, implementé un algoritmo de programación dinámica que permite buscar una combinación exacta utilizando las monedas que realmente tiene disponibles la máquina.

Por último, realicé diferentes pruebas para comprobar cómo responde la máquina ante situaciones como el saldo insuficiente, los canales agotados, los códigos inexistentes, la falta de cambio, los tubos llenos y la cancelación de una operación.
# Maquina Expendedora
## Canales de productos
Una maquina expendedora cuenta con varios canales de productos donde se guardan varios productos de un mismo tipo. Estos canales tienen un numero de identificacion. Para estructurar estos canales tengo pensado que cada canal sea una pila, debido a la regla que establece que los productos tienen que salir en orden de llegada, es decir el primero en entrer es el primero en salir.

Para seleccionar un canal determinado he decidido implementar un arbol binario. En dependencia de la cantidad de canales lo divido en dos hasta llegar a cada canal individual.
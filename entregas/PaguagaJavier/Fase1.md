# Observaciones

## Estructura y Distribución Física:

Configuración de estantes: 6 filas en total con diferente capacidad de carriles por fila (los numero que son saltados esta por el ordenamiento de la maquina, por ejemplo en la primera fila no hay producto o espacio que estaria para 13, fila 1 solo tiene para 7 posiciones de productos):

Fila	Números visibles en las etiquetas

Fila 1 (superior):	11, 12, 14, 16, 18, 19, 10

Fila 2:	21, 22, 23, 24, 25, 26, 27, 28, 29, 20

Fila 3:	31, 32, 33, 34, 35, 36, 37, 38, 30

Fila 4:	41, 42, 44, 45, 47, 48, 40

Fila 5:	51, 52, 53, 54, 55, 56, 57, 58

Fila 6 (inferior):	61, 62, 63, 64, 65, 66, 67, 68, 69, 60

Mecanismo de dispensación: Cada casilla contiene una cola de productos iguales sujetos por un resorte helicoidal. Al activarse, el resorte gira para empujar y dejar caer el producto frontal.

Zona de recolección: Compartimento inferior con una puerta abatible simple (placa de empuje) para retirar el producto dispensado.

Acceso para mantenimiento: El panel frontal funciona como una puerta completa con cerradura de llave para permitir el reabastecimiento de productos y el acceso interno.

---

## Interfaz y Selección de Productos

El Panal de codigo tiene de numeros 0-9, con otros dos siendo para quitar el ultimo numero apretado y el otro para cancelar el pedido.

Código de selección: Sistema numérico de dos dígitos (XY), donde el dígito izquierdo (X) indica la fila (1-6) y el derecho (Y) indica la columna. (Nota para el modelado: en las filas de 10 columnas, la columna 10 deberá representarse con 0, ej. 20 para fila 2, columna 10).

---

## Sistema de Pagos y Gestión de Efectivo

Monedas aceptadas: 0,05 €, 0,10 €, 0,20 €, 0,50 €, 1,00 € y 2,00 €.

Almacenamiento interno: Depósito de monedas clasificado por denominación para gestionar el inventario de cambio disponible.

Lógica de cobro y cambio (Efectivo):

 * El saldo ingresado se suma y acumula antes de la selección.

 * Al devolver cambio, el algoritmo debe priorizar la entrega de monedas de mayor valor (euros completos primero) para retener la mayor cantidad posible de céntimos en la reserva.

Lógica de pago con tarjeta (Lector contactless/chip):

 * El usuario introduce primero el código del producto para que el sistema fije el importe a cobrar.

 * El usuario vuelve a introducir el mismo código de producto para confirmar la operación y procesar el cobro, si la tarjeta no tiene suficiente suedo o esta bloqueada, se le avisara por el el lector y se cancelada el pedido.

---

## En casos de errores

Si la maquina no logra dispersar el producto, sea porque esta atascado, el codigo es de un producto que no existe (como 13), la maquina no tenga el cambio necesario o ya se acabo del producto, el pedido es cancelado y se devuelve el si es efecctivo, con un aviso hacia el cliente de que se cancelo el pedido y una descripcion de porque.

Si el la causa de error es algo mas especifico el cual la maquina lo logra identificar para las descripciones de problema que tiene, la descripcion que dara sera ¨por favor probar mas tarde¨.

---

[Ver diagrama de la máquina expendedora (PDF)](./imagenes/Diagrama.pdf)

(si no funciona el enlace, la imagen se encuentra en carpeta Imagenes)


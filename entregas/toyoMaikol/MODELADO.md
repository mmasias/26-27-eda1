| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| Unidades de un canal | Por atrás, al reponer | Por delante, al dispensar | Cola (FIFO) | Pila: saldría antes la unidad más nueva y las antiguas caducarían. |
| Canales de la máquina | Al configurar la máquina (código, producto, precio) | No salen en operación normal; se buscan por código | Lista o  Arbol | Cola / Pila: obligarían a extraer canales anteriores para acceder a un código concreto. |
| Tubo de monedas de cambio  | Por la boca del tubo al confirmarse un pago | Por el mismo extremo al devolver cambio | Pila | Lista: permite insertar o retirar monedas por el medio, algo físicamente imposible en un tubo cerrado. |
| Depósito temporal de saldo  | A medida que el usuario inserta monedas | Al cancelar (devuelve lo insertado) o al confirmar (pasa a tubos o caja) | Pila (o Cola) | Lista: nunca se consulta ni extrae una moneda concreta por posición; solo se acumula y se vacía entera. |
| Caja de recaudación | Por desvío cuando un tubo alcanza su capacidad máxima | Solo cuando el técnico vacía la máquina (nunca como cambio) | Lista | Cola: el orden de llegada no importa al recaudar; solo interesa acumular y vaciar. |

Opino que el árbol tiene cabida en este modelo, más espcíficamente un arbol binario para dividir en dos los números de canales de la máquina y encontrar uno en especifico más fácilmente.
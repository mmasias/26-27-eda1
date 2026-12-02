# Fase 2: Tabla de Modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Unidades de un canal** | Por detrás, al reponer mercancía | Por delante, al vender | **Cola** | **Pila:** saldría antes la unidad repuesta hoy que la de ayer, y se venderían primero los productos más nuevos. |
| **Monedas de un tubo**  | Por arriba, siempre que quede hueco en el tubo | Por arriba, al devolver cambio | **Pila con capacidad** | **Cola:** al ser monedas idénticas no hay orden que respetar; la pila encaja mejor con la forma física del tubo y controla directo si está lleno. |
| **Los tubos** | Al configurar la máquina al inicio | Se busca el tubo que toca según el valor de la moneda | **Lista** | **Pila o Cola:** obligaría a ir sacando tubos para llegar al que buscamos. También descarté un **único tubo mezclado** porque no permitiría elegir monedas para el cambio ni limitar la capacidad por tipo. |
| **Canales**  | Al configurar la máquina al inicio | Se recorre buscando por el código que marca el cliente | **Lista** | **Árbol:** con apenas unas decenas de canales no hay nada complejo que ordenar ni una jerarquía de categorías que aprovechar. |
| **Monedas insertadas en la operación** | Cada vez que el cliente mete una moneda | Si cancela, salen todas; si compra, se reparten a sus tubos | **Lista** | **Solo un contador de saldo:** si el cliente cancela no sabríamos qué monedas exactas devolverle. **Pila:** no hace falta respetar ningún orden de salida y aquí nos interesa recorrerlas todas una a una. |
| **Hucha** (monedas que no caben en su tubo) | Cuando entra una moneda y su tubo ya está lleno | Al abrir la máquina para recaudar | **Lista** | **Pila o Cola:** en la hucha las monedas caen sin importar el orden en que entraron o saldrán; solo necesitamos ir acumulándolas. **Descartarlas:** se perdería dinero ya cobrado. |

**Sobre el uso del Árbol:** No tiene sitio en el núcleo de este modelo porque los canales son pocos y se localizan directamente por código en una lista sencilla. Solo tendría sentido añadirlo si ampliáramos la máquina con un menú por categorías.
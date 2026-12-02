# Máquinas expendedoras

## Fase 2: tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales y su producto/precio | Se carga al preparar la máquina | Se consulta por código al comprar | `Lista<Canal>` enlazada, búsqueda secuencial | Árbol: no aporta una ventaja defendible con pocos canales y códigos sin necesidad de orden; añade reglas de organización. |
| Unidades de cada canal | Se reponen por detrás | Se vende por delante | `Cola<Producto>` FIFO propia | Pila: haría salir antes la unidad repuesta más recientemente, contra la regla del enunciado. |
| Monedas del monedero, separadas por valor | Se aceptan al completar una venta | Se extraen al dar cambio | Una `Pila<Moneda>` por tubo; una `Lista<TuboMonedas>` reúne los seis valores. Cada tubo tiene capacidad | Cola: no es necesaria para el orden de uso de monedas y complicaría extraer una moneda de un valor concreto; un único montón mezclaría valores y no modelaría tubos. |
| Monedas aceptadas durante la compra | Se apilan cuando el tubo tiene hueco reservado | Se devuelven al cancelar/error o se incorporan al monedero al vender | `Pila<Moneda>` de pago pendiente | Cola: la cancelación solo necesita devolver el conjunto de monedas, no mantener su orden de inserción; una variable de saldo perdería las monedas físicas que hay que devolver. |

**Árbol:** no lo uso. Los canales se identifican con un código y una lista basta para el tamaño supuesto; no hay una operación de ordenación o navegación jerárquica que justifique un árbol.

**Regla de capacidad:** para aceptar una moneda, compruebo `monedas en el tubo + monedas pendientes de ese valor < capacidad`. Así el pago pendiente ya reserva espacio y puede incorporarse al monedero tras una venta. Si no cabe, la moneda se rechaza inmediatamente y no aumenta el saldo.

**Regla de compra:** antes de retirar una unidad, busco una combinación exacta de monedas existentes en el monedero para el cambio. Las monedas del pago pendiente no se usan para dar cambio. Si no hay combinación, rechazo la venta y devuelvo el pago.

**Precios:** se expresan en céntimos enteros y son múltiplos de cinco, el menor valor admitido por las monedas del ejercicio.

**Cambio:** no supongo que “moneda mayor primero” siempre funcione con cantidades limitadas. Por ejemplo, para devolver 60 céntimos, con una moneda de 50 y tres de 20, el método voraz toma 50 y falla; tres monedas de 20 sí forman el cambio. La selección examina las combinaciones posibles de los seis tubos, de mayor a menor, sin recursión; solo se extraen monedas después de encontrar una combinación exacta. Un vector fijo de seis enteros es espacio de trabajo para esa búsqueda, no sustituye a las estructuras que guardan los datos de la máquina.

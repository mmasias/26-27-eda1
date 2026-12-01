# Tabla de modelado: máquina expendedora

## Tabla

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|-|-|-|-|-|
| Unidades de un canal (`Canal.unidades`) | Por atrás, al reponer | Por delante, al vender | **Cola** | Pila: saldría antes la unidad repuesta hoy que la de ayer, y la regla de la realidad lo prohíbe |
| Monedas de cambio de un valor (`TuboMonedas.monedas`) | Por la cima siempre que haya hueco y no este llena | Por la cima, al dar cambio | **Pila**  | Cola: funcionaría igual, porque las monedas del mismo valor son intercambiables y el orden no importa. Se elige la pila porque el tubo tiene una sola boca |
| Canales de la máquina (`Maquina.canales`) | Al configurar la máquina | No salen; se consultan por código de los objetos deseados  | **Lista** | Árbol de búsqueda: con decenas de canales, recorrer la lista basta. El árbol añadiría equilibrado y borrado sin beneficio |
| Tubos de monedas (`Maquina.tubos`) | Al configurar, de mayor a menor valor | No salen; se recorren para calcular y sacar el cambio | **Lista** | Pila o cola: hay que recorrerlos todos en orden de valor, no solo acceder a un extremo |
| Monedas de la operación en curso (`Maquina.bandeja`) | Al insertar una moneda | Al cancelar (se devuelven las mismas) o al vender (pasan a los tubos) | **Lista** | Solo un entero con el saldo: no permitiría devolver las monedas reales al cancelar. Pila: devolvería en orden inverso, sin ventaja |
| Monedas desviadas por tubo lleno (`Maquina.recaudacion`) | Al vender, si su tubo está lleno | No salen (las retira el operador) | **Lista** | Un contador entero: bastaría para saber cuánto hay, pero se mantiene como lista para que las monedas sigan siendo objetos del modelo |

## ¿Tiene sitio el árbol?

Es complicado meter un arbol en una maquina espendedora ya que desde mi punto de vista deberiamos crear muchas raices para cada columna de objetos por ejemplo un arbol de chocoboms seria algo extraño ya que despues de comprar el choco detras pasaria otro  

## Cobertura

Hay una cola, una pila y varias listas, así que se cumple el mínimo de tres filas con al menos una de cada estructura estudiada en clase aunque he contado con el apoyo de la ia para algunas secciones del codigo

## Decisiones de modelado relacionadas

- Las monedas insertadas no van directamente a los tubos: se quedan en la `bandeja` y solo pasan a ellos cuando la venta se completa. Así, cancelar devuelve exactamente lo insertado.
- El cambio se calcula solo con los tubos tal como estaban antes de la operación.


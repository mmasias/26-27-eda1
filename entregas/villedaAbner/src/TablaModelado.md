<div align=center>

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Unidades de un canal|Por atrás, al reponer|Por delante, al vender|Cola|Pila: saldría antes la más nueva|
|Canales de la máquina|Ya se encuentran en la lista| -|Lista|Pila y Cola: nodos ya establecidos, se nescesita buscar o recorrer sin sacar elementos|
|Monedero (tipos de moneda)|Se encuentran fijas|-|Lista|Pila y Cola: nodos ya creados donde solo se nescesita buscar o recorrer|
|Tubos de monedas|Por arriba al caer|Por arriba|Pila| Cola: por el efecto "resorte" entran y salen por el mismo extremo|

</div>

## Justificación

### Canales de la máquina
- En los canales de la maquina propongo una lista ya que los canales son fijos al crearse, no estaré agregando ni quitando canales, lo que se requiere es la búsqueda o acceso a un canal concreto sin tener que sacar o destruir los nodos anteriores, algo que una pila o cola no permite hacer.

### Monedero
- Al igual que con los canales, el monedero se comporta de forma igual, la máquina tiene un límite para cada moneda, ademas de que existe un nodo fijo por cada tipo de moneda, desde la de 2 euros hasta la de 5 céntimos, estructuras fijas que no requieren pilas ni colas ordenados de mayor a menor para priorizar el cambio de monedas grandes.

### Tubos de monedas
- Las monedas cuando caen en el tubo que las guardas se irán apilando hasta llegar a su máximo, cuando se requiere dar el cambio de la moneda esta tomará la moneda del tope de la pila y dará al cambio con el efecto resorte.

### ¿Árbol?
- El árbol fue descartado ya que el enunciado pide la mayor simplicidad posible, el árbol representa sobreingeniería, y el enunciado menciona un modelo pequeño y defendible, una máquina tiene pocos canales, si tuviera miles, el arbol estaría considerado pero al ser pocos una lista cumple la misma función, una estrutura mas sencilla es la indicada para el problema.

## ¿Qué decisión de modelado se cambió al implementar?

- Eliminar las clases Moneda y Producto: Al principio la idea era modificar Pila, Cola y Nodo para guardar objetos de tipo Moneda y Producto. Al ver las estructuras base de clase (que trabajan con int), se decidió no complicarlas ni meter cosas raras: se dejaron Pila y Cola intactas usando int (céntimos para las monedas y número de lote para las unidades del canal).

- Envolver Pila y Cola en Tubo y Canal: En la tabla parecía que una Pila bastaba para un tubo, pero al programar salió un problema real: la Pila sola no sabe cuántas monedas tiene ni si llegó a su límite sin tener que desapilar todo (y eso también era necesario para puedeDarCambio()). Por eso se crearon Tubo (con contador y CAPACIDAD_MAXIMA) y Canal (con precio y numeroCanal) envolviendo a la Pila y la Cola.

## ¿Qué decisión se mantuvo aunque costara?

- Usar listas  propias (ListaCanales y ListaMonedero) con sus nodos a medida (NodoCanal y NodoTubo): Un array habría sido mucho más corto y rápido de picar, pero se mantuvo el diseño de listas dinámicas sin librerías ni genéricos, aunque costara pelearse con las referencias primero/siguiente, el orden de inserción al final para el monedero y los null al buscar.

- Mantener el comportamiento real de Pila y Cola (y sus nombres): Con Tubo teniendo un contador, habría sido fácil hacer trampa y dar cambio restando del contador sin tocar la Pila. Se mantuvo el apilar() y desapilar() reales y el encolar()/desencolar() en cada canal para que el código reflejara fielmente la tabla.
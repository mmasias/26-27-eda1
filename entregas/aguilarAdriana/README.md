# Máquinas expendedoras – Adriana Aguilar

Modelado de la máquina expendedora de la planta -2 con las estructuras de la asignatura: listas, pilas, colas y (si se justifica) árboles.

1. [Fase 1 – Observación](#fase-1--observación)
2. [Fase 2 – Tabla de modelado](#fase-2--tabla-de-modelado)
3. [Diagrama de clases](#diagrama-de-clases)
4. [Árboles de decisión](#árboles-de-decisión)
5. [Fase 3 – Implementación](#fase-3--implementación)
6. [Fase 4 – Casos límite](#fase-4--casos-límite)
7. [Cambios al implementar](#cambios-al-implementar)
8. [2Think: el cambio con la moneda mayor primero](#2think-el-cambio-con-la-moneda-mayor-primero)

---

## Fase 1 – Observación

![alt text](image.png)
![Qué se guarda y cómo se repone](img/fase1-reposicion.png)
![Insertar moneda y cancelar](img/fase1-monedas.png)
![Qué pasa cuando algo falla](img/fase1-fallos.png)

Recorrido del dinero dentro de la máquina:

```mermaid
flowchart LR
    U["Monedas del usuario"] --> R["Monedas retenidas de la compra en curso"]
    R -->|"cancelar o sin cambio"| B["Bandeja del usuario"]
    R -->|"compra"| T["Tubo de su valor"]
    T -->|"cambio"| B2["Cambio de otro usuario"]
    R -->|"compra y tubo lleno"| A["Almacén (lo vacía el técnico)"]
```

---

## Fase 2 – Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Unidades de un canal | Por atrás, al reponer | Por delante, al vender | Cola | Pila: saldría antes la más nueva |
| Monedas durante compra en curso | Por la cima, al insertarlas el usuario | Por la cima, al cancelar la operación o al pasar a su tubo cuando se efectúa la compra | Pila | Lista: no se necesitan operaciones de búsqueda ni meter o sacar monedas del medio; la pila es la estructura más restringida que cubre las operaciones a realizar |
| Monedas de un tubo (6 tubos, uno por valor, cada uno con capacidad máxima) | Por detrás (arriba del tubo), al efectuar la compra, según el valor de la moneda | Por delante (abajo del tubo), al devolver cambio | Cola | Pila: como las monedas de un tubo son iguales, daría el mismo cambio; se elige la cola porque imita el tubo real, que se llena por arriba y expulsa por abajo |
| Tubos de monedas (los 6) | Se crean al montar la máquina; son fijos | No salen; se recorren para buscar el tubo de un valor | Lista | 6 atributos sueltos (`tubo5`, `tubo10`…): repetirían el mismo código seis veces |
| Monedas del almacén | Al efectuarse una compra, si el tubo de esa moneda está lleno | No sale durante el funcionamiento; lo vacía el técnico | Contador (total en céntimos) | Pila o cola: guardarían un orden que nadie usa. Estas monedas nunca se usan para dar cambio |
| Saldo | No se guarda, se calcula | Es un dato calculado, no monedas físicas; no sale nada | Ninguna: es la suma de la pila de la compra en curso | Guardarlo aparte en un `int`: habría riesgo de romper el invariante *saldo = suma de la pila de la compra en curso* |
| Canales (código, precio y su cola de unidades) | Se crean al montar la máquina. Son un número fijo: no se añaden ni se quitan durante el uso | No sale ninguno. Se recorre para buscar un canal por su código al seleccionar, y para mostrar cuáles tienen unidades | Lista | Árbol binario de búsqueda: con pocos canales y fijos, la búsqueda lineal basta; además, insertados en orden quedaría sesgado y sería otra lista. Cola o pila: para buscar un canal habría que sacar los que van delante |
| Intentos fallidos de código | +1 cada vez que se selecciona un código inexistente | Vuelve a 0 al acertar un código, al cancelar o al devolver el dinero tras 3 fallos | Contador (`int`), con límite de 3 | Cola: guardaría qué códigos se fallaron y en qué orden, y eso no se usa. No contarlos: el saldo quedaría atrapado si el usuario no conoce los códigos |

**¿Tiene sitio el árbol?** No. Los canales son pocos y fijos, así que una lista basta (ver fila "Canales").

**Invariantes**

- Saldo = suma de las monedas de la pila de la compra en curso.
- En cada tubo, `cantidad` = número de monedas de su cola, y `cantidad ≤ capacidad`.
- Un canal está disponible si su cola de unidades no está vacía (la disponibilidad no se guarda aparte).

**Decisiones de modelado**

- El cambio se calcula con "la moneda mayor que quepa primero".
- Se comprueba si hay cambio **antes** de pasar las monedas de la compra a los tubos.
- Si no hay cambio, se rechaza la venta y se devuelven las monedas insertadas.
- Tras 3 códigos inválidos seguidos, se devuelve el dinero.
- Canal agotado: se devuelve el dinero.
- Saldo insuficiente: se avisa de cuánto falta y se espera a que el usuario meta más monedas; si no quiere, cancela.
- Moneda no aceptada (por ejemplo, 1 céntimo): se avisa con un mensaje y se devuelve; no entra en la pila.
- Cancelar sin saldo: la pila está vacía, así que no se imprime ni se devuelve nada.

---

## Diagrama de clases

```mermaid
classDiagram
    class MaquinaExpendedora {
        -Lista canales
        -Lista tubos
        -GestorMonedaCompraEnCurso compraEnCurso
        -int almacen
        -int intentosFallidos
        +instalarCanal(int codigo, int precio) void
        +reponerCanal(int codigo, int unidades) void
        +cargarTubo(int valor, int monedas) void
        +insertarMoneda(int valor) void
        +seleccionar(int codigo) void
        +cancelarCompra() void
        +saldo() int
        -buscarCanal(int codigo) Canal
        -buscarTubo(int valor) TuboMonedas
        -hayCambio(int importe) boolean
        -pagarCambio(int importe) void
        -guardarMonedasCompra() void
        -devolverDineroUsuario() void
    }
    class Canal {
        -int codigo
        -int precio
        -Cola unidades
        +estaDisponible() boolean
        +vender() int
        +reponer() void
    }
    class TuboMonedas {
        -int valor
        -int capacidad
        -int cantidad
        -Cola monedas
        +estaLleno() boolean
        +estaVacio() boolean
        +meter() void
        +sacar() int
    }
    class GestorMonedaCompraEnCurso {
        -Pila monedasCompraEnCurso
        +insertar(int valor) void
        +sacarMoneda() int
        +calcularSaldo() int
        +estaVacia() boolean
    }
    MaquinaExpendedora "1" *-- "1..*" Canal
    MaquinaExpendedora "1" *-- "6" TuboMonedas
    MaquinaExpendedora "1" *-- "1" GestorMonedaCompraEnCurso
```

---

## Árboles de decisión

### seleccionar(codigo)

```mermaid
flowchart TD
    S["seleccionar(codigo)"] --> E{"¿Existe el canal?<br/>buscar en Lista canales"}
    E -->|No| F["intentosFallidos + 1"]
    F --> F3{"¿intentosFallidos == 3?"}
    F3 -->|Sí| DEV3["Devolver monedas: desapilar Pila al usuario<br/>intentosFallidos = 0"]
    F3 -->|No| INV["Código inexistente: el saldo se conserva"]
    E -->|Sí| R0["intentosFallidos = 0"]
    R0 --> D{"¿Canal disponible?<br/>¿Cola unidades vacía?"}
    D -->|No| AG["Canal agotado: devolver monedas<br/>desapilar Pila al usuario"]
    D -->|Sí| SA{"¿Saldo ≥ precio?<br/>saldo = suma de la Pila"}
    SA -->|No| INS["Saldo insuficiente: avisar de lo que falta<br/>el saldo se conserva; el usuario mete más o cancela"]
    SA -->|Sí| C{"¿Hay cambio para saldo − precio?<br/>mirar los 6 tubos"}
    C -->|No| SC["Sin cambio: devolver monedas<br/>desapilar Pila al usuario"]
    C -->|Sí| V["canal.vender(): desencolar unidad"]
    V --> P["pagarCambio(): sacar de los tubos<br/>(con los mismos tubos que miró hayCambio)"]
    P --> M["Por cada moneda de la Pila: desapilar"]
    M --> LL{"¿Su tubo está lleno?"}
    LL -->|Sí| AL["almacen += valor"]
    LL -->|No| TU["tubo.meter() en su Cola"]
```

> Al implementar se cambió el orden: el cambio se paga **antes** de pasar las monedas de la compra a los tubos. Ver [Cambios al implementar](#cambios-al-implementar).

### insertarMoneda(valor)

```mermaid
flowchart TD
    I["insertarMoneda(valor)"] --> A{"¿Es una moneda aceptada?<br/>¿hay un tubo de ese valor en la Lista tubos?"}
    A -->|No| DV["Avisar: moneda no aceptada<br/>se devuelve; no entra en la Pila"]
    A -->|Sí| AP["Apilar en monedasCompraEnCurso"]
    AP --> PS["Mostrar saldo = suma de la Pila"]
```

### cancelarCompra()

```mermaid
flowchart TD
    K["cancelarCompra()"] --> R["intentosFallidos = 0"]
    R --> V{"¿Pila vacía?"}
    V -->|Sí| N["No hay saldo: no se imprime ni se devuelve nada"]
    V -->|No| D["Desapilar todas las monedas al usuario<br/>(las mismas que metió)"]
```

---

## Fase 3 – Implementación

Código en esta carpeta (`package entregas.aguilarAdriana;`). Cada estructura de la tabla aparece con el mismo nombre:

| Archivo | Qué contiene |
|---|---|
| `Nodo.java`, `Pila.java`, `Cola.java`, `Lista.java` | Estructuras propias con nodos, sin colecciones de Java ni recursión |
| `Canal.java` | `Cola unidades` |
| `TuboMonedas.java` | `Cola monedas`, `capacidad`, `cantidad` |
| `GestorMonedaCompraEnCurso.java` | `Pila monedasCompraEnCurso`; `calcularSaldo()` suma la pila |
| `MaquinaExpendedora.java` | `Lista canales`, `Lista tubos`, `almacen`, `intentosFallidos` |
| `Demo.java` | Datos de la demo y una sesión normal |
| `PruebasMaquina.java` | Un método por caso límite, con `assert` |

Se compila y ejecuta desde la carpeta que contiene `entregas`:

```bash
javac entregas/aguilarAdriana/*.java
java -ea entregas.aguilarAdriana.PruebasMaquina
java -ea entregas.aguilarAdriana.Demo
```

**Datos de la demo:** tubos con capacidad para 10 monedas; canal 1 a 100 c con 2 unidades, canal 2 a 150 c con 1 unidad y canal 3 a 120 c agotado; en los tubos, 3 monedas de 5, 10, 20 y 50 c y ninguna de 100 ni de 200 c.

---

## Fase 4 – Casos límite

| Caso | Decisión | Estructuras que toca | Qué se imprime |
|---|---|---|---|
| Saldo insuficiente | Se avisa de cuánto falta y se espera a más monedas; el usuario puede cancelar | Pila (solo se suma, no cambia) | "Saldo insuficiente: faltan X c. Inserte más monedas o cancele" |
| Canal agotado | Se devuelve el dinero | Cola `unidades` (se consulta); Pila → usuario | "Canal N agotado: se devuelve el dinero" |
| Código inexistente | El saldo se conserva; al 3.er fallo seguido se devuelve el dinero | Contador `intentosFallidos`; Pila → usuario | "Código inexistente (N de 3)" / "3 códigos inexistentes seguidos: se devuelve el dinero" |
| Sin monedas para el cambio | Se rechaza la venta y se devuelven las monedas insertadas | Lista `tubos` (se consulta); Pila → usuario | "Sin cambio para X c: se devuelve el dinero" |
| Tubo de monedas lleno | La moneda va al almacén y no se usa para cambio | Pila → contador `almacen` | Nada para el usuario (la compra sale normal) |
| Cancelar a mitad de operación | Se devuelven las mismas monedas que metió el usuario | Pila → usuario | "Compra cancelada" y cada moneda devuelta |
| Cancelar sin saldo | No se hace nada | Pila (vacía) | Nada |
| Moneda no aceptada | Se avisa y se devuelve; no entra en la pila | Lista `tubos` (se consulta) | "Moneda de X c no aceptada: se devuelve" |

### Salida de `PruebasMaquina`

```text
== Compra con cambio: 200 c para el canal 1 (100 c)
  Moneda de 200 c. Saldo: 200 c
  Sale la unidad nº 1 del canal 1
  Cambio: 50 c
  Cambio: 50 c

== Saldo insuficiente: se espera a más monedas
  Moneda de 50 c. Saldo: 50 c
  Saldo insuficiente: faltan 50 c. Inserte más monedas o cancele
  Moneda de 50 c. Saldo: 100 c
  Sale la unidad nº 1 del canal 1

== Canal agotado: se devuelve el dinero
  Moneda de 100 c. Saldo: 100 c
  Moneda de 20 c. Saldo: 120 c
  Canal 3 agotado: se devuelve el dinero
  Devuelve: 20 c
  Devuelve: 100 c

== Código inexistente: el saldo se conserva y acertar reinicia los intentos
  Moneda de 100 c. Saldo: 100 c
  Código inexistente (1 de 3). Saldo: 100 c
  Código inexistente (2 de 3). Saldo: 100 c
  Sale la unidad nº 1 del canal 1

== Código inexistente 3 veces seguidas: se devuelve el dinero
  Moneda de 50 c. Saldo: 50 c
  Moneda de 20 c. Saldo: 70 c
  Código inexistente (1 de 3). Saldo: 70 c
  Código inexistente (2 de 3). Saldo: 70 c
  3 códigos inexistentes seguidos: se devuelve el dinero
  Devuelve: 20 c
  Devuelve: 50 c

== Sin monedas para el cambio: se rechaza la venta
  Moneda de 200 c. Saldo: 200 c
  Sin cambio para 100 c: se devuelve el dinero
  Devuelve: 200 c

== Tubo de monedas lleno: la moneda va al almacén
  Moneda de 50 c. Saldo: 50 c
  Moneda de 50 c. Saldo: 100 c
  Sale la unidad nº 1 del canal 1
  Tubo de 50 c: 10 monedas. Almacén: 100 c

== Cancelar a mitad de operación: se devuelven las mismas monedas
  Moneda de 20 c. Saldo: 20 c
  Moneda de 50 c. Saldo: 70 c
  Moneda de 10 c. Saldo: 80 c
  Código inexistente (1 de 3). Saldo: 80 c
  Compra cancelada
  Devuelve: 10 c
  Devuelve: 50 c
  Devuelve: 20 c

== Cancelar sin saldo: no se imprime ni se devuelve nada
  (la máquina no imprime nada)

== Moneda no aceptada: se avisa y se devuelve
  Moneda de 1 c no aceptada: se devuelve
  Moneda de 50 c. Saldo: 50 c
  Moneda de 2 c no aceptada: se devuelve

== Unidades FIFO: sale antes la que se repuso antes
  Moneda de 100 c. Saldo: 100 c
  Sale la unidad nº 1 del canal 1
  Moneda de 100 c. Saldo: 100 c
  Sale la unidad nº 2 del canal 1

== Cambio de 60 c con tres de 20 c y pagando con dos de 50 c
  Moneda de 50 c. Saldo: 50 c
  Moneda de 50 c. Saldo: 100 c
  Sale la unidad nº 1 del canal 1
  Cambio: 20 c
  Cambio: 20 c
  Cambio: 20 c

Todas las pruebas han pasado.
```

---

## Cambios al implementar

1. **Orden entre pagar el cambio y guardar las monedas.** En el árbol de `seleccionar` las monedas de la compra pasaban a los tubos y *después* se pagaba el cambio. Al implementarlo apareció un fallo: `hayCambio` mira los tubos *sin* las monedas de la compra, pero si se pagan después, el voraz puede escoger una moneda recién guardada y quedarse sin cambio cuando ya ha salido el producto. Ejemplo (prueba `cambioQueFallariaTrasGuardarLasMonedas`): precio 40 c, el usuario paga con dos de 50 c y hay tres de 20 c; el cambio es 60 c. Con el orden antiguo, el voraz coge una de 50 c y luego no encuentra 10 c. **Se cambió el orden:** vender, pagar el cambio y guardar las monedas, en ese orden. Se mantiene la decisión de comprobar el cambio *antes* de tocar los tubos.
2. **`Canal.vender()` devuelve `int`** (el número de la unidad que sale) en vez de `void`, para poder comprobar en las pruebas que las unidades salen en orden FIFO.
3. **Métodos de montaje y consulta** que no estaban en el diagrama: `instalarCanal`, `reponerCanal`, `cargarTubo`, `saldo` y algunos de consulta para las pruebas. No cambian ninguna estructura.

---

## 2Think: el cambio con la moneda mayor primero

**¿Puede fallar teniendo monedas suficientes?** Sí. Hay que devolver **60 céntimos** y en los tubos hay una moneda de 50, tres de 20 y ninguna de 10. El método coge la de 50 y luego necesita 10, que no hay, así que responde "no hay cambio". Sin embargo, 20 + 20 + 20 sí daba el cambio.

**¿Por qué?** El métod elige la moneda mayor en cada paso sin probar otras combinaciones. Con monedas ilimitadas de cada valor del euro siempre acierta; falla porque los tubos se vacían.

**¿Importa en esta máquina?** Poco. Con este modelo, la consecuencia es que se rechaza la venta y se devuelve el dinero: nadie pierde dinero, solo se pierde una venta de vez en cuando. Probar todas las combinaciones sería más complejo y no compensa.
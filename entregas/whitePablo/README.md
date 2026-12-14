# Modelar el Grado en Ingeniería Informática

Modelo del [Grado en Ingeniería Informática de UNEATLÁNTICO](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-en-ingenieria-informatica) hecho con las estructuras de EDA1 (lista, pila, cola, árbol y grafo) y con lo básico de PRG1 y PRG2 (matrices, clases y objetos, vista pública y vista privada).

Se sigue el método del [Reto 006](https://github.com/mmasias/26-27-eda1/blob/main/evaluaciones/retos/reto006.md): primero se observa, después se rellena la tabla de modelado y solo al final se programa. Cada estructura se justifica con la alternativa que se descartó.

## Fase 1 · Observar

Lo que se ve desde fuera del grado, sacado del plan publicado:

- **240 ECTS** en 4 cursos de 2 semestres. Cada semestre suma **30 ECTS**.
- Casi todos los semestres tienen 5 asignaturas de 6 ECTS. El 2º semestre de 4º tiene 4, porque el TFG vale 12.
- Hay **4 huecos de optativa**, uno por semestre en 3º y 4º, y cada uno se llena con una de 5 opciones. En total hay 35 obligatorias, 20 optativas y 55 asignaturas.
- Hay asignaturas que **se apoyan en otras**. Se ve en los propios repos: [PRG2](https://github.com/mmasias/prg2) empieza con un repaso de PRG1, y [EDA1](https://github.com/mmasias/eda1/blob/main/temario/001-intro/README.md) con un repaso de PRG1 y PRG2.
- El alumno se **matricula** cada curso y lo que **supera** pasa a su **expediente**.
- Si una optativa tiene **plazas limitadas** y no queda sitio, el alumno **espera**.

## Fase 2 · La tabla de modelado

<div align=center>

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Plan: asignaturas de cada curso y semestre|Una sola vez, al cargar el plan|Se consulta por `[curso][semestre]` y se recorre|**Matriz** `Semestre[4][2]` y en cada celda una **Lista**|Un *árbol n-ario* grado → curso → semestre tiene siempre la misma forma (4×2), así que la matriz lo resuelve con acceso directo. Una *matriz `[4][2][5]` de asignaturas* no sirve: 4º S2 tiene 4 y un hueco de optativa tiene 5 opciones. Por eso cada celda guarda una lista|
|Catálogo de asignaturas|Al cargar el plan, ya ordenado por código|`buscar(codigo)`, en cada matrícula y en cada dependencia|**Árbol binario de búsqueda** por código, cargado por medianas|Una *lista* busca en O(n): hasta 55 comparaciones frente a 6. Un *ABB cargado en orden* degenera en lista y llega a altura 55|
|Dependencias entre asignaturas|Al definir el plan: previa → posterior|¿Qué me falta? (hacia atrás). ¿Qué bloqueo si suspendo? (hacia delante). ¿En qué orden se puede cursar?|**Grafo dirigido**. Las aristas viven en cada `Asignatura`, en dos listas: `requisitos` y `habilita`|No es un *árbol*, porque hay asignaturas con dos "padres": IA necesita Matemática Discreta y EDA II, Sistemas Distribuidos necesita Redes y SO, y el TFG necesita Proyectos e IS II. Una *matriz de adyacencia* tendría 55×55 = 3025 celdas para 27 aristas (0,9 % ocupado)|
|Expediente del alumno|Al superar una asignatura, por el final y en orden cronológico|No sale nada. Se recorre entero para contar créditos, calcular la media y saber si algo está superado|**Lista**|*Pila* o *cola*: aquí no sale nada, así que el orden de salida no aporta nada. Un *ABB* aceleraría "¿está superada?", pero el expediente tiene como mucho 55 elementos y para la media hay que recorrerlo entero igualmente|
|Matrícula del curso|El alumno añade asignaturas|Se recorre para sumar créditos y se puede anular cualquiera|**Lista**|Una *pila* solo dejaría deshacer la última, y en la automatrícula se puede quitar cualquiera|
|Admitidos en una optativa con cupo|Al matricularse habiendo plaza|Al anular, en cualquier orden|**Lista**|Con una *cola*, el primero en salir sería el primero que entró, y quien anula puede ser cualquiera|
|Lista de espera de una optativa|Al pedir plaza sin haberla, por detrás|Por delante, cuando se libera una plaza|**Cola**|Con una *pila* entraría antes el último en pedir. Una *lista ordenada por nota* aplica otra política, la de prioridad, y el supuesto es orden de llegada|
|Asignaturas pendientes de explorar (DFS)|Al descubrirse|Sale la última descubierta|**Pila**|Una *cola* (BFS) daría el mismo conjunto. Se usa pila por coherencia con el DFS de la asignatura ([Visitas](https://github.com/mmasias/eda1/blob/main/temario/004-grafos/🚶.md), [el metro](https://github.com/mmasias/eda1/blob/main/temario/004-grafos/metro.md))|
|Asignaturas sin requisitos pendientes (orden de cursado)|Cuando sale su última previa|Sale la primera que quedó libre|**Cola** (algoritmo de Kahn)|Una *pila* también daría un orden válido, pero mezclaría oleadas. Con la cola salen por oleadas y la oleada de cada asignatura es la de su última previa más 1|

</div>

**¿Tiene sitio el árbol?** Sí, en el catálogo, porque el código es una clave que se busca muchas veces. No, en las dependencias, porque hay asignaturas con dos previas y la estructura deja de ser un árbol para ser un grafo. En términos de la [jerarquía de estructuras](https://github.com/mmasias/eda1/blob/main/modelosUML/jerarquiaEstructuras.puml): el grafo del plan no cumple la restricción que lo convertiría en árbol.

### Supuestos

Esto no sale del plan publicado. Es una decisión del modelo:

- **Códigos CSPO**: se inventan. Indican curso, semestre, posición y opción. Por ejemplo, `2140` es 2º curso, semestre 1, 4ª asignatura (EDA I). Las optativas usan la última cifra: `3151`…`3155` son las cinco opciones de la Optativa I. Con este esquema, el recorrido inorden del catálogo devuelve el plan en orden.
- **Dependencias**: solo la cadena PRG I → PRG II → EDA I se apoya en algo observado (los repos). El resto se deduce del contenido (I → II, Matemáticas, Sistemas…) y está en [`DatosUneatlantico.java`](src/DatosUneatlantico.java). El modelo las trata como **requisitos**: no te matriculas sin haber superado la previa. Si en la realidad son recomendaciones, la regla pasa de rechazar a avisar, y eso se cambia en un solo método (`motivoDeRechazo`).
- **Máximo de 60 ECTS por matrícula**.
- **25 plazas por optativa**. El Laboratorio de Nuevas Tendencias I tiene 2, para que la cola se vea en la simulación.
- **La lista de espera va por orden de llegada.** Quien renuncia no puede volver a ella ese curso (ver casos límite).
- **No se modela**: convocatorias, permanencia, suspensos en el expediente, horarios, grupos ni profesorado.

## Fase 3 · El núcleo

Restricciones que se respetan, igual que en el Reto 006 y en el parcial:

- Sin recursión. El DFS, el inorden y la altura del árbol son iterativos, con `Pila` o `Cola`.
- Sin colecciones de Java. Se usan `Lista`, `Pila`, `Cola` y `Catalogo` propias. Los arrays solo se usan con un tamaño fijo y conocido de antemano: la matriz del plan, el índice de asignaturas y los `visitada[]` y contadores de los recorridos del grafo.
- Las precondiciones se expresan con `assert`, no con `if` ni con `throw`.
- Cada estructura de la tabla aparece en el código con el mismo nombre.

<div align=center>

|Clase|Qué es|Estructura|
|-|-|-|
|[`Grado`](src/Grado.java)|Reúne el plan, el catálogo, el grafo y las reglas de matrícula|Matriz `Semestre[4][2]`|
|[`Semestre`](src/Semestre.java)|Una celda del plan|`Lista<Asignatura>`|
|[`Catalogo`](src/Catalogo.java) / [`NodoArbol`](src/NodoArbol.java)|Catálogo por código|ABB|
|[`Asignatura`](src/Asignatura.java)|Elemento del catálogo y, a la vez, nodo del grafo|`requisitos` y `habilita`: `Lista<Asignatura>`|
|[`Cupo`](src/Cupo.java)|Plazas de una optativa|`admitidos`: `Lista`. `espera`: `Cola`. `renuncias`: `Lista`|
|[`Alumno`](src/Alumno.java) / [`Calificacion`](src/Calificacion.java)|Expediente y matrícula|`Lista<Calificacion>` y `Lista<Asignatura>`|
|[`Lista`](src/Lista.java), [`Pila`](src/Pila.java), [`Cola`](src/Cola.java), [`Nodo`](src/Nodo.java), [`Recorrido`](src/Recorrido.java)|Estructuras propias, genéricas|`eliminar` usa nodo dummy. `Recorrido` es el puntero auxiliar|
|[`DatosUneatlantico`](src/DatosUneatlantico.java)|El plan real y las dependencias supuestas|Array ordenado por código|
|[`Simulacion`](src/Simulacion.java)|Lanza los casos límite|-|

</div>

Lo que se usa de PRG1 y PRG2:

- La **matriz** de PRG1, para lo que tiene tamaño fijo (4 cursos × 2 semestres).
- La **vista privada** de PRG2: todos los atributos son `private`, y `Nodo` y `NodoArbol` no son públicos.
- La **vista pública** de PRG2: `Asignatura` no entrega sus listas, sino un `Recorrido`. Así nadie puede añadir una arista sin pasar por `Grado.agregarDependencia`.
- La **colaboración entre objetos**: `Grado` pregunta a `Alumno` y `Alumno` recorre su `Lista`.

```mermaid
classDiagram
    direction LR
    class Grado {
        -plan : Semestre[4][2]
        -catalogo : Catalogo
        -porIndice : Asignatura[]
        +buscar(int codigo) Asignatura
        +alcanzables(Asignatura origen, boolean haciaDelante) Lista~Asignatura~
        +planSinCiclos() boolean
        +matricular(Alumno alumno, int codigo) String
        +anularMatricula(Alumno alumno, int codigo) String
        +renunciarAEspera(Alumno alumno, int codigo) String
    }
    class Semestre {
        -asignaturas : Lista~Asignatura~
        +creditos() int
    }
    class Catalogo {
        -raiz : NodoArbol
        +insertarEquilibrado(Asignatura[] ordenadas)
        +buscar(int codigo) Asignatura
        +altura() int
        +enOrden() Lista~Asignatura~
    }
    class Asignatura {
        -codigo : int
        -creditos : int
        -requisitos : Lista~Asignatura~
        -habilita : Lista~Asignatura~
        -cupo : Cupo
        +recorrerRequisitos() Recorrido~Asignatura~
        +recorrerHabilita() Recorrido~Asignatura~
    }
    class Cupo {
        -plazas : int
        -admitidos : Lista~Alumno~
        -espera : Cola~Alumno~
        -renuncias : Lista~Alumno~
    }
    class Alumno {
        -expediente : Lista~Calificacion~
        -matricula : Lista~Asignatura~
        -esperas : Lista~Asignatura~
        +haSuperado(Asignatura a) boolean
        +notaMedia() double
    }
    Grado *-- Semestre : 4x2
    Grado *-- Catalogo
    Catalogo *-- NodoArbol : raiz
    NodoArbol --> NodoArbol : 0..2 hijos
    NodoArbol --> Asignatura
    Semestre o-- Asignatura
    Asignatura --> Asignatura : requisitos / habilita
    Asignatura *-- Cupo : 0..1
    Cupo o-- Alumno : admitidos / espera
    Alumno *-- Calificacion : expediente
    Calificacion --> Asignatura
    Alumno o-- Asignatura : matrícula
```

Las fuentes en PlantUML, para [PlantText](https://www.planttext.com/), están en [`modelosUML/`](modelosUML/): [clases](modelosUML/clases.puml), [estructuras](modelosUML/estructuras.puml) y [dependencias](modelosUML/dependencias.puml).

### El grafo de dependencias

<div align=center>

![](images/dependencias.svg)

*En rojo, las cadenas sin holgura (ver más abajo). Solo aparecen las 34 asignaturas que tienen alguna dependencia; las otras 21 son nodos aislados.*

</div>

### Cómo se ejecuta

```bash
javac -encoding UTF-8 -d bin src/*.java
java -ea -cp bin Simulacion
```

`-ea` activa los `assert`. Si las tildes salen mal en la terminal, añade `-Dstdout.encoding=UTF-8`. La salida completa está en [`salida.txt`](salida.txt).

## Fase 4 · Casos límite

<div align=center>

|Caso|Pregunta que obliga a decidir|Decisión|
|-|-|-|
|Código inexistente|¿Error o se ignora?|Se rechaza y la matrícula no cambia|
|Asignatura ya superada o ya matriculada|¿Se acepta sin más?|Se rechaza y se dice por qué|
|Requisito matriculado pero no superado (Ana pide EDA II con EDA I en curso)|¿Basta con cursarlas a la vez?|No: hay que haber superado la previa (supuesto)|
|Requisito de un requisito (Luis pide EDA I sin PRG I ni PRG II)|¿Se informa de toda la cadena o solo de lo inmediato?|Solo de lo inmediato (PRG II). La cadena entera la da `alcanzables(…, false)`|
|Pasar del máximo de créditos|¿Se acepta parcialmente?|Se rechaza la asignatura que hace pasar del máximo|
|Dos optativas del mismo bloque|¿Valen las dos?|No: un bloque es un solo hueco de 6 ECTS|
|Grupo lleno|¿Se rechaza o se espera?|Se pone en la cola y se le dice en qué puesto está|
|Pedir plaza estando ya en la cola|¿Se encola dos veces?|No: se rechaza|
|Salir de la cola por el medio|Una cola no deja sacar del medio|Se anota la renuncia y la entrada se descarta cuando le toca salir, igual que las copias sobrantes de la pila en el DFS de *Visitas*|
|Volver a la cola tras renunciar|La entrada vieja le colaría por delante de los demás|No puede volver ese curso|
|Quien espera ya no cumple las reglas (Fran coge otra optativa del bloque mientras espera)|¿Se le admite porque le tocaba?|Se vuelve a validar al salir de la cola. Si no cumple, se descarta y se pasa al siguiente|
|Se libera una plaza y la cola está vacía|¿Qué pasa con la plaza?|Queda libre|
|Plan con un ciclo (EDA II → PRG II por error)|¿Se acepta el plan?|No: Kahn no consigue ordenar todas las asignaturas y se nombran las afectadas|
|Catálogo cargado en el orden del plan|¿Importa el orden de carga?|Sí: el árbol degenera (altura 55). Se carga por medianas (altura 6)|

</div>

## Lo que dice el modelo

- **Antes del TFG** hay que superar, en cadena, 6 asignaturas: PRG I, PRG II, IS I, IS II, Introducción a la Gestión de Proyectos y Proyectos.
- **Suspender PRG I bloquea 8 asignaturas**: PRG II, EDA I, EDA II, Lenguajes de Programación, IS I, IS II, IA y TFG.
- **Orden mínimo de cursado**: atendiendo solo a las dependencias, el grado cabría en **5 oleadas**, y el plan lo reparte en 8 semestres.
- **Cadenas sin holgura**: Matemática I → Matemática II → Matemática Numérica y PRG I → PRG II → EDA I → EDA II. El plan coloca cada eslabón en el primer semestre posible. Como cada asignatura solo se imparte en su semestre, un suspenso en esas cadenas retrasa un curso entero todo lo que va detrás.

## 2Think

- Si hubiera que distinguir **requisito** de **recomendación**, la arista pasaría a tener un dato. ¿Dónde viviría? Es la pregunta del metro: aparecería una clase `Dependencia` entre dos asignaturas, como `Connection` en [extendido02](https://github.com/mmasias/eda1/tree/main/src/grafos/extendido02).
- ¿Por qué con la cola de Kahn basta con sumar 1 a la oleada de la última previa? Porque la cola saca las asignaturas en oleadas que nunca decrecen, así que la última previa en salir es la de oleada más alta. Con una pila habría que quedarse con el máximo de todas.
- Con las renuncias, la lista de espera se ha mantenido como cola pura, a costa de llevar una lista de renuncias. ¿Merece la pena frente a una lista que deje sacar del medio? ¿Seguiría siendo una lista de espera?

## Nota de diseño

**Lo que cambió al implementar:**

- La matriz del plan iba a ser de asignaturas. No encaja ni con 4º S2 ni con los huecos de optativa, así que pasó a ser una matriz de `Semestre` con una lista en cada celda.
- El curso y el semestre dejaron de pasarse al constructor y se derivan del código, para que no haya datos incoherentes.
- Al pensar las renuncias apareció que una entrada vieja colaba a quien volvía a apuntarse. De ahí sale la regla de no poder volver ese curso.

**Lo que se mantuvo aunque costara:**

- La cola pura para la lista de espera. Obliga a anotar renuncias y a descartar entradas al salir.
- Las aristas guardadas en los dos sentidos (`requisitos` y `habilita`). Duplican referencias, pero permiten recorrer el grafo hacia atrás y hacia delante sin buscar.

# Reto 007 - El Grado en Ingeniería Informática (Daniel Mora)

Dos modelados:

1. **Modelo del grado**: el plan de estudios, igual para todos. Cada pieza es un nodo y cada nivel es una **lista**: el `Grado` es una lista de 4 `Curso`, cada curso una lista de 2 `Semestre` y cada semestre una lista de 5 `Asignatura` (el último tiene 4, porque el TFG vale 12). Las optativas son un nodo `Asignatura` hueco con la lista de sus 5 opciones. Encima, un grafo de requisitos entre asignaturas.
2. **Modelo del alumno**: el grado de un alumno concreto, que suspende, arrastra asignaturas, se queda sin convocatorias o choca con las reglas. Sus nodos son `Alumno` → `Expediente` → `Matricula` / `RegistroAsignatura` → `Intento`, y una cola de pendientes.

El alumno **no copia** el grado: sus registros apuntan a los nodos `Asignatura` del grado. Por eso el mismo grado sirve para pintar el progreso de cualquier alumno.

> Los datos del grado (nombres, códigos, ECTS, optativas) son los de la [web de la UNEATLANTICO](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-en-ingenieria-informatica#group-plan-de-estudios). Lo que la web **no** publica (requisitos entre asignaturas y cifras de permanencia) son **supuestos**, reunidos en constantes.

---

## 1. Modelo del grado

### Nodos

|Nodo|Guarda|Sus hijos|
|-|-|-|
|`Grado`|Nombre, y un índice de todas las asignaturas y requisitos|4 `Curso` en una `Lista`|
|`Curso`|Número|2 `Semestre` en una `Lista`|
|`Semestre`|Número|4 o 5 `Asignatura` en una `Lista`|
|`Asignatura`|Código, nombre, ECTS, tipo (obligatoria, idioma, prácticas, TFG, hueco optativo, opción)|Si es un hueco optativo: sus 5 opciones en una `Lista`|
|`Requisito`|Previa, posterior y si es obligatorio o recomendado|Es una arista: une dos `Asignatura`|

Los créditos se calculan subiendo por los nodos: el semestre suma sus asignaturas, el curso sus semestres y el grado sus cursos. Un hueco optativo vale sus 6 ECTS y no se suman sus opciones (el alumno elige una), así que cada semestre da 30 y el grado 240.

### Tabla de modelado

|Qué se guarda|Cómo entra|Cómo sale / se usa|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Grado > curso > semestre > asignatura|Se construye una vez, en orden (curso 1, 2, 3, 4; semestre 1, 2...)|Se recorre en orden, de principio a fin, para pintar el grado y sumar créditos|**Lista de listas**: el grado es una `Lista<Curso>`, el curso una `Lista<Semestre>` y el semestre una `Lista<Asignatura>`|Árbol: funcionaría, pero no aporta nada; nunca se busca por la estructura, solo se recorre en orden, y eso es justo lo que hace una lista. Matriz `[4][2][5]`: el semestre 8 tiene 4 asignaturas y las optativas tienen 5 opciones. Un nodo genérico para todo: perdería que un `Curso` solo puede tener `Semestre` (lo impone el tipo)|
|Por qué lista y no array en cada nivel|-|-|**Lista**|Array: cada nodo tendría que reservar el máximo aunque use menos (un curso tiene 2 semestres, un semestre 4 o 5 asignaturas)|
|Opciones de una optativa|Al construir|Se recorren; el alumno elige una|**Lista** dentro del nodo hueco|Meterlas como asignaturas sueltas del semestre: el semestre sumaría 54 ECTS en vez de 30|
|Requisitos entre asignaturas|Una arista por relación|DFS: "¿qué se bloquea si suspendo X?", "¿por qué X tiene que ver con Y?"|**Grafo dirigido** con dos tipos de nodo: `Asignatura` y `Requisito`|Matriz de adyacencia: 59 × 59 = 3481 celdas para 26 aristas (99 % vacías), y el tipo de requisito necesitaría una segunda matriz|
|El dato "obligatorio / recomendado"|Al crear la arista|Lo consultan la matrícula y el DFS|**En el `Requisito`**|Dentro de cada asignatura (arrays paralelos de previas y tipos): se guarda dos veces y se puede desalinear (paso 2 del metro)|
|Índice de todas las asignaturas|Al construir|Buscar por código; posición fija para `visitadas[]`|**Array**|Lista: el DFS necesita una posición fija por asignatura|
|Exploración del DFS|Se apilan los vecinos descubiertos|Sale el último descubierto|**Pila**|Recursión: no se usa. Cola: daría un BFS, válido, pero el temario trabaja el DFS|
|Reconstrucción de la cadena|Del destino al origen (siguiendo `llegadaPor`)|Se quiere de origen a destino|**Pila** (le da la vuelta)|Recorrer una lista simple al revés cuesta O(n²)|

### ¿Lista o grafo?

- **Lista** para grado > curso > semestre > asignatura: el orden importa (primero va el curso 1, luego el 2...) y lo único que se hace es recorrerla en ese orden. Cada asignatura está en un solo semestre y cada semestre en un solo curso, así que basta con que cada nodo tenga la lista de los que van dentro.
- **Grafo** para los requisitos, y aquí una lista no basta: Sistemas Distribuidos pide Sistemas Operativos **y** Redes (dos previas), y Programación II abre EDA I **y** Lenguajes. Una asignatura puede estar unida a varias, en cualquier curso.
- Los dos comparten los mismos nodos `Asignatura`: las listas dicen **dónde está** cada una y el grafo **qué necesita**.

### Requisitos (supuesto)

26 aristas: 11 obligatorias y 15 recomendadas (`PlanUneatlantico.construirRequisitos`). Regla: **un requisito obligatorio solo une cursos distintos**. Si uniera dos del mismo curso (Programación I → II), nadie podría matricular primero entero, porque la matrícula se hace al empezar el año. Por eso Programación I → II es solo recomendado.

### Diagramas del grado

|Diagrama|Qué enseña|
|-|-|
|[01-grado-nodos.puml](diagramas/01-grado-nodos.puml)|Los 72 nodos del grado como listas enlazadas: cada padre apunta a la cabeza de su lista y cada nodo al siguiente|
|[02-grado-requisitos.puml](diagramas/02-grado-requisitos.puml)|El grafo de requisitos por cursos (continua = obligatorio, discontinua = recomendado)|
|[03-grado-requisitoDosTiposDeNodo.puml](diagramas/03-grado-requisitoDosTiposDeNodo.puml)|Una cadena con dos tipos de nodo, como `metroDosTiposDeNodo.puml`|
|[04-grado-clases.puml](diagramas/04-grado-clases.puml)|Diagrama de clases del grado|

---

## 2. Modelo del alumno

### Nodos

|Nodo|Guarda|Cuelga de él|
|-|-|-|
|`Alumno`|Nombre|Su `Expediente`|
|`Expediente`|Referencia al `Grado` y las reglas|`Matricula` (una por año, en `Lista`), `RegistroAsignatura` (uno por asignatura cursada, en `Lista`) y la `Cola` de pendientes|
|`Matricula`|Curso académico|Las `Asignatura` del grado matriculadas ese año (`Lista`)|
|`RegistroAsignatura`|Estado (matriculada, aprobada, suspensa, no presentada, reconocida, agotada)|Sus `Intento` (`Lista`) y la `Asignatura` del grado a la que se refiere|
|`Intento`|Curso, convocatoria (ORD/EXT) y nota (o NP)|-|

### Tabla de modelado

|Qué se guarda|Cómo entra|Cómo sale / se usa|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
|Asignaturas pendientes (suspensas tras la extraordinaria)|Al suspender la EXT, por detrás|Al abrir la matrícula siguiente, por delante: **se matriculan antes que nada**|**Cola**|Pila: se matricularía primero lo último suspendido y lo más antiguo se quedaría al fondo, año tras año|
|Convocatorias de una asignatura|Al final, una por examen|Se leen enteras (historial, contar convocatorias) y se mira la última|**Lista**|Pila: daría la última directamente, pero contar o imprimir la vaciaría|
|Registros del expediente|Al cursar o reconocer una asignatura|Se recorren (créditos, media, buscar estado)|**Lista**|Array por posición del grado: 59 casillas para un alumno que lleva 5|
|Matrículas por año|Al final, una por curso académico|Se recorren (historia del alumno)|**Lista**|Cola o pila: leerlas las destruye|
|Asignaturas de una matrícula|Al matricular|Se recorren y se pueden **anular** por el medio|**Lista** con eliminación por valor (nodo dummy)|Pila o cola: no permiten quitar del medio|

### Supuestos (constantes de `Expediente`)

|Supuesto|Valor|
|-|-|
|Convocatorias por asignatura|6 (ordinaria + extraordinaria por curso)|
|"No presentado"|No gasta convocatoria|
|Máximo de ECTS por matrícula|78|
|Permanencia de primer curso|Superar al menos 12 ECTS|
|Practicum|120 ECTS superados para matricularlo|
|TFG|168 ECTS para matricularlo; el resto del grado (228) aprobado para defenderlo|
|Reconocidas (FP, etc.)|Cuentan créditos, sin nota, fuera de la media|

### Anomalías (todas en `salida.txt`)

|Caso|Pregunta que obliga a decidir|Decisión|Alumno|
|-|-|-|-|
|Suspende en ordinaria|¿Se acaba el curso para esa asignatura?|No: va a la extraordinaria del mismo año|Marcos|
|Suspende también la extraordinaria|¿Qué pasa el año siguiente?|Entra en la **cola de pendientes** y se matricula la primera|Marcos, Sergio|
|No se presenta|¿Gasta convocatoria?|No. Si tampoco va a la EXT, pasa a pendientes|Marcos, Pablo|
|Previa obligatoria sin aprobar|¿Se le deja matricular?|No, y se dice cuál falta. Si es recomendada, se matricula con aviso|Marcos, Lucía|
|EXT sin haber hecho la ORD|¿Vale?|No|Marcos|
|Agota las 6 convocatorias|¿Puede volver a matricularse?|No: AGOTADA y aviso de permanencia|Sergio|
|Primer año con menos de 12 ECTS|¿Sigue en el grado?|No, aviso de permanencia|Pablo|
|Viene de FP|¿Cursa lo que ya sabe?|Se le **reconoce**: cuenta créditos, sin nota, y no deja matricularla otra vez|Lucía|
|Se pasa de créditos|¿Cuántos ECTS puede matricular?|Hasta 78|Lucía|
|Matricula el hueco "Optativa I"|¿Qué asignatura es?|Ninguna: tiene que elegir una de las 5 opciones|Lucía|
|Dos opciones de la misma optativa|¿Se puede?|No: "Optativa I ya está cubierta"|Lucía|
|Suspende una optativa y quiere otra|¿Tiene que repetir la misma?|No, pero antes tiene que **anular** la pendiente (que entró sola desde la cola)|Carla|
|Anular después de examinarse|¿Se puede?|No|Carla|
|TFG en primero|¿Se puede matricular?|No: pide 168 ECTS|Lucía|
|Defender el TFG con asignaturas sin aprobar|¿Se califica?|No, y no gasta convocatoria|Lucía|
|Volver a matricular algo aprobado|¿Se permite?|No: "ya está superada"|Lucía|

### Diagramas del alumno

|Diagrama|Qué enseña|
|-|-|
|[05-alumno-nodos.puml](diagramas/05-alumno-nodos.puml)|Los nodos del expediente de Marcos: matrículas, registros, convocatorias, pendientes y rechazos|
|[06-alumno-clases.puml](diagramas/06-alumno-clases.puml)|Diagrama de clases del alumno|
|[07-alumno-estadosAsignatura.puml](diagramas/07-alumno-estadosAsignatura.puml)|Estados de una asignatura en el expediente|
|[08-alumno-flujoMatricular.puml](diagramas/08-alumno-flujoMatricular.puml)|Orden de las comprobaciones al matricular|

---

## 3. Código

|Modelo|Clases|
|-|-|
|Estructuras|`Lista`, `Pila`, `Cola` (enlazadas y genéricas; `Lista.eliminar` con nodo dummy)|
|Grado|`Grado`, `Curso`, `Semestre`, `Asignatura`, `Requisito`, `PlanUneatlantico` (datos)|
|Alumno|`Alumno`, `Expediente`, `Matricula`, `RegistroAsignatura`, `Intento`|
|Escenarios|`Ejemplo`: el grado, los requisitos y cinco alumnos (**Lucía**, de FP a titulada; **Marcos**, suspensos y bloqueos; **Carla**, cambio de optativa; **Sergio**, agota convocatorias; **Pablo**, no cumple la permanencia)|

```bash
javac -encoding UTF-8 -d out *.java
java -ea -Dstdout.encoding=UTF-8 -cp out Ejemplo
```

## 4. 2Think

- El DFS de `buscarCadena` encuentra **una** cadena, no la más corta. ¿Qué cambiaría al usar una cola en vez de una pila?
- Si alguien añadiera `IA → Programación I`, habría un **ciclo** y nadie acabaría el grado. ¿Cómo lo detectaría un DFS antes de dar el grado por bueno?
- ¿En qué orden se pueden cursar las asignaturas respetando todos los requisitos? Es ordenar un grafo sin ciclos, como tareas con dependencias.
- Hoy un grado nuevo obliga a cambiar `PlanUneatlantico`. ¿Cómo se leería de un fichero (tema 005)?

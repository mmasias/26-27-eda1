# Fase 1: Decisiones de modelado del Grado

## 1. Enfoque general

El modelo del **Grado en Ingeniería Informática** representa el plan de estudios oficial como un **catálogo estático e inmutable**. Existe completo desde el inicio y no almacena información dependiente de ningún estudiante (ni notas, ni convocatorias, ni años lectivos). Su función es actuar como estructura de referencia sobre la que luego se construirá el modelo del alumno.

## 2. Observaciones sobre la malla curricular real

Al contrastar el planteamiento base (*4 cursos, 2 semestres por curso, 5 asignaturas por semestre*) con el plan de estudios real aparecen tres reglas clave que condicionan el diseño:

1. **Excepción en el número de asignaturas por semestre:** Todos los semestres suman **30 créditos**, pero **4º Curso – Semestre 2 tiene 4 asignaturas en lugar de 5**, ya que el *Trabajo de Fin de Grado* vale **12 créditos** (el resto valen 6). Por tanto, el semestre no debe modelarse con un tamaño fijo de 5 elementos.
2. **Bloques de optativas en 3º y 4º:** En los cuatro últimos semestres existen cuatro huecos (`Optativa I`, `Optativa II`, `Optativa III` y `Optativa IV`), cada uno con **5 optativas disponibles** a elegir. Meter esas 5 asignaturas sueltas junto a las 4 obligatorias distorsionaría el semestre (parecería tener 9 asignaturas obligatorias).
3. **Ausencia de prerrequisitos bloqueantes:** Aunque existen asignaturas con numeración correlativa (*Programación I / II*, *EDA I / II*, *Bases de Datos I / II*, etc.), en el plan de estudios real **no existen prerrequisitos obligatorios** que impidan matricularse de una asignatura sin haber aprobado otra previa. Esto permite que las hojas del Grado sean independientes entre sí y que el alumno pueda combinar asignaturas de distintos cursos y semestres sin restricciones.

## 3. Estructuras de datos elegidas

| Elemento del dominio | Estructura elegida | Justificación | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- |
| **Jerarquía `Grado → Curso → Semestre → Asignaturas`** | **Árbol n-ario** | Relación estricta de pertenencia en niveles fijos: 1 grado tiene 4 cursos, cada curso 2 semestres y cada semestre sus materias. Cada nodo tiene un único padre y no hay aristas cruzadas entre asignaturas. | **Lista plana:** obligaría a repetir en cada asignatura a qué curso y semestre pertenece, perdiendo la organización natural del plan. |
| **Colección de elementos dentro de cada `Semestre`** | **Lista** | Permite albergar 5 elementos en semestres estándar y 4 en 4º S2 (por el TFG de 12 créditos), además de localizar cualquier asignatura por código sin alterar la estructura. | **Pila o Cola:** en un plan de estudios estático no hay orden LIFO ni FIFO; solo se consulta el catálogo. |
| **Optativas de 3º y 4º (`BloqueOptativa`)** | **Subárbol (nodo intermedio en el Árbol)** | Un nodo `BloqueOptativa` cuelga del semestre como un hueco de 6 créditos y agrupa como hijos las 5 `Asignatura` elegibles. Mantiene limpia la estructura del semestre. | **Mezclarlas en el mismo nivel:** impediría distinguir visual y estructuralmente qué asignaturas son obligatorias y cuáles pertenecen a una misma bolsa de elección. |

> **¿Por qué no hay Grafos, Pilas ni Colas dentro del Grado aislado?** Al no existir prerrequisitos entre asignaturas ni operaciones de entrada/salida secuencial sobre el catálogo, el Grado es un árbol puro. El **Grafo** (por nodos compartidos) y la **Pila** (convocatorias ordinaria/extraordinaria) aparecen en el modelo del Alumno al interactuar con este árbol.

## 4. Contrato mínimo de los nodos del Grado

* **`Grado`**: `nombre` (*"Grado en Ingeniería Informática"*), `creditosTotales` (`240`), lista de 4 `Curso`.
* **`Curso`**: `numero` (`1`..`4`), lista de 2 `Semestre`.
* **`Semestre`**: `numero` (`1`..`2`), `creditosSemestre` (`30`), lista de `Asignatura` obligatorias y, cuando corresponde (3º y 4º), un `BloqueOptativa`.
* **`BloqueOptativa`**: `nombre` (`Optativa I`..`IV`), `creditos` (`6`), lista de 5 `Asignatura` optativas disponibles.
* **`Asignatura`**: `codigo`, `nombre`, `creditos` (`6` o `12`) y `tipo` (`OBLIGATORIA` / `OPTATIVA`).

> **Nota sobre los códigos:** Se emplean los códigos oficiales del plan de estudios (`GII-IYAxxx`, `GII-CSJxxx`, `GII-IDIxxx`, `GII-PRII01` y `GII-TFGII`). En las pocas asignaturas donde la guía docente aún no tenía código indexado, se conserva su nombre oficial y carga en créditos sin inventar identificadores.
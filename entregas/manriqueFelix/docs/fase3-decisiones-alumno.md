# Fase 3: Decisiones de modelado del Alumno

## 1. Enfoque general

A diferencia del Grado (que existe completo e inmutable desde el inicio), el modelo del **Alumno** nace vacío al matricularse por primera vez y **se construye dinámicamente** periodo a periodo mirando al árbol del Grado. El alumno nunca duplica los datos del plan de estudios (`codigo`, `nombre`, `creditos`), sino que enlaza por referencia los nodos `Asignatura` ya existentes.

Para validar que el contrato no se queda en un ejemplo idealizado, las decisiones de esta fase se contrastan contra un **caso de estudio real** (un expediente de ingreso en febrero que atraviesa los cursos académicos `2024-2025`, `2025-2026` y `2026-2027`).

## 2. Casos reales que debe soportar el modelo

1. **Entrada en septiembre o en febrero (mitad de año):** Un alumno que entra en septiembre cursa `Semestre 1` y `Semestre 2` en su primer año académico. Quien entra en febrero (como en el caso real de `2024-2025`) solo cuelga un único nodo (`Semestre 2`) en su primer año lectivo y a partir del siguiente ya cursa ambos.
2. **Carga variable por semestre:** Un semestre cursado no tiene por qué contener exactamente 5 asignaturas. En el expediente real aparecen semestres de **5** (`24/25 S2`), **6** (`25/26 S1` y `S2`) y **4** asignaturas (`26/27 S1` y `S2`).
3. **Mezcla libre de cursos y semestres (sin prerrequisitos):** Confirmada la ausencia de prerrequisitos bloqueantes en la Fase 1, un alumno puede cursar en un mismo año materias de **1º, 2º y 3º simultáneamente** —por ejemplo, aprobar *Matemática II* teniendo pendiente *Matemática I*, cursar materias de 1º S1 durante un `Semestre 2` de nuevo ingreso, o adelantar *Inglés IV* (3º S2) mientras cursa 2º.
4. **Convocatoria ordinaria y extraordinaria (julio):** Dentro de una misma matrícula anual, el alumno realiza primero la convocatoria ordinaria. Si suspende o no se presenta, dispone de un segundo examen en julio (extraordinaria) sin generar una matrícula nueva —como ocurre en *Matemática Discreta* (`3.0` en ordinaria → `5.0` aprobada en extraordinaria). Aunque administrativamente los exámenes de julio se celebren juntos al final del curso, conceptualmente cada nota extraordinaria pertenece a la matrícula concreta que recupera.
5. **Repeticiones múltiples (2ª, 3ª o N-ésima matrícula):** Si tras agotar las dos convocatorias del año la asignatura sigue suspensa, el alumno vuelve a matricularse en años posteriores sin perder el historial previo. El modelo debe soportar tanto segundas matrículas (*Lógica*, *TEO*, *Estadística*) como terceras o sucesivas (*Matemática I* en `24/25`, `25/26` y `26/27`).
6. **Elección de optativas (3º y 4º):** El alumno no se matricula del nodo `BloqueOptativa`, sino directamente de la `Asignatura` optativa concreta elegida entre las 5 opciones de ese bloque.

## 3. Estructuras de datos elegidas

| Elemento del dominio | Estructura elegida | Justificación | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- |
| **Historial temporal (`Alumno → AnioAcademico → SemestreCursado → Matricula`)** | **Árbol dinámico** | Organiza el recorrido real del estudiante por tiempo cursado en lugar de forzar las cajas rígidas de 1º a 4º curso. Permite que un año tenga `1..2` semestres (soportando entrada en febrero). | **Copiar el árbol del Grado:** se rompe en cuanto el alumno entra en febrero, mezcla asignaturas de 1º, 2º y 3º o repite una materia en otro semestre. |
| **Matrículas dentro de un `SemestreCursado`** | **Lista** | Soporta cualquier carga real por semestre (4, 5 o 6 asignaturas en el expediente de validación) y permite consultar libremente cada matrícula. | **Estructura de tamaño fijo (5):** incapaz de reflejar semestres con 4 o 6 materias. |
| **Convocatorias dentro de una `Matricula` (`Ordinaria` / `Extraordinaria`)** | **Pila (LIFO, máx. 2)** | La convocatoria `ORDINARIA` entra en la base; si hay examen en julio, `EXTRAORDINARIA` se apila encima. La cima devuelve siempre la calificación vigente de esa matrícula sin sobreescribir el intento anterior. | **Sobreescribir un único campo `nota`:** borra el historial y oculta si la asignatura se aprobó en ordinaria o en julio. |
| **Enlace `Matricula → Asignatura` (nodos comunes)** | **Grafo dirigido (referencias compartidas)** | Cada `Matricula` apunta al nodo hoja `Asignatura` del árbol del Grado. Al repetir una materia (2ª o 3ª matrícula), múltiples nodos `Matricula` de años distintos apuntan al **mismo** nodo `Asignatura`, rompiendo la regla de un único padre y formando un grafo entre ambos modelos. | **Clonar la asignatura dentro del Alumno:** duplica códigos, nombres y créditos en cada intento e incumple el requisito de nodos comunes. |

> **¿Por qué no hay Cola (FIFO)?** En el expediente de un estudiante no existe un procesamiento estricto por orden de llegada en el que se consuman elementos por el frente; las asignaturas del semestre se consultan libremente (**Lista**) y las convocatorias de una matrícula interesan por su resultado más reciente (**Pila**).

## 4. Contrato mínimo de los nodos del Alumno

- **`Alumno`**: `id`, `nombre`, referencia al `Grado` que cursa y lista dinámica de `AnioAcademico`.
- **`AnioAcademico`**: `periodo` (ej. `"2024-2025"`, `"2025-2026"`, `"2026-2027"`), lista de `1..2` `SemestreCursado`.
- **`SemestreCursado`**: `numero` (`1` o `2`), lista dinámica de `Matricula`.
- **`Matricula`**: `numMatricula` (`1`, `2`, `3`...), referencia a `Asignatura` (nodo común del Grado) y **Pila** de `Convocatoria` (`0..2`, vacía mientras aún no se ha evaluado ninguna convocatoria).
- **`Convocatoria`**: `tipo` (`ORDINARIA` / `EXTRAORDINARIA`), `nota` (`double`) y `estado` (`APROBADA`, `SUSPENSA`, `NO_PRESENTADO`).
# Contrato: Árbol del expediente académico de un alumno

## 1. Responsabilidad

Mi objetivo es representar el expediente académico de un alumno mediante un árbol.

Quiero almacenar las asignaturas en las que se ha matriculado durante los diferentes cursos académicos y guardar el resultado obtenido en cada matrícula.

El alumno puede suspender una asignatura y volver a matricularse de ella en otro curso académico. Por eso, necesito guardar cada matrícula por separado, sin perder la información de las anteriores.

También quiero guardar en qué convocatoria se ha aprobado cada asignatura, ya sea en primera convocatoria o en extraordinaria.

## 2. Estructura de datos

He decidido utilizar un árbol de varios hijos representado mediante la relación primer hijo – siguiente hermano.

Utilizaré un único tipo de nodo para representar todos los elementos del árbol.

Cada nodo tendrá los siguientes atributos:

- `nombre`: nombre del elemento.
- `tipo`: indica si es alumno, curso académico o matrícula.
- `primerHijo`: referencia al primer hijo.
- `siguienteHermano`: referencia al siguiente hermano.

Además, los nodos que representan una matrícula tendrán estos atributos:

- `numeroMatricula`: indica cuántas veces se ha matriculado el alumno de esa asignatura.
- `estado`: indica si la asignatura está aprobada, suspensa o pendiente.
- `convocatoria`: indica si la asignatura se ha aprobado en primera convocatoria o en extraordinaria.

Si la asignatura todavía no está aprobada, la convocatoria no tendrá ningún valor.

## 3. Organización del árbol

He establecido la siguiente organización:

- La raíz del árbol representa al alumno.
- Los hijos de la raíz representan los diferentes cursos académicos.
- Los hijos de cada curso académico representan las matrículas de las asignaturas realizadas durante ese curso.
- Cada matrícula guarda el nombre de la asignatura, el número de matrícula, el estado y, cuando corresponda, la convocatoria en la que se ha aprobado.

Cuando el alumno repite una asignatura, creo un nuevo nodo de matrícula dentro del curso académico correspondiente. Así puedo conservar los resultados de las matrículas anteriores.

## 4. Tabla de decisiones de diseño

| Qué se guarda | Decisión | Justificación | Alternativa descartada | Limitación asumida |
|---|---|---|---|---|
| Expediente académico | Utilizo un árbol. | Me permite organizar la información por cursos académicos. | Utilizar una lista sin niveles. | Necesito recorrer el árbol para consultar los datos. |
| Cursos académicos | Los guardo como hijos de la raíz. | Así puedo separar las matrículas de cada año. | Guardar todas las matrículas juntas. | Cada matrícula debe pertenecer a un curso académico. |
| Matrículas | Creo un nodo por cada matrícula de una asignatura. | Puedo conservar los resultados anteriores. | Guardar una única asignatura y modificar su estado. | Una asignatura puede aparecer varias veces. |
| Asignaturas repetidas | Permito varios nodos con el mismo nombre. | Así puedo registrar cada intento por separado. | Sobrescribir la matrícula anterior. | Debo distinguir cada matrícula mediante su número. |
| Resultado | Guardo el estado de cada matrícula. | Puedo saber si está aprobada, suspensa o pendiente. | Guardar solamente el nombre de la asignatura. | El estado pertenece a cada matrícula. |
| Convocatoria | Guardo si se ha aprobado en primera convocatoria o en extraordinaria. | Puedo conocer en qué convocatoria consiguió aprobar el alumno. | No guardar la convocatoria. | Solo tiene valor cuando la asignatura está aprobada. |
| Estructura | Utilizo primer hijo – siguiente hermano. | Me permite representar varios hijos sin utilizar un árbol binario. | Utilizar un árbol binario. | Cada nodo tiene un único enlace al primer hijo y otro al siguiente hermano. |

## 5. Operaciones

He definido las siguientes operaciones:

- `añadirCursoAcademico()`: añade un nuevo curso académico al expediente.
- `añadirMatricula()`: añade una matrícula de una asignatura a un curso académico.
- `buscarAsignatura()`: permite buscar las matrículas de una asignatura.
- `actualizarEstado()`: permite actualizar el resultado de una matrícula y su convocatoria cuando se aprueba.
- `mostrarExpediente()`: muestra el expediente académico completo del alumno.

## 6. Invariantes

Para mantener una organización correcta del árbol, establezco las siguientes condiciones:

- La raíz siempre representa al alumno.
- Los cursos académicos son hijos de la raíz.
- Las matrículas pertenecen a un curso académico.
- Una misma asignatura puede aparecer varias veces si el alumno se ha matriculado de ella en diferentes ocasiones.
- Cada matrícula tiene su propio número y estado.
- Cada matrícula aprobada indica si se ha conseguido aprobar en primera convocatoria o en extraordinaria.
- Si una matrícula está suspensa o pendiente, no tiene una convocatoria de aprobado.
- La información de las matrículas anteriores no se elimina al repetir una asignatura.
- Todos los elementos del árbol utilizan el mismo tipo de nodo.

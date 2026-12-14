# Contrato: Árbol del expediente académico de un alumno

## 1. Responsabilidad

Mi objetivo es representar el expediente académico de un alumno mediante una estructura de árbol.

Quiero almacenar las asignaturas en las que se ha matriculado el alumno a lo largo de los diferentes cursos académicos y guardar el resultado obtenido en cada matrícula.

Debo tener en cuenta que un alumno puede suspender una asignatura y volver a matricularse de ella en otro curso académico. Por tanto, necesito poder registrar varias matrículas de una misma asignatura sin perder la información de las anteriores.

## 2. Estructura de datos

He decidido utilizar un árbol de varios hijos representado mediante la relación **primer hijo – siguiente hermano**.

Utilizaré un mismo tipo de nodo para representar los diferentes elementos del expediente.

Cada nodo tendrá los siguientes atributos:

- `nombre`: nombre del elemento.
- `tipo`: indica si el nodo representa un alumno, un curso académico o una matrícula.
- `primerHijo`: referencia al primer hijo del nodo.
- `siguienteHermano`: referencia al siguiente nodo que comparte el mismo padre.

En los nodos que representan una matrícula también guardaré:

- `numeroMatricula`: indica cuántas veces se ha matriculado el alumno de esa asignatura.
- `estado`: indica si la asignatura está aprobada, suspensa o pendiente.

## 3. Organización del árbol

He establecido la siguiente organización:

- La raíz representa al alumno.
- Los hijos de la raíz representan los diferentes cursos académicos.
- Los hijos de cada curso académico representan las matrículas de las asignaturas realizadas durante ese año.
- Cada matrícula almacena el nombre de la asignatura, el número de matrícula y su estado.

De esta manera, si un alumno suspende una asignatura y vuelve a matricularse de ella, crearé un nuevo nodo de matrícula dentro del curso académico correspondiente.

## 4. Tabla de decisiones de diseño

| Qué necesito representar | Decisión que he tomado | Justificación | Alternativa descartada |
|---|---|---|---|
| Expediente del alumno | Utilizar un árbol | Permite organizar la información por niveles. | Utilizar una lista sin jerarquía. |
| Diferentes cursos académicos | Crear nodos de curso académico | Permite separar las matrículas de cada año. | Guardar todas las matrículas juntas. |
| Matrículas de asignaturas | Crear un nodo por cada matrícula | Permite conservar cada intento realizado. | Guardar una única asignatura y modificar su estado. |
| Asignaturas repetidas | Permitir varios nodos con el mismo nombre | Un alumno puede matricularse varias veces de una misma asignatura. | No permitir asignaturas repetidas. |
| Resultado de cada matrícula | Guardar un estado | Permite saber si está aprobada, suspensa o pendiente. | Guardar únicamente el nombre de la asignatura. |
| Organización de los nodos | Utilizar primer hijo y siguiente hermano | Permite representar un árbol con varios hijos. | Utilizar un árbol binario. |

## 5. Operaciones

He definido las siguientes operaciones para trabajar con el expediente:

- `añadirCursoAcademico()`: añade un nuevo curso académico al expediente.
- `añadirMatricula()`: registra una matrícula de una asignatura.
- `buscarAsignatura()`: permite localizar las matrículas de una asignatura.
- `actualizarEstado()`: modifica el estado de una matrícula.
- `mostrarExpediente()`: muestra el historial académico del alumno.

## 6. Invariantes

Para mantener una organización correcta del árbol, establezco las siguientes condiciones:

- La raíz siempre representa a un alumno.
- Los cursos académicos siempre serán hijos de la raíz.
- Las matrículas siempre pertenecerán a un curso académico.
- Una misma asignatura podrá aparecer varias veces en el expediente.
- Cada matrícula tendrá su propio número de matrícula y estado.
- Los datos de matrículas anteriores se conservarán aunque el alumno vuelva a matricularse de la misma asignatura.
- Todos los elementos utilizarán el mismo tipo de nodo.

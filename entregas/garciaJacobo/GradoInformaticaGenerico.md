# Contrato – Modelo genérico de un grado universitario

## 1. Responsabilidad

El objetivo de este modelo es representar el plan de estudios de cualquier grado universitario mediante un árbol.

El árbol organiza la información del grado en cursos, cuatrimestres y asignaturas. También permite agrupar las asignaturas optativas dentro de un nodo específico.

El modelo no establece un número fijo de cursos, cuatrimestres ni asignaturas, ya que cada grado puede tener una organización diferente.

Se utilizará el grado de Ingeniería Informática como ejemplo para comprobar el funcionamiento del modelo.

## 2. Estructura de datos

Se utilizará un árbol de varios hijos representado mediante la relación **primer hijo – siguiente hermano**.

Cada nodo tendrá los siguientes atributos:

- `nombre`: nombre del elemento representado.
- `creditos`: número de créditos de la asignatura. En los demás tipos de nodos no se utiliza.
- `tipo`: indica si el nodo representa un grado, curso, cuatrimestre, asignatura o grupo de optativas.
- `primerHijo`: referencia al primer hijo del nodo.
- `siguienteHermano`: referencia al siguiente nodo que comparte el mismo padre.

Todos los elementos utilizarán el mismo tipo de nodo.

## 3. Organización del árbol

La organización será la siguiente:

- **Raíz:** representa el grado universitario.
- **Hijos de la raíz:** representan los cursos.
- **Hijos de cada curso:** representan los cuatrimestres.
- **Hijos de cada cuatrimestre:** representan las asignaturas y, si existen, el nodo de optativas.
- **Hijos del nodo de optativas:** representan las diferentes asignaturas optativas disponibles.

Esta organización permite que cada grado tenga tantos cursos, cuatrimestres y asignaturas como necesite.

## 4. Tabla de decisiones de diseño

| Qué necesitamos representar | Decisión tomada | Justificación | Alternativa descartada | Qué conlleva la decisión |
|---|---|---|---|---|
| La organización del grado | Utilizar un árbol | La información está organizada por niveles y existe una relación entre los elementos. | Utilizar una lista | Es necesario recorrer el árbol para acceder a los diferentes niveles. |
| Elementos con varios hijos | Utilizar primer hijo y siguiente hermano | Permite que un nodo tenga cualquier número de hijos. | Utilizar un árbol binario tradicional | Para acceder a los hijos puede ser necesario recorrer los hermanos. |
| Los diferentes elementos del grado | Utilizar un único tipo de nodo | Todos los elementos comparten una estructura similar. | Crear una clase diferente para cada elemento | Es necesario utilizar el atributo `tipo` para distinguirlos. |
| Las asignaturas optativas | Crear un nodo específico de optativas | Permite agrupar las diferentes opciones disponibles. | Colocar todas las optativas directamente en el cuatrimestre | Se añade un nivel más al árbol. |
| La información de las asignaturas | Guardar nombre y créditos en el nodo | Permite conocer la información de cada asignatura individualmente. | Guardar los créditos únicamente en el cuatrimestre | No se podrían consultar fácilmente los créditos de cada asignatura. |
| La cantidad de elementos | Permitir un número variable de nodos | Cada grado puede tener una cantidad diferente de cursos, cuatrimestres y asignaturas. | Establecer cantidades fijas | El árbol se construye según las necesidades de cada grado. |

## 5. Operaciones

- `añadirCurso()`: añade un curso como hijo del nodo raíz.
- `añadirCuatrimestre()`: añade un cuatrimestre como hijo de un curso.
- `añadirAsignatura()`: añade una asignatura como hija de un cuatrimestre o de un nodo de optativas.
- `añadirOptativas()`: crea el nodo que agrupa las asignaturas optativas de un cuatrimestre.
- `buscarAsignatura()`: busca una asignatura dentro del plan de estudios.
- `mostrarPlanEstudios()`: muestra la organización completa del grado.

## 6. Invariantes

- La raíz del árbol siempre representa un grado universitario.
- Los cursos dependen directamente del grado.
- Los cuatrimestres dependen de un curso.
- Las asignaturas dependen de un cuatrimestre o de un nodo de optativas.
- El nodo de optativas solamente agrupa asignaturas optativas.
- Las asignaturas tienen nombre y número de créditos.
- Todos los elementos utilizan la misma estructura de nodo.
- No existe un límite fijo en el número de cursos, cuatrimestres o asignaturas.

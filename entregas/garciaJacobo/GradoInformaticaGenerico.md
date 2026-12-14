# Contrato – Modelo genérico de un grado universitario

## 1. Responsabilidad

Mi objetivo es representar el plan de estudios de cualquier grado universitario mediante un árbol.

Quiero organizar la información del grado en cursos, cuatrimestres y asignaturas. También quiero poder agrupar las asignaturas optativas dentro de un nodo específico.

No voy a establecer un número fijo de cursos, cuatrimestres ni asignaturas, ya que cada grado puede tener una organización diferente.

Utilizaré el grado de Ingeniería Informática como ejemplo para comprobar el funcionamiento de mi modelo.

## 2. Estructura de datos

He decidido utilizar un árbol de varios hijos representado mediante la relación **primer hijo – siguiente hermano**.

Cada nodo tendrá los siguientes atributos:

- `nombre`: nombre del elemento que representa.
- `creditos`: número de créditos de la asignatura. En los demás tipos de nodos no lo utilizaré.
- `tipo`: indica si el nodo representa un grado, curso, cuatrimestre, asignatura o grupo de optativas.
- `primerHijo`: referencia al primer hijo del nodo.
- `siguienteHermano`: referencia al siguiente nodo que comparte el mismo padre.

He decidido que todos los elementos utilicen el mismo tipo de nodo para simplificar la estructura.

## 3. Organización del árbol

He establecido la siguiente organización:

- **Raíz:** representa el grado universitario.
- **Hijos de la raíz:** representan los cursos.
- **Hijos de cada curso:** representan los cuatrimestres.
- **Hijos de cada cuatrimestre:** representan las asignaturas y, si existen, el nodo de optativas.
- **Hijos del nodo de optativas:** representan las diferentes asignaturas optativas disponibles.

Con esta organización consigo que cada grado pueda tener tantos cursos, cuatrimestres y asignaturas como necesite.

## 4. Tabla de decisiones de diseño

| Qué necesito representar | Decisión que he tomado | Justificación | Alternativa que he descartado | Qué conlleva mi decisión |
|---|---|---|---|---|
| La organización del grado | Utilizar un árbol | La información está organizada por niveles y existe una relación entre los elementos. | Utilizar una lista | Es necesario recorrer el árbol para acceder a los diferentes niveles. |
| Elementos con varios hijos | Utilizar primer hijo y siguiente hermano | Me permite que un nodo tenga cualquier número de hijos. | Utilizar un árbol binario tradicional | Para acceder a los hijos puede ser necesario recorrer los hermanos. |
| Los diferentes elementos del grado | Utilizar un único tipo de nodo | Todos los elementos comparten una estructura similar. | Crear una clase diferente para cada elemento | Necesito utilizar el atributo `tipo` para distinguirlos. |
| Las asignaturas optativas | Crear un nodo específico de optativas | Me permite agrupar las diferentes opciones disponibles. | Colocar todas las optativas directamente en el cuatrimestre | Añado un nivel más al árbol. |
| La información de las asignaturas | Guardar nombre y créditos en el nodo | Puedo conocer la información de cada asignatura individualmente. | Guardar los créditos únicamente en el cuatrimestre | No podría consultar fácilmente los créditos de cada asignatura. |
| La cantidad de elementos | Permitir un número variable de nodos | Cada grado puede tener una cantidad diferente de cursos, cuatrimestres y asignaturas. | Establecer cantidades fijas | Construyo el árbol según las necesidades de cada grado. |

## 5. Operaciones

He definido las siguientes operaciones para trabajar con el árbol:

- `añadirCurso()`: añade un curso como hijo del nodo raíz.
- `añadirCuatrimestre()`: añade un cuatrimestre como hijo de un curso.
- `añadirAsignatura()`: añade una asignatura como hija de un cuatrimestre o de un nodo de optativas.
- `añadirOptativas()`: crea el nodo que agrupa las asignaturas optativas de un cuatrimestre.
- `buscarAsignatura()`: busca una asignatura dentro del plan de estudios.
- `mostrarPlanEstudios()`: muestra la organización completa del grado.

## 6. Invariantes

Para mantener una organización correcta del árbol, establezco las siguientes condiciones:

- La raíz del árbol siempre representa un grado universitario.
- Los cursos dependen directamente del grado.
- Los cuatrimestres dependen de un curso.
- Las asignaturas dependen de un cuatrimestre o de un nodo de optativas.
- El nodo de optativas solamente agrupa asignaturas optativas.
- Las asignaturas tienen nombre y número de créditos.
- Todos los elementos utilizan la misma estructura de nodo.
- No establezco un límite fijo en el número de cursos, cuatrimestres o asignaturas.
- ## 7. Diagrama UML completo del árbol

## 7. Diagrama del árbol completo

El siguiente diagrama representa un ejemplo del grado de Ingeniería Informática. Cada cuatrimestre contiene una asignatura obligatoria de ejemplo y, en tercero y cuarto, un nodo de optativas con cinco asignaturas disponibles.

```mermaid
flowchart TB
    G["Grado: Ingeniería Informática"]

    G --> C1["1.º Curso"]
    G --> C2["2.º Curso"]
    G --> C3["3.º Curso"]
    G --> C4["4.º Curso"]

    C1 --> C11["1.º Cuatrimestre"]
    C1 --> C12["2.º Cuatrimestre"]

    C2 --> C21["1.º Cuatrimestre"]
    C2 --> C22["2.º Cuatrimestre"]

    C3 --> C31["1.º Cuatrimestre"]
    C3 --> C32["2.º Cuatrimestre"]

    C4 --> C41["1.º Cuatrimestre"]
    C4 --> C42["2.º Cuatrimestre"]

    C11 --> A1["Asignatura"]
    C12 --> A2["Asignatura"]
    C21 --> A3["Asignatura"]
    C22 --> A4["Asignatura"]

    C31 --> A5["Asignatura"]
    C31 --> O31["Optativas"]
    O31 --> O311["Optativa 1"]
    O31 --> O312["Optativa 2"]
    O31 --> O313["Optativa 3"]
    O31 --> O314["Optativa 4"]
    O31 --> O315["Optativa 5"]

    C32 --> A6["Asignatura"]
    C32 --> O32["Optativas"]
    O32 --> O321["Optativa 1"]
    O32 --> O322["Optativa 2"]
    O32 --> O323["Optativa 3"]
    O32 --> O324["Optativa 4"]
    O32 --> O325["Optativa 5"]

    C41 --> A7["Asignatura"]
    C41 --> O41["Optativas"]
    O41 --> O411["Optativa 1"]
    O41 --> O412["Optativa 2"]
    O41 --> O413["Optativa 3"]
    O41 --> O414["Optativa 4"]
    O41 --> O415["Optativa 5"]

    C42 --> A8["Asignatura"]
    C42 --> O42["Optativas"]
    O42 --> O421["Optativa 1"]
    O42 --> O422["Optativa 2"]
    O42 --> O423["Optativa 3"]
    O42 --> O424["Optativa 4"]
    O42 --> O425["Optativa 5"]
```

**Distribución del ejemplo:**
- Primero: una asignatura por cuatrimestre.
- Segundo: una asignatura por cuatrimestre.
- Tercero: una asignatura y cinco optativas en cada cuatrimestre.
- Cuarto: una asignatura y cinco optativas en cada cuatrimestre.

Las cinco optativas de cada cuatrimestre se agrupan dentro de su propio nodo `Optativas`.
   

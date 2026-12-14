# Modelo del Grado en Ingeniería Informática

## 1. Introducción

El objetivo de este modelo es representar la organización del Grado
en Ingeniería Informática y gestionar la evolución académica de
los alumnos durante la carrera.

Para ello, se utilizan diferentes estructuras de datos, como
árboles, arreglos, listas enlazadas, colas y pilas, seleccionadas
según las necesidades y restricciones de cada elemento.

El modelo se divide en dos estructuras principales:

- **Árbol 1:** Plan de estudios del grado.
- **Árbol 2:** Expediente académico del alumno.

Ambos árboles están relacionados, permitiendo consultar las
asignaturas del grado y registrar el progreso de cada estudiante.

---

## 2. Reglas y restricciones del grado

El modelo se desarrolla teniendo en cuenta las siguientes reglas:

- El grado tiene una duración de 4 años.
- Cada curso se divide en 2 semestres.
- Cada semestre contempla 30 créditos.
- El grado tiene un total de 240 créditos.
- Las asignaturas tienen 6 créditos, excepto el Trabajo de Fin
  de Grado (TFG), que tiene 12.
- Cada asignatura es impartida por un profesor.
- En tercero y cuarto se debe elegir una optativa por semestre
  entre cinco alternativas.
- El alumno puede matricularse de un máximo de 15 asignaturas
  por año.
- Cada periodo académico permite entre 1 y 8 asignaturas,
  respetando el límite anual.
- Cada asignatura dispone de un máximo de 4 convocatorias.
- Las asignaturas suspendidas se repiten al año siguiente
  en el mismo semestre.
- El alumno puede comenzar la carrera en febrero o septiembre.

---

## 3. Tabla de modelado de estructuras de datos

| Elemento | Qué se almacena | Estructura elegida | Justificación |
|---|---|---|---|
| Grado | Plan de estudios | Árbol | Representa la organización jerárquica de la carrera. |
| Cursos | Los cuatro cursos del grado | Arreglo | La cantidad de cursos es fija. |
| Semestres | Dos semestres por curso | Arreglo | Cada curso tiene exactamente dos semestres. |
| Asignaturas | Nombre, créditos, tipo e idioma | Lista enlazada | Permite almacenar una cantidad variable de asignaturas. |
| Optativas | Alternativas disponibles | Lista | Permite recorrer y seleccionar una asignatura. |
| Semestres del alumno | Orden de los semestres que debe cursar | Cola FIFO | Respeta el orden académico según el ingreso. |
| Periodos académicos | Historial de periodos cursados | Lista enlazada | Permite incorporar nuevos periodos progresivamente. |
| Matrículas | Asignaturas matriculadas | Lista enlazada | La cantidad de asignaturas puede variar. |
| Convocatorias | Intentos, notas y resultados | Pila LIFO | Facilita la consulta del intento más reciente. |

---

## 4. Árbol 1: Plan de estudios del grado

El primer árbol representa la estructura fija del Grado en
Ingeniería Informática.

Su organización es la siguiente:

- `NodoGrado`
  - `NodoPlanEstudio`
    - `NodoCurso`
      - `NodoSemestre`
        - `NodoAsignatura`
        - Lista de optativas.

### 4.1. NodoGrado

Representa el Grado en Ingeniería Informática y contiene
la referencia al plan de estudios correspondiente.

### 4.2. NodoPlanEstudio

Contiene un arreglo de cuatro posiciones, donde cada posición
representa uno de los cursos del grado.

| Posición | Curso |
|---|---|
| 0 | Primer curso |
| 1 | Segundo curso |
| 2 | Tercer curso |
| 3 | Cuarto curso |

Se utiliza un arreglo porque el número de cursos es fijo
y no necesita modificarse durante la ejecución.

### 4.3. NodoCurso

Cada curso contiene un arreglo de dos posiciones:

- Posición 0: Primer semestre.
- Posición 1: Segundo semestre.

Esto permite acceder directamente a cualquiera de los
semestres de un curso.

### 4.4. NodoSemestre

Cada semestre contiene una lista enlazada de asignaturas.

Se utiliza una lista porque no todos los semestres tienen
la misma cantidad de asignaturas. Por ejemplo, el último
semestre de cuarto curso contiene cuatro asignaturas,
debido a que el TFG tiene 12 créditos.

### 4.5. NodoAsignatura

Representa una asignatura del plan de estudios y almacena
información como:

- Código.
- Nombre.
- Número de créditos.
- Tipo de asignatura.
- Idioma.
- Profesor responsable.

Las asignaturas pueden clasificarse como:

- Básicas.
- Obligatorias.
- Optativas.
- Trabajo de Fin de Grado.

### 4.6. Asignaturas optativas

En tercero y cuarto curso existen cuatro grupos de optativas:

| Grupo | Curso | Semestre |
|---|---|---|
| Optativa I | Tercero | Primero |
| Optativa II | Tercero | Segundo |
| Optativa III | Cuarto | Primero |
| Optativa IV | Cuarto | Segundo |

Cada grupo contiene una lista de cinco alternativas,
de las cuales el alumno debe seleccionar una.

---

## 5. Árbol 2: Expediente académico del alumno

El segundo árbol representa la información académica
del estudiante y su evolución durante la carrera.

Su organización es la siguiente:

- `NodoAlumno`
  - Cola de semestres.
  - Lista de periodos académicos.
    - `NodoPeriodo`
      - Lista de matrículas.
        - `NodoMatricula`
          - Referencia a la asignatura.
          - Pila de convocatorias.

A diferencia del plan de estudios, esta estructura es
dinámica, ya que aumenta conforme el alumno avanza
en la carrera.

### 5.1. NodoAlumno

Representa al estudiante y almacena información como:

- DNI.
- Nombre.
- Fecha o periodo de ingreso.
- Cola de semestres pendientes.
- Historial de periodos académicos.

### 5.2. Cola de semestres

Se utiliza una cola FIFO (First In, First Out) para gestionar
el orden en el que el alumno debe cursar los semestres.

El orden depende del periodo de ingreso:

| Ingreso | Orden de los semestres |
|---|---|
| Septiembre | Primer semestre → Segundo semestre |
| Febrero | Segundo semestre → Primer semestre |

La cola permite consultar el siguiente semestre pendiente
y retirarlo cuando corresponda avanzar al siguiente.

### 5.3. Lista de periodos académicos

Cada alumno dispone de una lista enlazada que almacena
los periodos académicos en orden cronológico.

Cada `NodoPeriodo` contiene las asignaturas matriculadas
durante ese periodo.

Se utiliza una lista enlazada porque no se conoce de
antemano cuántos periodos necesitará el alumno para
finalizar la carrera.

### 5.4. Lista de matrículas

Cada periodo contiene una lista de matrículas que representa
las asignaturas que el alumno cursa durante dicho periodo.

Cada `NodoMatricula` contiene:

- Referencia a la asignatura del plan de estudios.
- Número de intento de matrícula.
- Estado de la asignatura.
- Historial de convocatorias.

Los posibles estados son:

- `MATRICULADA`
- `APROBADA`
- `SUSPENDIDA`

### 5.5. Pila de convocatorias

Cada matrícula dispone de una pila LIFO (Last In, First Out)
que permite almacenar los resultados de las convocatorias.

Cada convocatoria registra:

- Número de convocatoria.
- Nota obtenida.
- Resultado académico.

La convocatoria más reciente se encuentra en la cima
de la pila, facilitando su consulta.

El historial debe respetar el máximo de cuatro convocatorias
por asignatura, incluyendo las realizadas en matrículas anteriores.

---

## 6. Gestión de asignaturas suspendidas

Cuando un alumno suspende una asignatura, esta debe
repetirse al año siguiente en el mismo semestre.

El funcionamiento es el siguiente:

1. Se registra la convocatoria suspendida.
2. La asignatura queda pendiente de aprobar.
3. Se incluye en la matrícula del año siguiente.
4. Se incrementa el número de intento de matrícula.
5. Se conserva el historial de convocatorias anteriores.
6. Se registra el resultado de la nueva convocatoria.

### Ejemplo: Programación II

| Año académico | Convocatoria | Resultado |
|---|---|---|
| Primer año | Convocatoria 1 | Suspendida |
| Segundo año | Convocatoria 2 | Suspendida |
| Tercer año | Convocatoria 3 | Aprobada |

La pila de convocatorias quedaría representada de la
siguiente manera:

| Posición | Convocatoria | Resultado |
|---|---|---|
| Cima | Convocatoria 3 | Aprobada |
| Intermedia | Convocatoria 2 | Suspendida |
| Base | Convocatoria 1 | Suspendida |

De esta manera, se conserva todo el historial académico
sin eliminar los resultados anteriores.

---

## 7. Gestión del límite de matrículas

El alumno puede matricularse de un máximo de 15
asignaturas por año académico.

Para realizar la matrícula se establece el siguiente orden:

1. Incluir las asignaturas suspendidas pendientes.
2. Consultar las asignaturas del curso siguiente.
3. Incorporar las asignaturas nuevas disponibles.
4. Comprobar que no se supera el límite anual.
5. Aplazar las asignaturas que no puedan incluirse.

### Ejemplo

Suponiendo que el siguiente curso tiene 10 asignaturas:

| Asignaturas suspendidas | Asignaturas nuevas | Total | Asignaturas nuevas aplazadas |
|---|---|---|---|
| 0 | 10 | 10 | 0 |
| 3 | 10 | 13 | 0 |
| 5 | 10 | 15 | 0 |
| 6 | 9 | 15 | 1 |
| 8 | 7 | 15 | 3 |

Esto permite priorizar las asignaturas pendientes sin
superar las restricciones académicas establecidas.

---

## 8. Relación entre los dos árboles

El árbol del plan de estudios contiene las asignaturas
oficiales del grado, mientras que el árbol del alumno
contiene las referencias a las asignaturas matriculadas.

Por ejemplo, si un alumno cursa Programación II varias
veces, no se crean nuevas asignaturas en el plan de estudios.

En su lugar, se crean diferentes registros de matrícula
que apuntan al mismo `NodoAsignatura`.

Esta relación permite:

- Evitar la duplicación de asignaturas.
- Mantener la información centralizada.
- Conservar el historial académico.
- Consultar las asignaturas aprobadas y suspendidas.
- Gestionar las repeticiones de asignaturas.
- Controlar el número de convocatorias.
- Consultar el progreso del estudiante.

---

## 9. Justificación de las estructuras seleccionadas

### Árbol

Permite representar las relaciones jerárquicas entre
el grado, los cursos, los semestres y las asignaturas.

### Arreglo

Se utiliza cuando la cantidad de elementos es conocida
y fija, como los cuatro cursos y los dos semestres.

### Lista enlazada

Permite almacenar cantidades variables de elementos
e incorporar nuevos registros sin establecer un tamaño fijo.

### Cola FIFO

Garantiza que los semestres se gestionen siguiendo
el orden académico correspondiente.

### Pila LIFO

Permite acceder directamente a la convocatoria más
reciente, conservando las convocatorias anteriores.

---

## 10. Conclusión

El modelo permite representar tanto la organización
del Grado en Ingeniería Informática como la evolución
académica de cada estudiante.

La separación entre el plan de estudios y el expediente
del alumno facilita la gestión de matrículas, asignaturas
optativas, convocatorias, suspensos y restricciones académicas.

La utilización de árboles, arreglos, listas enlazadas,
colas y pilas permite organizar la información de forma
estructurada, evitando duplicidades y seleccionando
la estructura de datos más adecuada para cada necesidad.
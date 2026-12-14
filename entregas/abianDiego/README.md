# Reto 007: modelo del Grado en Ingeniería Informática

Hay que modelar el grado con un árbol: el grado tiene 4 cursos, cada curso 2 semestres y cada semestre sus asignaturas, y en cada asignatura el nombre, los créditos, el profesor y el código. Después hay que modelar lo mismo para cada alumno.

Las asignaturas y los créditos los he sacado de la [web del grado](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-en-ingenieria-informatica). La web no da ni el código ni el profesor, así que los códigos son de ejemplo (`GII-21-04` = curso 2, semestre 1, asignatura 4) y en el profesor pongo `¿?` menos en EDA I.

Cada cosa la dibujo de las tres formas que hizo el profesor en la pizarra: la cadena de clases, cajas dentro de cajas y el árbol indentado. Los `.puml` están en `modelosUML/` y las imágenes en `images/`.

## Parte 1: el plan de estudios

### 1. La cadena

![](images/01-planCadena.svg)

No todos los semestres tienen 5 asignaturas:

- En 3º y 4º cada semestre tiene sus obligatorias y 5 optativas, de las que se elige una. Las optativas cuelgan directamente del semestre con `tipo = OP`, sin un nodo "Optativa" en medio, como nos dijo el profesor.
- El 2º semestre de 4º tiene una obligatoria menos porque el TFG vale 12 créditos.

Lo que sí se cumple siempre es que cada semestre suma 30 créditos.

### 2. Cajas dentro de cajas

![](images/02-planCajas.svg)

### 3. Árbol indentado

Con las 55 asignaturas del grado:

![](images/03-planIndentado.svg)

### Metaárbol

La cadena del punto 1 es el **metaárbol**: el molde que dice qué niveles hay y cuántos hijos tiene cada uno, pero sin ninguna asignatura. El árbol del punto 3 es el **árbol de datos**: lo que sale del molde con los datos de verdad. Es como una clase y un objeto.

![](images/04-metaArbol.svg)

Tenerlo separado sirve para que el mismo código valga para otro grado: si un grado tiene 3 cursos o trimestres en vez de semestres, solo cambia el molde.

## Parte 2: cada alumno

El plan es el mismo para todos, así que el alumno no lo copia: cada matrícula apunta a una asignatura del plan. Lo que se guarda del alumno es lo que le ha pasado a él.

### 1. La cadena

![](images/05-alumnoCadena.svg)

### 2. Cajas dentro de cajas

![](images/06-alumnoCajas.svg)

### 3. Árbol indentado

Bruno suspende Matemática I y Física en 1º y las vuelve a coger en 2º junto con las de 2º. Además le convalidaron Programación I porque venía de un ciclo:

![](images/07-alumnoIndentado.svg)

### Cómo entran los casos raros

|Caso|Cómo se ve en el modelo|
|-|-|
|Aprueba todo a la primera|4 años, todas las matrículas con `vez = 1`|
|Suspende y la repite al año siguiente|La asignatura vuelve a salir en el año siguiente con `vez = 2`, `3`… (como mucho 4)|
|Coge más o menos asignaturas un año|El año tiene más o menos matrículas: de 31 a 90 créditos a tiempo completo y de 6 a 30 a tiempo parcial|
|Tarda más de 4 años o deja un año sin matricularse|Hay más años, o falta ese año|
|No se presenta al examen|Convocatoria con `no presentado`, que cuenta igual que un suspenso|
|Viene de otra carrera o de un ciclo|La asignatura va en `Convalidada` y no se matricula|

Las reglas (las 4 veces, los créditos por año…) son de la [normativa de permanencia](https://www.uneatlantico.es/sites/default/files/inline-files/normativa-permiso-permanencia-estudios_v1.pdf) de la universidad.

## Por qué cada estructura

|Dato|Estructura|Por qué|Alternativa descartada|Limitación|
|-|-|-|-|-|
|Plan de estudios|Árbol|<sub>Cada asignatura está en un solo semestre y cada semestre en un solo curso, así que cada nodo tiene un solo padre.|<sub>Una lista de asignaturas con el curso y el semestre como datos: para ver qué hay en un semestre tendrías que recorrerla entera.|<sub>Si una asignatura estuviera en dos semestres no cabría.|
|Hijos de cada nodo del plan|Array de tamaño fijo|<sub>El plan no cambia durante el curso: 4 cursos, 2 semestres y como mucho 9 asignaturas.|<sub>Lista: sirve para cosas que crecen y aquí no crece nada.|<sub>Si cambia el plan hay que cambiar el tamaño.|
|Años de un alumno|Lista|<sub>No se sabe cuántos años va a tardar.|<sub>Array de 4: no vale para quien tarda más.|<sub>Para llegar a un año hay que recorrer desde el primero.|
|Matrículas de un año|Lista|<sub>Cada año coge un número distinto de asignaturas.|<sub>Array de 5 por semestre: no vale para quien repite o va a tiempo parcial.|<sub>Buscar una matrícula es recorrer la lista.|
|Asignaturas convalidadas|Lista|<sub>Puede tener ninguna o muchas.|<sub>Marcarlas en el plan: el plan es de todos y no se puede tocar por un alumno.|<sub>Hay que recorrerla para saber si una está convalidada.|

## Pasarlo a cualquier lenguaje

En los diagramas no hay tipos de ningún lenguaje (`texto`, `entero`, `decimal`) y las estructuras son las de clase hechas con nodos, así que se puede programar en cualquiera:

|En el modelo|Java|Python|C|
|-|-|-|-|
|`texto`|`String`|`str`|`char[]`|
|`entero`|`int`|`int`|`int`|
|`decimal`|`double`|`float`|`double`|
|Una caja (Grado, Curso…)|clase|clase|`struct`|
|Hijos de una caja|array|lista de tamaño fijo|array|
|Lista|clase propia con `Nodo`|clase propia con `Nodo`|`struct` con puntero `siguiente`|
|"Apunta a una asignatura del plan"|referencia|referencia|puntero|

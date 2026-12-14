# Proceso: cómo se hizo este modelo

[← Volver al modelo](README.md)

Hice este modelo trabajando con un asistente de IA (**Claude**, en Claude Code). El asistente analizaba, proponía y dibujaba; yo revisaba, corregía y decidía. Aquí dejo el registro de cómo fue: qué pedí, cómo se trabajó y qué decidí en cada momento.

## 1. Qué pedí

Empecé con este mensaje (transcrito con la ortografía corregida):

> Hola, Claude. Necesito que nos pongas en modo plan, porque vamos a hacer juntos un modelado.
>
> En ese modo plan vamos a hacer, poco a poco, el modelado de Ingeniería Informática. Saqué apuntes muy feos, pero los entenderás poco a poco. Primero, este es el repo de mi profesor: https://github.com/mmasias/26-27-eda1. Quiero que mires cómo modela él: no quiere ver código, quiere ver **un modelo**, con diagramas de PlantUML o los diagramas que él hace. Analízalo muy bien. Él quiere un trabajo exquisito, así que debes ayudarme. Quiero que en el modelo del alumno crees el mío, el de Luis Felipe Hoyos Vega, y que pongas el caso de que suspendí Matemática I y Estadística.

Junto con el mensaje adjunté mi expediente académico, el plan de estudios de la universidad y mis apuntes de clase:

> Ingeniería Informática tiene 4 nodos de tipo curso. Cada curso tiene semestres, y los semestres contienen asignaturas: cada semestre tiene 5 asignaturas. Es decir: 4 nodos curso, 2 nodos semestre por curso y 5 nodos asignatura por semestre. Cada asignatura tendrá el nombre, el profesor y los créditos. El nodo padre es el grado; los primeros hijos son los cursos; los cursos tienen nodos de tipo semestre, y los semestres tienen 5 asignaturas. Hay que hacer el árbol de Informática y el de un alumno, ya que un alumno puede repetir asignaturas.

## 2. Cómo se trabajó

<div align=center>

|Paso|Qué se hizo|
|-|-|
|**1. Primero, entender el grado**|Antes de dibujar nada, el asistente analizó la página del grado en la web de la universidad: el plan de estudios por cursos y semestres, las optativas y la **guía docente 2026-2027** de cada asignatura, de donde salieron el código y el profesorado. Con eso escribimos un plan, y lo aprobé antes de empezar|
|**2. Después, mis datos**|Las notas salieron de mi expediente. Al cruzarlas con el plan aparecieron los casos que el modelo tenía que resolver: asignaturas repetidas y asignaturas de cursos distintos en el mismo año|
|**3. Por bloques**|Primero el árbol del grado, después el mío y al final la tabla y el README. Al terminar cada bloque parábamos y yo lo revisaba antes de seguir|
|**4. Comprobar**|Los números del modelo (74 nodos en el grado, 43 en el mío, 5 convocatorias de Matemática I, 78 créditos aprobados) se comprobaron contando a partir de los datos. Cada diagrama se revisó dibujado. Las herramientas que se usaron para comprobar no forman parte de la entrega: aquí solo hay modelo|

</div>

## 3. Qué fui decidiendo

En orden, desde el principio hasta la entrega:

<div align=center>

|#|Qué pasó|Qué decidí|
|:-:|-|-|
|1|El asistente preguntó cómo representar las optativas|Que cada optativa sea un **nodo con hijos**, sus 5 opciones. Así mi convocatoria de Lab. Nuevas Tendencias I tiene un nodo al que apuntar|
|2|Revisé el árbol del grado y le pedí que lo ordenara mejor|Los diagramas quedaron en carpetas por tema: `tipos/`, `grado/` y `alumno/`|
|3|El modelo decía que en la Extraordinaria de 2024-2025 no me presenté a Matemática I|Lo corregí: **sí me presenté y saqué un 2.0**. En los apuntes faltaba la nota y el asistente la había rellenado con un supuesto|
|4|Pregunté si no era mejor un solo diagrama con todo|Mantener un diagrama completo de cada árbol, porque uno solo con los dos árboles (117 nodos) no se podría leer|
|5|El texto me parecía demasiado técnico|Reescribirlo con frases cortas y tablas, al estilo de los documentos del profesor|
|6|Vi que en el árbol completo del grado faltaban los profesores|Que el árbol completo muestre **código, créditos y profesorado** de cada asignatura, como decían mis apuntes|
|7|Pregunté si las convocatorias de examen no deberían estar en el árbol del grado|Que no: una convocatoria es *mi* intento, no parte del plan. Va en mi árbol y apunta a la asignatura del grado|
|8|Pregunté si hacía falta un diagrama de clases|Dejar **uno solo**, el que resume los tipos de nodo, y añadir una tabla que diga qué guarda cada nodo y quiénes son sus hijos, como se define un nodo en clase|
|9|Recordé que el profesor prefiere un modelo pequeño y defendible|Reducir de 11 diagramas a **6**. Quité los que repetían lo que ya mostraban otros|

</div>

## 4. Qué aprendí

- **La IA no sustituye las decisiones.** El asistente analizó, organizó y dibujó bien, pero se inventó un dato que faltaba (el *no presentado*). Me di cuenta yo, porque soy quien conoce mi expediente. Los datos tiene que revisarlos quien los conoce.
- **Primero entender, después dibujar.** Estudiar el plan real antes de empezar mostró las excepciones (un semestre con 6 asignaturas, un TFG de 12 créditos, las optativas) y evitó rehacer el trabajo.
- **Todo dato tiene fuente.** Cada asignatura sale de su guía docente y cada nota de mi expediente, así que todo se puede comprobar.
- **Más no es mejor.** El modelo mejoró al quitar diagramas: con menos, se entiende antes y se defiende mejor.

# Proceso: cómo dirigí este modelo

[← Volver al modelo](README.md)

Hice este modelo con un asistente de IA (**Claude**, en Claude Code). El reparto fue claro: **yo decidía y la IA ejecutaba**. La IA buscaba datos, proponía opciones y dibujaba los diagramas. Yo marcaba el rumbo, revisaba cada parte y corregía lo que estaba mal.

## 1. Cómo empecé: el encargo

No le pedí "hazme el trabajo". Le di un encargo con las reglas del juego (transcrito con la ortografía corregida):

> Hola, Claude. Necesito que nos pongas en modo plan, porque vamos a hacer juntos un modelado.
>
> En ese modo plan vamos a hacer, poco a poco, el modelado de Ingeniería Informática. Saqué apuntes muy feos, pero los entenderás poco a poco. Primero, este es el repo de mi profesor: https://github.com/mmasias/26-27-eda1. Quiero que mires cómo modela él: no quiere ver código, quiere ver **un modelo**, con diagramas de PlantUML o los diagramas que él hace. Analízalo muy bien. Él quiere un trabajo exquisito, así que debes ayudarme. Quiero que en el modelo del alumno crees el mío, el de Luis Felipe Hoyos Vega, y que pongas el caso de que suspendí Matemática I y Estadística.

Con el encargo le di el material de partida: mi expediente, el enlace a la página del grado con el plan de estudios y mis apuntes de clase:

> Ingeniería Informática tiene 4 nodos de tipo curso. Cada curso tiene semestres, y los semestres contienen asignaturas: cada semestre tiene 5 asignaturas. Es decir: 4 nodos curso, 2 nodos semestre por curso y 5 nodos asignatura por semestre. Cada asignatura tendrá el nombre, el profesor y los créditos. El nodo padre es el grado; los primeros hijos son los cursos; los cursos tienen nodos de tipo semestre, y los semestres tienen 5 asignaturas. Hay que hacer el árbol de Informática y el de un alumno, ya que un alumno puede repetir asignaturas.

Con eso fijé tres reglas desde el principio:

1. **Primero un plan, después el trabajo.** Nada de dibujar sin que yo aprobara antes el plan.
2. **Poco a poco.** Por bloques, y parando al final de cada uno para que yo lo revisara.
3. **Un modelo, no código.** Es lo que pide el profesor.

## 2. Cómo se trabajó

<div align=center>

|Paso|Qué hizo la IA|Qué hice yo|
|-|-|-|
|**1. Plan**|Analizó la página del grado (plan de estudios, optativas y la guía docente de cada asignatura) y propuso un plan|Lo revisé, elegí entre las opciones que planteaba y lo aprobé|
|**2. Árbol del grado**|Lo dibujó con los datos de las guías docentes|Lo revisé y pedí cambios|
|**3. Mi árbol**|Lo dibujó con mis notas|Lo revisé, encontré un error y lo corregí|
|**4. Documentación**|Escribió la tabla de modelado y el README|Pedí que lo simplificara y lo reduje|
|**5. Entrega**|Preparó la rama|Decidí con qué nombre firmar y abro yo el pull request|

</div>

## 3. Las decisiones que tomé

<div align=center>

|#|La IA planteó...|Yo decidí...|
|:-:|-|-|
|1|Varias formas de representar las optativas|Que cada optativa sea un **nodo con hijos**, sus 5 opciones. Así mi Lab. Nuevas Tendencias I tiene un nodo al que apuntar|
|2|Los diagramas del grado en una sola carpeta|Que los **ordenara mejor**: carpetas por tema, `tipos/`, `grado/` y `alumno/`|
|3|Varios diagramas separados|Le pregunté si no era mejor uno solo. Me lo justificó (con los dos árboles juntos serían 117 nodos) y **decidí mantener un diagrama completo de cada árbol**|
|4|Las convocatorias de examen solo en mi árbol|Le pregunté si no deberían estar en el árbol del grado. Con su explicación lo tuve claro y **decidí dejarlas en mi árbol**: una convocatoria es mi intento, no parte del plan|
|5|Un diagrama de clases|**Dejar uno solo**, el que resume los tipos de nodo, más una tabla de qué guarda cada nodo, como se define en clase|
|6|11 diagramas|**Reducirlo a 6.** El profesor prefiere un modelo pequeño y defendible|

</div>

## 4. Los errores de la IA que corregí

La IA se equivocó. Estos son los fallos que detecté y cómo los corregí:

<div align=center>

|#|El error de la IA|Cómo lo detecté y lo corregí|
|:-:|-|-|
|1|**Se inventó un dato.** En mis apuntes faltaba la nota de Matemática I en la Extraordinaria de 2024-2025, y la IA la rellenó como *no presentado*|Lo vi al revisar mi árbol: **yo sí me presenté y saqué un 2.0**. Le pasé la nota real y la corrigió en todos los diagramas|
|2|**El árbol completo del grado no tenía profesores**, aunque mis apuntes decían que cada asignatura tiene nombre, profesor y créditos|Lo comparé con mis apuntes y le pedí que el árbol completo mostrara **código, créditos y profesorado** de cada asignatura|
|3|**Escribía demasiado técnico**, con frases largas que no se parecían a cómo escribe el profesor ni a cómo lo explicaría yo|Le pedí un lenguaje más sencillo. Reescribió todo con frases cortas y tablas|
|4|**Hizo demasiado**: 11 diagramas y un anexo, más de lo necesario para defenderlo|Le pedí reducirlo. Quedaron 6 diagramas que sé explicar uno por uno|

</div>

## 5. Qué aprendí

- **La IA trabaja rápido, pero no conoce mis datos.** Cuando le faltó una nota, se la inventó. Revisar los datos es trabajo de quien los conoce.
- **Hay que darle reglas.** Pedirle un plan primero y revisar por bloques me permitió corregir a tiempo, sin rehacer todo al final.
- **Hay que comparar con la fuente.** El fallo de los profesores lo encontré comparando con mis apuntes.
- **Más no es mejor.** La IA tiende a hacer de más. Recortar fue decisión mía, y el modelo mejoró.

# El grado y el alumno: dos árboles

> **Luis Felipe Hoyos Vega** · EDA I · 2026-2027

Un modelo, sin código. Las decisiones, con lo que se descartó y por qué, están en la [tabla de modelado](tablaDeModelado.md). Cómo se hizo, con el prompt usado con la IA, está en el [proceso](proceso.md).

## ¿Por qué dos árboles?

Porque el plan y el alumno no son lo mismo.

<div align=center>

||Plan de estudios|Alumno|
|-|-|-|
|**Dice**|Qué asignaturas hay|Qué hizo el alumno y cuándo|
|**Se ordena por**|Curso y semestre|Año y periodo|
|**Es**|Igual para todos|Distinto para cada uno|
|**Cambia**|No|Crece cada periodo|

</div>

Se ve claro cuando el alumno **repite**. Matemática I está **una vez** en el plan y **cinco veces** en el alumno: 0.5 → 2.0 → 3.7 → 3.0 → en curso. Estadística, tres: 1.5 → 4.3 → en curso.

## Los nodos

<div align=center>

|![](images/tipos/tiposDeNodo.svg)
|:-:
|[Código fuente en PlantUML](modelosUML/tipos/tiposDeNodo.puml)

</div>

Cada nodo guarda un **elemento** (sus datos) y las **referencias a sus hijos**:

<div align=center>

|Nodo|Elemento|Hijos|Otras referencias|
|-|-|-|-|
|Grado|nombre, universidad|lista de 4 Cursos||
|Curso|número|lista de 2 Semestres||
|Semestre|número|lista de 5 o 6 Asignaturas u Optativas||
|Optativa|créditos|lista de 5 Asignaturas (las opciones)||
|Asignatura|código, créditos, profesorado|*ninguno: es hoja*||
|Alumno|nombre, ingreso|lista de Años|→ Grado|
|Año|nombre (2024-2025...)|lista de Periodos||
|Periodo|Semestre 1, Semestre 2 o Extraordinaria|lista de Convocatorias||
|Convocatoria|grupo, nota, estado|*ninguno: es hoja*|→ **Asignatura**|

</div>

La última columna es la clave: la convocatoria **no copia** la asignatura, **apunta** a ella.

## El árbol del grado

<div align=center>

|![](images/grado/gradoEsqueleto.svg)
|:-:
|Grado → 4 cursos → 8 semestres · [Código fuente en PlantUML](modelosUML/grado/gradoEsqueleto.puml)

</div>

<div align=center>

|![](images/grado/gradoCompleto.svg)
|:-:
|Completo: 74 nodos · [Código fuente en PlantUML](modelosUML/grado/gradoCompleto.puml)

</div>

- Cada asignatura tiene **código, créditos y profesorado**, sacados de su [guía docente](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-grado-en-ingenieria-informatica-experto-universitario-en-ciberseguridad).
- 5 asignaturas por semestre... **casi siempre**: 4.º S1 tiene **6**, y el TFG vale **12** créditos.
- Las **optativas** son nodos con 5 hijos: las opciones entre las que se elige.

## El árbol del alumno

<div align=center>

|![](images/alumno/alumnoCompleto.svg)
|:-:
|43 nodos · [Código fuente en PlantUML](modelosUML/alumno/alumnoCompleto.puml)

</div>

- Se ordena por **tiempo**, no por curso.
- **Verde** aprobada · **rojo** suspensa · **amarillo** en curso · **gris** matriculada.
- No sigue el plan: el ingreso fue en **febrero**, y en 2026-2027 hay asignaturas de **1.º, 2.º y 3.º** a la vez.

## Repetir

Cada intento es una **hoja nueva** en el árbol del alumno. Todas apuntan al **mismo** nodo del grado.

<div align=center>

|![](images/alumno/referenciasMatematicaI.svg)|![](images/alumno/referenciasEstadistica.svg)|
|:-:|:-:|
|[Código fuente en PlantUML](modelosUML/alumno/referenciasMatematicaI.puml)|[Código fuente en PlantUML](modelosUML/alumno/referenciasEstadistica.puml)|

</div>

## Preguntas que responde el modelo

<div align=center>

|Pregunta|Cómo se responde|Respuesta|
|-|-|-|
|¿Qué cursé en 2025-2026?|Se mira solo el subárbol de `2025-2026`|14 convocatorias|
|¿Cuántas veces me matriculé de Matemática I?|Se recorren las hojas del alumno y se cuentan las que apuntan a ella|5|
|¿Cuántos créditos llevo?|Se recorren las hojas aprobadas y se suman los créditos de la asignatura a la que apuntan|13 asignaturas · 78 ECTS|
|¿Qué me falta de 1.º y 2.º?|Se recorren **los dos árboles**: las asignaturas del grado menos las aprobadas del alumno|Mate I, Estadística, EDA I, Mate Numérica, Lenguajes, Sistemas Operativos, EDA II|

</div>

## Supuestos y limitaciones

- El **profesorado** es el de las guías 2026-2027. En años anteriores pudo ser otro.
- **Ciberinteligencia** y **Desarrollo y Seguridad del Software** no tienen guía publicada: profesorado *por asignar*.
- No se modelan **prerrequisitos**, convalidaciones ni la matrícula de honor.

> ***2Think:***
> Si se añadieran prerrequisitos ("Mate I antes que Mate II"), habría flechas entre ramas distintas del árbol. ¿Seguiría siendo un árbol, o pasaría a ser un grafo?
> El expediente da una pista: Mate II está aprobada y Mate I no.

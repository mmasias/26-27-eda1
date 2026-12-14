# Reto 007 - Árbol del Grado en Ingeniería Informática

## 1. Introducción

En este reto he representado el Grado en Ingeniería Informática mediante un árbol general. El objetivo es organizar las asignaturas de la carrera de forma que se pueda identificar fácilmente a qué curso y semestre pertenece cada una.

Para ello, he utilizado la siguiente estructura:

**Grado → Curso → Semestre → Asignatura**

El árbol está realizado con PlantUML e incluye los cuatro cursos del grado.

## 2. Estructura del árbol

He elegido un árbol general porque cada elemento puede tener varios hijos. Por ejemplo, cada curso tiene dos semestres y cada semestre contiene varias asignaturas.

La estructura está organizada en cuatro niveles:

- **Raíz:** Grado en Ingeniería Informática.
- **Primer nivel:** los cuatro cursos.
- **Segundo nivel:** los semestres.
- **Tercer nivel:** las asignaturas.

También he añadido las asignaturas optativas de tercero y cuarto para representar las diferentes opciones disponibles.

No he utilizado un árbol binario porque cada semestre tiene más de dos asignaturas.

## 3. Representación del grado

He creado el archivo `arbol-grado.puml`, donde aparecen las asignaturas de los cuatro cursos, organizadas por semestres.

Las asignaturas obligatorias aparecen directamente dentro de cada semestre, mientras que las optativas están agrupadas para diferenciarlas.

![Árbol del Grado en Ingeniería Informática](arbol-grado.png)

## 4. Uso de inteligencia artificial

Para desarrollar el árbol he utilizado ChatGPT, explicándole que quería representar el Grado en Ingeniería Informática siguiendo una estructura jerárquica.

La IA me ayudó a organizar los distintos niveles, completar el árbol con las asignaturas y generar el código de PlantUML.

También me propuso añadir las diferentes asignaturas optativas para que la representación fuera más completa.

## 5. Comparación de propuestas

Mi planteamiento inicial consistía en representar el grado, los cursos, los semestres y las asignaturas.

La propuesta de ChatGPT mantenía esa misma estructura, pero añadía una separación para las optativas, de manera que fuera más fácil distinguirlas de las asignaturas obligatorias.

Finalmente, he utilizado esa propuesta porque mantiene la organización principal y permite representar mejor las opciones que ofrece el grado.

## 6. Posibles mejoras

En el futuro podría crear otro árbol para representar el expediente académico de un estudiante, incluyendo las asignaturas aprobadas, suspensas y pendientes.

También podría añadir información sobre los créditos ECTS de cada asignatura.

## 7. Conclusión

Este reto me ha servido para comprender mejor cómo funcionan los árboles generales y cómo pueden utilizarse para organizar información.

Además, he aprendido a representar una estructura jerárquica mediante PlantUML y a utilizar la inteligencia artificial como apoyo para desarrollar y mejorar el modelo.

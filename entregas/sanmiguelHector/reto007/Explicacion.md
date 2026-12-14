# Memoria del Reto 007: Modelado del Plan de Estudios con PlantUML

## 1. Introducción
El objetivo de esta entrega es representar de forma estructurada y visual el plan de estudios del **Grado en Ingeniería Informática (240 ECTS)** mediante diagramas jerárquicos en **PlantUML**, comparando la estructura estándar oficial frente a mi itinerario académico personalizado actual.

---

## 2. Plan de Estudios Estándar (`ArbolEstandarGII.puml`)
El primer diagrama recoge la estructura completa de la titulación desplegada horizontalmente (`left to right direction`), organizada en cuatro niveles jerárquicos:
1. **Titulación:** Nodo raíz con el total de créditos (240 ECTS).
2. **Cursos:** Desglose de Primero a Cuarto (60 ECTS por curso).
3. **Semestres:** División de cada curso en Semestre 1 y Semestre 2 (30 ECTS cada uno).
4. **Asignaturas y Optativas:** Detalle de las materias obligatorias con su carga lectiva y el listado de optativas disponibles a partir de tercer curso.

![Diagrama del Plan de Estudios Estándar](./ArbolEstandarGII.puml)

---

## 3. Itinerario Académico Personalizado (`sanmiguelHector.puml`)
El segundo diagrama adapta el árbol anterior a mi situación académica actual en el primer cuatrimestre de segundo curso, utilizando un código de colores para identificar el estado de cada asignatura:

* **Verde (`#LightGreen`) — Superadas / Convalidadas:** Incluye todo el **Curso Primero** completado (con *Matemática I* y *Matemática II* convalidadas), las asignaturas de inglés (*Inglés II*, *Inglés III* e *Inglés IV* convalidadas) y las materias ya aprobadas de segundo curso (*Lenguajes de Programación* y *Sistemas Operativos*).
* **Amarillo (`#Khaki`) — Cursando actualmente:** Corresponde a la carga lectiva del presente cuatrimestre: las cinco asignaturas del **Semestre 1 de Curso Segundo** (*Redes de Ordenadores*, *Estadística*, *Bases de Datos I*, *Estructuras de Datos y Algoritmos I* y *Matemática Numérica*) más *Sistemas Distribuidos y Programación en Paralelo* de tercer curso.
* **Azul claro (`#LightBlue`) — Planificadas próximamente:** Asignaturas seleccionadas para cursar en el próximo segundo cuatrimestre (*Ingeniería de Software II* y *Seguridad Informática y Criptografía*).
* **Blanco — Pendientes:** Resto de asignaturas obligatorias, optativas, *Practicum* y *Trabajo de Fin de Grado* aún por cursar.

![Diagrama del Itinerario Personalizado](./sanmiguelHector.puml)

---

## 4. Resumen Cuantitativo de Créditos (ECTS)

| Estado Académico | Color en Diagrama | Créditos (ECTS) | Porcentaje |
| :--- | :--- | :---: | :---: |
| **Superadas / Convalidadas** | Verde (`#LightGreen`) | 90 | 37,5 % |
| **Cursando actualmente** | Amarillo (`#Khaki`) | 36 | 15,0 % |
| **Planificadas (próximo S2)** | Azul (`#LightBlue`) | 12 | 5,0 % |
| **Pendientes** | Blanco | 102 | 42,5 % |
| **TOTAL GRADO** | — | **240** | **100 %** |
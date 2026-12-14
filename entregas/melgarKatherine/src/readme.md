
# Grado de Ingeniería Informática

## Descripción

Proyecto de modelado de estructuras de datos aplicado al Grado de Ingeniería Informática y a la trayectoria académica de sus estudiantes.

Se utilizan árboles y grafos para representar el plan de estudios, las matrículas, las asignaturas y las convocatorias de los alumnos.

## Diagramas del proyecto

### 1. Árbol del grado

Representa la estructura oficial del grado mediante cuatro niveles:

**Grado → Curso → Semestre → Asignatura**

[Consultar árbol del grado](src/01-arbol-grado.puml)

### 2. Árbol del alumno

Representa la trayectoria académica individual de cada estudiante:

**Alumno → Curso → Semestre → Asignatura → Convocatorias**

[Consultar árbol del alumno](src/02-arbol-alumno.puml)

### 3. Grafo de relaciones

Representa la conexión entre el plan de estudios oficial y las matrículas de los alumnos.

[Consultar grafo de relaciones](src/03-relacion-grafo.puml)

## Reglas del modelo

| Elemento | Restricción |
|---|---|
| Grado | 4 cursos |
| Curso | 2 semestres |
| Semestre | Mínimo 1 asignatura |
| Semestre | Máximo 8 asignaturas |
| Asignatura | Puede repetirse |
| Convocatorias | Se registran individualmente |
| Suspensos | Hasta 3 antes de requerir revisión |
| Incorporación | Septiembre o febrero |

## Estructuras de datos utilizadas

- **Árboles:** organización jerárquica del grado y de los alumnos.
- **Listas:** almacenamiento de las asignaturas de cada semestre.
- **Pilas:** historial de operaciones de matrícula y posibilidad de deshacer cambios.
- **Colas:** gestión de solicitudes de matrícula pendientes.
- **Grafos:** relaciones entre asignaturas oficiales y matrículas de estudiantes.

## Curso académico

2026-2027

**Tecnología:** Markdown y Mermaid.

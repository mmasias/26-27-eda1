<img width="682" height="782" alt="diagrama" src="https://github.com/user-attachments/assets/8971dd66-9a6b-4a87-a15c-2c8fbc1e23c3" />
# Grado de Ingeniería Informática

## 1. Introducción

El grado dura **4 años**. Cada año se divide en **2 semestres** y cada semestre tiene **5 asignaturas**.

## 2. Estructura del grado

| Curso | Semestres | Asignaturas por semestre | Total del curso | Optativas | Acumulado |
|:---:|:---:|:---:|:---:|:---:|:---:|
| 1.º | 1 y 2 | 5 | 10 | 0 | 10 |
| 2.º | 3 y 4 | 5 | 10 | 0 | 20 |
| 3.º | 5 y 6 | 5 | 10 | 1 | 30 |
| 4.º | 7 y 8 | 5 | 10 | 1 | 40 |

## 3. Clases del modelo

| Clase | Representa | Atributos principales |
|---|---|---|
| Grado | La titulación completa | nombre, duracionAnios |
| Curso | Cada año académico | numero, maxMatricula |
| Semestre | Cada mitad del curso | numero, numAsignaturas |
| Asignatura | Una materia del plan | codigo, nombre, creditos |
| Obligatoria | Asignatura que cursan todos | Los de Asignatura |
| Optativa | Asignatura a elegir | curso |
| Alumno | El estudiante | nombre, cursoActual |
| Matricula | Inscripción en una asignatura | anioAcademico, convocatoria, estado |

## 4. Relaciones entre clases

| Relación | Tipo | Multiplicidad | Significado |
|---|---|:---:|---|
| Grado y Curso | Composición | 1 a 4 | El grado tiene 4 cursos |
| Curso y Semestre | Composición | 1 a 2 | Cada curso tiene 2 semestres |
| Semestre y Asignatura | Composición | 1 a 5 | Cada semestre tiene 5 asignaturas |
| Asignatura y Obligatoria | Herencia | | Es un tipo de asignatura |
| Asignatura y Optativa | Herencia | | Es un tipo de asignatura |
| Alumno y Matricula | Asociación | 1 a 0..* | Un alumno acumula matrículas |
| Matricula y Asignatura | Asociación | 0..* a 1 | Cada matrícula es de una asignatura |
| Matricula y Estado | Dependencia | | La matrícula usa un estado |

## 5. Reglas de matrícula

| N.º | Regla |
|:---:|---|
| 1 | Cada curso consta de 10 asignaturas, 5 por semestre. |
| 2 | El máximo es de 15 asignaturas al año. |
| 3 | Las asignaturas recursadas cuentan dentro de ese máximo. |
| 4 | Recursar al año siguiente es decisión del alumno. |
| 5 | En 3.º y 4.º se elige una optativa, incluida en las 10 del curso. |

| Suspensas anteriores | Recursa | Nuevas | Total | ¿Permitido? |
|:---:|:---:|:---:|:---:|:---:|
| 0 | 0 | 10 | 10 | Sí |
| 3 | 3 | 10 | 13 | Sí |
| 6 | 5 | 10 | 15 | Sí, queda 1 pendiente |
| 6 | 6 | 10 | 16 | No |

## 6. Reglas de evaluación

| N.º | Regla |
|:---:|---|
| 1 | Cada asignatura se califica de 0 a 10. |
| 2 | Se aprueba con una nota de 5 o más. |
| 3 | Una asignatura aprobada no se vuelve a cursar. |
| 4 | Una asignatura suspensa queda pendiente hasta que se apruebe. |
| 5 | Para terminar el grado hay que aprobar las 40 asignaturas. |

| Nota | Calificación | Estado |
|:---:|---|---|
| 0 a 4,9 | Suspenso | SUSPENSA |
| 5 a 6,9 | Aprobado | APROBADA |
| 7 a 8,9 | Notable | APROBADA |
| 9 a 10 | Sobresaliente | APROBADA |

## 7. Estados de una matrícula

| Estado | Situación | Consecuencia |
|---|---|---|
| CURSANDO | El semestre está en marcha | Pendiente de nota |
| APROBADA | Asignatura superada | No se repite |
| SUSPENSA | Asignatura no superada | Se puede recursar |
| NO_RECURSADA | No se repite al año siguiente | Queda pendiente |

## 8. Conclusión

El modelo separa la **estructura fija** del grado (cursos, semestres y asignaturas) del **recorrido de cada alumno** (matrículas y estados).

<img width="844" height="814" alt="diagrama" src="https://github.com/user-attachments/assets/f882bb6c-664f-4641-bd6b-e78d3d145702" />


## Estructura de la carrera

| Nivel | Cantidad | Total |
|---|---|---|
| Carrera | 1 | 1 |
| Cursos por carrera | 4 | 4 |
| Semestres por curso | 2 | 8 |
| Asignaturas por semestre | 5 | 40 |

Cada curso tiene 10 asignaturas (2 semestres × 5).

## Reglas de matrícula

| Regla | Valor |
|---|---|
| Máximo de asignaturas por alumno y año | 15 |
| Máximo de asignaturas por semestre | 7 u 8 (7 + 8 = 15) |
| Máximo de repetidas por año | 5 (las 10 del curso + hasta 5 repetidas) |

## Reglas de evaluación

| Condición | Resultado |
|---|---|
| Nota del examen final menor que 4 | Suspenso automático, aunque la evaluación continua sea alta |
| Nota final menor que 5 | Suspenso |
| Nota final de 5 o más y examen final de 4 o más | Aprobado |

`notaFinal` es un atributo derivado de `notaContinua` y `notaExamenFinal`. La ponderación depende de la universidad (por ejemplo, 40 % continua y 60 % examen).

## Repetición de asignaturas

- Un suspenso del año *n* convierte la asignatura en repetida en el año *n+1*.
- La repetida cuenta dentro del límite de 15 por año y de las 5 repetidas.
- Cada nuevo intento crea una `Matricula` con `intento` + 1.
- El alumno puede seguir con el resto de asignaturas de su curso mientras repite las suspensas; depende de cada alumno.

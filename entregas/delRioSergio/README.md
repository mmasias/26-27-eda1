# Modelado UML – Grado en Ingeniería Informática

## 1. Modelo del grado

![Modelo del grado](img/modelo_grado.png)

**Clases:**

- **Grado**: el grado completo (240 créditos ECTS).
- **Curso**: cada uno de los 4 cursos del grado.
- **Semestre**: cada curso tiene 2 semestres de 30 créditos.
- **Asignatura**: las asignaturas que ofrece cada semestre. El atributo `esOptativa` indica si es optativa (`true`) u obligatoria (`false`).

**Relaciones:**

| Relación | Tipo | Multiplicidad |
|---|---|---|
| Grado – Curso | Composición | 1 grado tiene 4 cursos |
| Curso – Semestre | Composición | 1 curso tiene 2 semestres |
| Semestre – Asignatura | Composición | 1 semestre ofrece de 5 a 9 asignaturas (en 3º y 4º curso se suman las 5 optativas disponibles) |

**Árbol de objetos:** debajo del diagrama de clases aparece el grado completo como diagrama de objetos. El objeto `gii : Grado` tiene sus 4 cursos, cada curso sus 2 semestres, y cada semestre todas sus asignaturas con `nombre`, `creditos` y `esOptativa`. En total son 55 asignaturas: 35 obligatorias (contando el TFG, de 12 créditos) y 20 optativas (5 en cada semestre de 3º y 4º curso).

## 2. Modelo del alumno

![Modelo del alumno](img/modelo_alumno.png)

**Clases:**

- **Alumno**: el estudiante que cursa el grado (`nombre`).
- **Matricula**: la matrícula de un año académico (`cursoAcademico`, `totalCreditos`).
- **AsignaturaMatriculada**: cada asignatura que el alumno mete en una matrícula, con su `estado`.
- **EstadoAsignatura** (enumerado): `MATRICULADA`, `APROBADA`, `SUSPENDIDA`.
- **Grado, Curso, Semestre y Asignatura**: igual que en el modelo del grado.

**Relaciones:**

| Relación | Tipo | Multiplicidad |
|---|---|---|
| Alumno – Grado | Asociación | Cada alumno cursa 1 grado |
| Alumno – Matricula | Composición | 1 alumno realiza 1 o más matrículas (una por año académico) |
| Matricula – AsignaturaMatriculada | Composición | 1 matrícula contiene 1 o más asignaturas matriculadas |
| AsignaturaMatriculada – Asignatura | Asociación | Cada asignatura matriculada es de 1 asignatura del plan |
| AsignaturaMatriculada – EstadoAsignatura | Dependencia | El atributo `estado` es de tipo `EstadoAsignatura` |

**Reglas:**

- Se hace 1 matrícula por año académico, de 90 créditos como máximo (`totalCreditos <= 90`).
- Una matrícula puede mezclar asignaturas de distintos cursos.
- Una asignatura `SUSPENDIDA` se puede volver a matricular otro año.
- Una asignatura `APROBADA` no se vuelve a matricular.
- En cada semestre con optativas se aprueba 1 de las 5 (`esOptativa = true`).
- Para terminar el grado hay que tener 240 créditos `APROBADOS`.

**Árbol de objetos:** representa a un alumno en general, no un historial concreto. `sergio : Alumno` cursa `gii : Grado` (con el árbol completo de cursos, semestres y asignaturas) y realiza una matrícula de ejemplo, `mat : Matricula` (2026-2027). Esa matrícula contiene 3 asignaturas matriculadas, una con cada estado:

- `am1`: Matemática I, `APROBADA`.
- `am2`: Programación I, `SUSPENDIDA`. Se puede volver a matricular otro año.
- `am3`: Redes de Ordenadores (2º curso), `MATRICULADA`. Muestra que se pueden mezclar cursos.

Una nota indica que Sergio puede tener tantas matrículas como necesite.

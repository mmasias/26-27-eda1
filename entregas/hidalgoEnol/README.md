# Diagrama de clases UML del Grado en Ingeniería Informática

## 1. Introducción

En este documento se presenta un diagrama de clases UML que modela el Grado en Ingeniería Informática en su conjunto: cómo está organizado el plan de estudios, quién imparte cada asignatura y cómo avanza un alumno a lo largo de la carrera, incluido lo que ocurre cuando suspende asignaturas.

El modelo parte de estas reglas del grado:

- La carrera dura **4 años** y cada año tiene **2 semestres**.
- Cada semestre suma **30 créditos**, es decir, 240 créditos en total.
- Casi todas las asignaturas valen **6 créditos**. La excepción es el **Trabajo de Fin de Grado**, que vale 12.
- Cada asignatura la imparte **un profesor**.
- En **3º y 4º**, una asignatura de cada semestre es **optativa**: el alumno elige una entre cinco.
- Una asignatura suspendida se **repite el año siguiente, en el mismo semestre**.
- Un alumno puede matricularse como máximo de **15 asignaturas por año**.

  <img width="1167" height="996" alt="diagrama" src="https://github.com/user-attachments/assets/4e976d79-2a8e-4dbf-b8b6-556ac0b733e4" />


## 2. La estructura de la carrera

El diagrama empieza por la clase **Carrera**, que representa el grado. Guarda su nombre, su duración (4 años) y el número máximo de asignaturas por año (15).

La carrera se compone de **4 Cursos**, y cada curso se compone de **2 Semestres**. Estas relaciones son de **composición** (el rombo relleno): un curso no tiene sentido fuera de la carrera, y un semestre no existe fuera de su curso. Cada curso se identifica por su número (del 1 al 4) y cada semestre por el suyo (1 o 2).

Cada semestre **ofrece** un conjunto de **Asignaturas**. La multiplicidad es «4..*» por dos motivos:

- En el segundo semestre de 4º solo hay cuatro asignaturas, porque el TFG ocupa 12 créditos.
- En 3º y 4º, además de las obligatorias, el semestre ofrece cinco optativas.

Una restricción asociada al semestre resume la regla: **la suma de créditos cursados debe ser 30**. En 1º y 2º eso equivale a cinco obligatorias. En 3º y 4º, a las obligatorias más una optativa elegida.

## 3. Asignaturas obligatorias y optativas

**Asignatura** es una clase **abstracta**: nunca existe una asignatura "a secas", siempre es de un tipo concreto. Guarda los datos comunes a todas, que son el código, el nombre y los créditos (6 o 12).

De ella heredan dos clases, mediante **generalización** (el triángulo hueco):

- **AsignaturaObligatoria**: las que todo alumno debe cursar, como Programación I, Bases de Datos II o el Trabajo de Fin de Grado.
- **AsignaturaOptativa**: las que el alumno elige en 3º y 4º. Cada semestre de esos cursos ofrece cinco, y el alumno escoge una (Optativa I, II, III y IV). Por ejemplo, en el primer semestre de 3º se puede elegir entre Organización de Empresas, Investigación de Mercados, Teoría y Práctica de la Comunicación Visual, Contabilidad I y Laboratorio de Nuevas Tendencias en Tecnologías I.

Gracias a la herencia, el resto del modelo trata todas las asignaturas igual y solo distingue el tipo cuando hace falta.

## 4. Los profesores

La clase **Profesor** guarda el DNI, el nombre y el departamento de cada docente. Se relaciona con Asignatura mediante la asociación **imparte**:

- Cada asignatura la imparte **exactamente un** profesor.
- Un profesor puede impartir **una o varias** asignaturas.

Así, en un semestre normal de cinco asignaturas, el alumno tiene cinco profesores. El profesor también es quien califica al alumno, mediante la operación `calificar()`.

## 5. El alumno y la matrícula

La clase **Alumno** representa al estudiante, con su DNI, su nombre y el curso en el que se encuentra.

Cada año académico, el alumno **realiza** una **Matrícula**. Un alumno acumula varias a lo largo de la carrera (una por año), y cada matrícula pertenece a un solo alumno. La matrícula guarda el año académico (por ejemplo, 2026/27) y el curso principal en el que se matricula.

La matrícula **incluye** de **1 a 15** asignaturas matriculadas. Esta multiplicidad expresa directamente el límite de 15 asignaturas por año.

## 6. Cada intento: AsignaturaMatriculada

La clase **AsignaturaMatriculada** es la clave para modelar los suspensos. No representa la asignatura en sí, sino **un intento concreto de un alumno de aprobarla en un año concreto**. Guarda:

- El número de **intento** (1 la primera vez, 2 si se repite, etc.).
- La **nota final**.
- El **estado**, que toma uno de los valores de la enumeración **EstadoAsignatura**: MATRICULADA, APROBADA o SUSPENDIDA.
- El **semestre**, que es un atributo derivado (lo indica la barra `/`): se calcula a partir del semestre al que pertenece la asignatura.

Cada AsignaturaMatriculada hace referencia a una sola Asignatura del plan de estudios. Una misma asignatura puede aparecer en muchas matrículas: las de distintos alumnos y las de distintos intentos del mismo alumno.

## 7. Qué pasa cuando se suspende

Cuando una asignatura matriculada termina con estado **SUSPENDIDA** en el año N, ocurre lo siguiente:

1. Al año siguiente (N+1) se crea una **nueva AsignaturaMatriculada** dentro de la nueva matrícula del alumno.
2. Apunta a la **misma asignatura**, y como cada asignatura pertenece a un semestre fijo, se repite en el **mismo semestre**. Por ejemplo, si un alumno suspende Programación II (2º semestre de 1º), la repetirá en el 2º semestre del año siguiente.
3. Su número de **intento aumenta en uno**.

El registro del intento anterior no se borra, así que el modelo conserva todo el historial académico del alumno.

## 8. El límite de 15 asignaturas

Al hacer la matrícula de cada año se sigue este orden:

1. Primero se incluyen **todas las asignaturas suspensas pendientes**.
2. Con las plazas que quedan (15 menos las pendientes), el alumno se matricula de las asignaturas del **curso siguiente**.

Como un curso completo tiene 10 asignaturas, un alumno puede arrastrar hasta **5 suspensas** sin perder nada del curso nuevo. A partir de la sexta, alguna asignatura del curso siguiente **no cabe** y tendrá que cursarla más adelante.

**Ejemplo:** un alumno suspende 6 asignaturas de 1º. En su segundo año se matricula de esas 6 y solo le quedan 9 plazas para las 10 asignaturas de 2º, así que una de ellas pasa al año siguiente.

## 9. Conclusión

El diagrama recoge en un solo modelo tanto la **estructura fija** del grado (cursos, semestres, asignaturas, optativas y profesores) como la **evolución de cada alumno** (matrículas anuales, intentos, notas y suspensos). La separación entre *Asignatura* (lo que ofrece el plan) y *AsignaturaMatriculada* (lo que cursa un alumno en un año concreto) permite representar repeticiones, optativas elegidas y el límite de 15 asignaturas sin duplicar información.

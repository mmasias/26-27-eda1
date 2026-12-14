# Modelado del Grado en Ingeniería Informática y del Estudiante

## 1. Planteamiento: Dos modelos complementarios
Para modelar correctamente el problema se ha dividido el diseño en **dos estructuras independientes pero conectadas**:
* **Modelo 1 (Estático – El Grado):** Representa el plan de estudios oficial. Es una estructura fija que existe independientemente de los alumnos matriculados.
* **Modelo 2 (Dinámico – El Estudiante):** Representa el recorrido académico real de un alumno. A diferencia del plan de estudios, este recorrido es irregular: un estudiante puede matricularse de 1 o de 8 asignaturas en un mismo periodo, mezclar materias de distintos cursos o repetir una asignatura varias veces.

---

## 2. Modelo 1: El Grado (Árbol por Composición)
Se ha elegido un **Árbol** mediante relaciones de composición (`*--`) porque el plan de estudios sigue una jerarquía estricta:
`Grado` → `Curso` → `Semestre` → `Asignatura` / `BloqueOptativa`.

* **Carácter de la asignatura:** Que una materia sea Obligatoria, Optativa o Trabajo Fin de Grado no se modela como un tipo de relación distinta, sino como un atributo (`caracter`) propio de `Asignatura`, junto con sus `ects`, `codigo` y `nombre`.
* **Gestión de optativas:** En lugar de colgar las asignaturas optativas sueltas del semestre, se introduce el nodo `BloqueOptativa` con el atributo `materiasAElegir` (por ejemplo, `1`). De este nodo cuelgan las asignaturas opcionales disponibles, dejando definida la regla del plan de estudios sin acoplarla a ningún alumno.

---

## 3. Modelo 2: El Estudiante (Lista Dinámica)
Se ha elegido una **Lista Dinámica** (`ListaMatriculas`) para almacenar el historial académico del estudiante:

* **¿Por qué Lista y no Pila o Cola?** Las Pilas y Colas solo permiten acceder a los extremos y obligarían a extraer (y destruir) elementos para consultar materias cursadas anteriormente. Una lista dinámica permite recorrer, buscar y consultar el historial completo en cualquier momento sin perder datos, además de crecer sin límite fijo según el ritmo del alumno.
* **¿Por qué no replicar Curso y Semestre en el Estudiante?** Un alumno puede cursar asignaturas de 1º y 3º a la vez. En lugar de forzar una jerarquía rígida, cada matrícula guarda su propio `periodoAcademico` (ej. `"2026-1"`), evitando duplicar la estructura del Grado.

---

## 4. Conexión entre modelos: La clase puente `Matricula`
La nota y el estado de aprobación **no pueden vivir en `Asignatura`** (porque la asignatura es única en el Grado y compartida por todos los alumnos) ni directamente en `Estudiante` (porque tiene múltiples notas y posibles repeticiones).

Por ello, `Matricula` actúa como entidad puente:
* Guarda los datos propios de cada intento: `periodoAcademico`, `nota` y `estado`.
* Se conecta al árbol del Grado mediante una **asociación simple (`-->`)** hacia `Asignatura` (y `Estudiante --> Grado`). Así, si un alumno reprueba y repite una materia, simplemente se añade un nuevo objeto `Matricula` a su lista apuntando a la misma `Asignatura`, manteniendo intacto todo su historial.

---
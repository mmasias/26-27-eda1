# Fase 4: Modelo del Alumno e Instancia Real (`ESTUDIANTE M`)

## 1. Diagramas incluidos

- **`modelos/alumno-contrato.puml`**: Contrato estructural del modelo del Alumno (`Alumno`, `AnioAcademico`, `SemestreCursado`, `Matricula`, `Convocatoria`) y sus asociaciones hacia el modelo del Grado (`Grado` y `Asignatura`).
- **`modelos/alumno-instancia.puml`**: Instancia representativa del caso real de **`ESTUDIANTE M`** que ejercita todas las estructuras y casos límite definidos en la Fase 3.

## 2. Verificación de casos límite sobre `ESTUDIANTE M`

1. **Entrada a mitad de curso (Árbol dinámico `1..2`):** El nodo `2024-2025` cuelga únicamente `Semestre 2` (ingreso en febrero), combinando 3 asignaturas de `1º S1` y 2 de `1º S2`. A partir de `2025-2026` cuelga ambos semestres.
2. **Carga variable por semestre (Lista):** El expediente alterna semestres de **5** (`24/25 S2`), **6** (`25/26 S1` y `S2`) y **4** asignaturas (`26/27 S1` y `S2`).
3. **Ausencia de prerrequisitos y mezcla de 3 cursos:** En `25/26 S2` aprueba *Matemática II* (`7.4`) teniendo pendiente *Matemática I*, y en `26/27` cursa simultáneamente materias de **1º** (`GII-IYA001`, `GII-IYA009`), **2º** (`GII-IYA025`, `GII-CSJ038`, `GII-IYA027`, `GII-IYA004`, `GII-IYA026`) y **3º** (`GII-IDI004`).
4. **Convocatorias ordinaria y extraordinaria (Pila LIFO `0..2`):**
   - **Pila vacía (`[]`):** Matrículas actualmente en curso en `26/27` sin evaluación final registrada.
   - **Pila de 1 elemento:** Aprobadas en convocatoria ordinaria (ej. `GII-IYA023` con `8.8`).
   - **Pila de 2 elementos (recuperada en julio):** `GII-IYA007` (*Matemática Discreta*), base `Ord: 3.0 SUSPENSA` y cima `Ext: 5.0 APROBADA`.
   - **Pila de 2 elementos (suspensa):** `GII-IYA008` en `24/25` (`Ord: 1.2` → `Ext: 1.4`) o `GII-IYA009` en `25/26` (`Ord: 0.0` → `Ext: 3.0`).
5. **Repeticiones sobre nodos comunes (Grafo dirigido):**
   - **2ª matrícula:** `GII-IYA008` (*Lógica*, aprobada en `25/26`), `GII-IYA001` (*TEO*) y `GII-CSJ038` (*Estadística*).
   - **3ª matrícula:** `GII-IYA009` (*Matemática I*) recibe **3 referencias** desde `24/25 S2`, `25/26 S1` y `26/27 S1`, todas apuntando al mismo nodo del árbol del Grado sin duplicar datos.

## 3. Expediente completo instanciado (`ESTUDIANTE M`)

### Año Académico `2024-2025` *(Ingreso en febrero — solo Semestre 2)*

| Semestre cursado | Código | Asignatura | Ubicación en Grado | N.º Matrícula | Pila de Convocatorias (`Base → Cima`) | Estado resultante |
| :--- | :--- | :--- | :---: | :---: | :--- | :--- |
| **S2** | `GII-IYA003` | Programación I | 1º S1 | 1ª | `[Ord: 6.7]` | Aprobada |
| **S2** | `GII-IYA009` | Matemática I | 1º S1 | 1ª | `[Ord: 0.0 → Ext: 0.0]` | Suspensa |
| **S2** | `GII-IYA011` | Física | 1º S1 | 1ª | `[Ord: 7.5]` | Aprobada |
| **S2** | `GII-CSJ145` | Tecnologías de la Información y Comunicación | 1º S2 | 1ª | `[Ord: 5.9]` | Aprobada |
| **S2** | `GII-IYA008` | Lógica | 1º S2 | 1ª | `[Ord: 1.2 → Ext: 1.4]` | Suspensa |

### Año Académico `2025-2026` *(6 asignaturas en S1 + 6 asignaturas en S2)*

| Semestre cursado | Código | Asignatura | Ubicación en Grado | N.º Matrícula | Pila de Convocatorias (`Base → Cima`) | Estado resultante |
| :--- | :--- | :--- | :---: | :---: | :--- | :--- |
| **S1** | `GII-IYA001` | Tecnología y Estructura de Ordenadores | 1º S1 | 1ª | `[Ord: 2.5 → Ext: 2.5]` | Suspensa |
| **S1** | `GII-IYA058` | Introducción a la Gestión de Proyectos de Software | 1º S1 | 1ª | `[Ord: 6.0]` | Aprobada |
| **S1** | `GII-IYA009` | Matemática I | 1º S1 | **2ª** | `[Ord: 0.0 → Ext: 3.0]` | Suspensa |
| **S1** | `GII-IYA022` | Redes de Ordenadores | 2º S1 | 1ª | `[Ord: 7.0]` | Aprobada |
| **S1** | `GII-IYA023` | Bases de Datos I | 2º S1 | 1ª | `[Ord: 8.8]` | Aprobada |
| **S1** | `GII-CSJ038` | Estadística | 2º S1 | 1ª | `[Ord: 0.0 → Ext: 0.0]` | Suspensa |
| **S2** | `GII-IYA010` | Matemática II | 1º S2 | 1ª | `[Ord: 7.4]` | Aprobada |
| **S2** | `GII-IYA005` | Programación II | 1º S2 | 1ª | `[Ord: 7.0]` | Aprobada |
| **S2** | `GII-IYA007` | Matemática Discreta | 1º S2 | 1ª | `[Ord: 3.0 → Ext: 5.0]` | Aprobada (Jul) |
| **S2** | `GII-IYA008` | Lógica | 1º S2 | **2ª** | `[Ord: 5.5]` | Aprobada |
| **S2** | `GII-IYA024` | Bases de Datos II | 2º S2 | 1ª | `[Ord: 7.9]` | Aprobada |
| **S2** | `GII-IDI002` | Inglés II | 2º S2 | 1ª | `[Ord: 7.4]` | Aprobada |

### Año Académico `2026-2027` *(4 asignaturas en S1 + 4 asignaturas en S2 — en curso)*

| Semestre cursado | Código | Asignatura | Ubicación en Grado | N.º Matrícula | Pila de Convocatorias | Estado resultante |
| :--- | :--- | :--- | :---: | :---: | :--- | :--- |
| **S1** | `GII-IYA001` | Tecnología y Estructura de Ordenadores | 1º S1 | **2ª** | `[]` | En curso |
| **S1** | `GII-IYA009` | Matemática I | 1º S1 | **3ª** | `[]` | En curso |
| **S1** | `GII-IYA025` | Estructuras de Datos y Algoritmos I | 2º S1 | 1ª | `[]` | En curso |
| **S1** | `GII-CSJ038` | Estadística | 2º S1 | **2ª** | `[]` | En curso |
| **S2** | `GII-IDI004` | Inglés IV | 3º S2 | 1ª | `[]` | En curso |
| **S2** | `GII-IYA027` | Lenguajes de Programación | 2º S2 | 1ª | `[]` | En curso |
| **S2** | `GII-IYA004` | Sistemas Operativos | 2º S2 | 1ª | `[]` | En curso |
| **S2** | `GII-IYA026` | Estructuras de Datos y Algoritmos II | 2º S2 | 1ª | `[]` | En curso |
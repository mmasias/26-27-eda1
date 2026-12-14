# Fase 2: Modelo del Grado en Ingeniería Informática

## 1. Diagramas incluidos

- **`modelos/grado-contrato.puml`**: Define el contrato estructural del plan de estudios (`Grado`, `Curso`, `Semestre`, `BloqueOptativa`, `Asignatura` y `TipoAsignatura`) con sus cardinalidades.
- **`modelos/grado-malla.puml`**: Instancia representativa del árbol del Grado mostrando los tres patrones estructurales del plan:
  1. Semestre estándar (5 asignaturas obligatorias de 6 créditos).
  2. Semestre con bloque optativo (4 obligatorias + 1 `BloqueOptativa` con 5 opciones).
  3. Semestre final con excepción de créditos (`GII-TFGII` de 12 créditos + 2 obligatorias + 1 `BloqueOptativa`).

## 2. Verificación de reglas sobre la estructura

1. **Árbol estricto de 4 niveles principales:** Cada `Curso` pertenece a un único `Grado`, cada `Semestre` a un único `Curso` y cada `Asignatura` (o `BloqueOptativa`) cuelga de un único padre. No existen ciclos ni referencias cruzadas dentro del catálogo.
2. **Invariante de créditos por semestre:** Todos los semestres suman exactamente **30 créditos** (**240 créditos** en total):
   - En 1º y 2º curso: 5 asignaturas obligatorias de 6 créditos (`5 × 6 = 30`).
   - En 3º curso y 4º S1: 4 asignaturas obligatorias de 6 créditos + 1 `BloqueOptativa` de 6 créditos (`4 × 6 + 6 = 30`).
   - En 4º S2: 3 asignaturas obligatorias (`GII-TFGII` de 12 créditos + 2 de 6 créditos) + 1 `BloqueOptativa` de 6 créditos (`12 + 2 × 6 + 6 = 30`).
3. **Independencia entre nodos hoja:** Al no existir prerrequisitos bloqueantes entre asignaturas en el plan real, las hojas no contienen punteros entre sí, dejando libertad total para que el modelo del Alumno enlace asignaturas de distintos cursos o semestres simultáneamente.

## 3. Catálogo completo instanciado en el árbol del Grado

### Curso Primero (60 créditos)

| Semestre | Código | Asignatura | Créditos | Tipo |
| :--- | :--- | :--- | :---: | :--- |
| **S1** | `GII-IYA001` | Tecnología y Estructura de Ordenadores | 6 | Obligatoria |
| **S1** | `GII-IYA003` | Programación I | 6 | Obligatoria |
| **S1** | `GII-IYA009` | Matemática I | 6 | Obligatoria |
| **S1** | `GII-IYA011` | Física | 6 | Obligatoria |
| **S1** | `GII-IYA058` | Introducción a la Gestión de Proyectos de Software | 6 | Obligatoria |
| **S2** | `GII-IYA005` | Programación II | 6 | Obligatoria |
| **S2** | `GII-IYA007` | Matemática Discreta | 6 | Obligatoria |
| **S2** | `GII-IYA008` | Lógica | 6 | Obligatoria |
| **S2** | `GII-IYA010` | Matemática II | 6 | Obligatoria |
| **S2** | `GII-CSJ145` | Tecnologías de la Información y Comunicación | 6 | Obligatoria |

### Curso Segundo (60 créditos)

| Semestre | Código | Asignatura | Créditos | Tipo |
| :--- | :--- | :--- | :---: | :--- |
| **S1** | `GII-IYA022` | Redes de Ordenadores | 6 | Obligatoria |
| **S1** | `GII-IYA023` | Bases de Datos I | 6 | Obligatoria |
| **S1** | `GII-IYA025` | Estructuras de Datos y Algoritmos I | 6 | Obligatoria |
| **S1** | `GII-IYA028` | Matemática Numérica | 6 | Obligatoria |
| **S1** | `GII-CSJ038` | Estadística | 6 | Obligatoria |
| **S2** | `GII-IYA004` | Sistemas Operativos | 6 | Obligatoria |
| **S2** | `GII-IYA024` | Bases de Datos II | 6 | Obligatoria |
| **S2** | `GII-IYA026` | Estructuras de Datos y Algoritmos II | 6 | Obligatoria |
| **S2** | `GII-IYA027` | Lenguajes de Programación | 6 | Obligatoria |
| **S2** | `GII-IDI002` | Inglés II | 6 | Obligatoria |

### Curso Tercero (60 créditos)

| Semestre | Código | Asignatura / Bloque | Créditos | Tipo |
| :--- | :--- | :--- | :---: | :--- |
| **S1** | `GII-IYA038` | Ingeniería de Software I | 6 | Obligatoria |
| **S1** | `GII-IYA040` | Sistemas Distribuidos y Programación en Paralelo | 6 | Obligatoria |
| **S1** | `GII-IYA041` | Ética y Legislación Informática | 6 | Obligatoria |
| **S1** | `GII-IDI003` | Inglés III | 6 | Obligatoria |
| **S1** | — | **Bloque Optativa I** *(1 a elegir entre 5)* | 6 | Bloque Optativo |
| **S2** | `GII-IYA039` | Ingeniería de Software II | 6 | Obligatoria |
| **S2** | `GII-IYA042` | Dirección de Sistemas de Información | 6 | Obligatoria |
| **S2** | `GII-IYA043` | Seguridad Informática y Criptografía | 6 | Obligatoria |
| **S2** | `GII-IDI004` | Inglés IV | 6 | Obligatoria |
| **S2** | — | **Bloque Optativa II** *(1 a elegir entre 5)* | 6 | Bloque Optativo |

**Opciones dentro de los bloques de Tercero:**
- **Optativa I (S1):** `GII-IYA061` Laboratorio de Nuevas Tendencias en Tecnologías I (6 cr.), `GII-CSJ102` Investigación de Mercados (6 cr.), Organización de Empresas (6 cr.), Teoría y Práctica de la Comunicación Visual (6 cr.), Contabilidad I (6 cr.).
- **Optativa II (S2):** `GII-IYA062` Laboratorio de Nuevas Tendencias en Tecnologías II (6 cr.), `GII-CSJ007` Contabilidad II (6 cr.), `GII-CSJ079` Recursos Humanos (6 cr.), `GII-CSJ161` Sociedad de la Información y el Conocimiento (6 cr.), `GII-CSJ104` Marketing Estratégico y Operativo (6 cr.).

### Curso Cuarto (60 créditos)

| Semestre | Código | Asignatura / Bloque | Créditos | Tipo |
| :--- | :--- | :--- | :---: | :--- |
| **S1** | `GII-PRII01` | Prácticum | 6 | Obligatoria |
| **S1** | `GII-IYA049` | Programación Web I | 6 | Obligatoria |
| **S1** | `GII-IYA051` | Inteligencia Artificial | 6 | Obligatoria |
| **S1** | `GII-CSJ146` | Proyectos | 6 | Obligatoria |
| **S1** | — | **Bloque Optativa III** *(1 a elegir entre 5)* | 6 | Bloque Optativo |
| **S2** | `GII-TFGII` | Trabajo de Fin de Grado | 12 | Obligatoria |
| **S2** | `GII-IYA050` | Programación Web II | 6 | Obligatoria |
| **S2** | — | Economía de la Empresa y Emprendedores | 6 | Obligatoria |
| **S2** | — | **Bloque Optativa IV** *(1 a elegir entre 5)* | 6 | Bloque Optativo |

**Opciones dentro de los bloques de Cuarto:**
- **Optativa III (S1):** `GII-IYA063` Taller de Gestión de Proyectos de Software I (6 cr.), `GII-CSJ125` Animación Digital (6 cr.), `GII-IYA053` Automática y Control (6 cr.), Marketing Digital y Medios Interactivos (6 cr.), Matemáticas Financieras (6 cr.).
- **Optativa IV (S2):** `GII-IYA064` Taller de Gestión de Proyectos de Software II (6 cr.), Administración de la Producción y Logística (6 cr.), Comunicación Corporativa e Institucional (6 cr.), Creación de Productos Multimedia (6 cr.), Análisis de Estados Financieros (6 cr.).
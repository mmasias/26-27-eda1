# Reto 007 - Modelado de Estructuras de Datos

## 1. Diagrama del Grado

```mermaid
flowchart LR
    N_GRADO["Grado en Ingeniería Informática"] --> N_PLAN["Plan de Estudios (Arreglo [4])"]

    N_PLAN -->|cursos[0]| C1["1er Curso (Arreglo [2])"]
    N_PLAN -->|cursos[1]| C2["2º Curso (Arreglo [2])"]
    N_PLAN -->|cursos[2]| C3["3er Curso (Arreglo [2])"]
    N_PLAN -->|cursos[3]| C4["4º Curso (Arreglo [2])"]

    C1 -->|sem[0]| C1_S1["1º-S1"]
    C1 -->|sem[1]| C1_S2["1º-S2"]
    C1_S1 -->|lista| A11_1["Tec. y Est. Ordenadores"] --> A11_2["Programación I"] --> A11_3["Intro. Gestión Proy. SW"] --> A11_4["Matemática I"] --> A11_5["Física"]
    C1_S2 -->|lista| A12_1["Matemática II"] --> A12_2["Programación II"] --> A12_3["TIC"] --> A12_4["Matemática Discreta"] --> A12_5["Lógica"]

    C2 -->|sem[0]| C2_S1["2º-S1"]
    C2 -->|sem[1]| C2_S2["2º-S2"]
    C2_S1 -->|lista| A21_1["Matemática Numérica"] --> A21_2["EDA I"] --> A21_3["Bases de Datos I"] --> A21_4["Redes de Ordenadores"] --> A21_5["Estadística"]
    C2_S2 -->|lista| A22_1["Prog. Orientada a Objetos"] --> A22_2["Bases de Datos II"] --> A22_3["Lenguajes de Prog."] --> A22_4["Inglés"] --> A22_5["EDA II"]

    C3 -->|sem[0]| C3_S1["3º-S1"]
    C3 -->|sem[1]| C3_S2["3º-S2"]
    C3_S1 -->|lista| A31_1["Ing. de Software I"] --> A31_2["Sist. Distribuidos"] --> A31_3["Ética y Legislación"] --> A31_4["Inglés III"] --> A31_5["Optativa I"]
    C3_S2 -->|lista| A32_1["Ing. de Software II"] --> A32_2["Dirección Sist. Info."] --> A32_3["Seguridad y Criptografía"] --> A32_4["Inglés IV"] --> A32_5["Optativa II"]

    C4 -->|sem[0]| C4_S1["4º-S1"]
    C4 -->|sem[1]| C4_S2["4º-S2"]
    C4_S1 -->|lista| A41_1["Practicum"] --> A41_2["Programación Web I"] --> A41_3["Inteligencia Artificial"] --> A41_4["Proyectos"] --> A41_5["Optativa III"]
    C4_S2 -->|lista| A42_1["Trabajo Fin de Grado (12 Cr)"] --> A42_2["Programación Web II"] --> A42_3["Economía y Emprend."] --> A42_4["Optativa IV"]
```

---

## 2. Diagrama del Estudiante

```mermaid
flowchart TD
    N_ALUMNO["NodoAlumno: Nicolás Crespo (2º Curso)"]
    COLA_SEM["Cola Semestres (FIFO): [1º-S1] -> [1º-S2] -> [2º-S1] -> [2º-S2]"]

    N_ALUMNO -->|colaSemestres| COLA_SEM
    N_ALUMNO -->|listaPeriodos| P1["NodoPeriodo 1: 1er Curso (Superado salvo 2)"]
    P1 -->|siguiente| P2["NodoPeriodo 2: 2º Curso - 1er Semestre (5 Matrículas)"]
    P2 -->|siguiente| P3["NodoPeriodo 3: 2º Curso - 2º Semestre (7 Matrículas)"]

    P1 -->|listaMatriculas| M0_1["8 Asignaturas 1º Aprobadas (1ª Convocatoria)"]
    M0_1 --> M0_2["Matemática II (Conv 1: Suspensa)"]
    M0_2 --> M0_3["Lógica (Conv 1: Suspensa)"]

    P2 -->|listaMatriculas| M1_1["Matemática Numérica (1ª vez)"]
    M1_1 --> M1_2["EDA I (1ª vez)"]
    M1_2 --> M1_3["Bases de Datos I (1ª vez)"]
    M1_3 --> M1_4["Redes de Ordenadores (1ª vez)"]
    M1_4 --> M1_5["Estadística (1ª vez)"]
    M1_1 -->|pila| PILA_1["Pila Convocatorias (LIFO Max 4): Cima = Conv 1"]

    P3 -->|listaMatriculas| M2_1["Prog. Orientada a Objetos (1ª vez)"]
    M2_1 --> M2_2["Bases de Datos II (1ª vez)"]
    M2_2 --> M2_3["Lenguajes de Prog. (1ª vez)"]
    M2_3 --> M2_4["Inglés (1ª vez)"]
    M2_4 --> M2_5["EDA II (1ª vez)"]
    M2_5 --> M2_6["Matemática II (2ª Matrícula - Arrastrada)"]
    M2_6 --> M2_7["Lógica (2ª Matrícula - Arrastrada)"]

    M2_6 -->|pila| PILA_S1["Pila LIFO (Max 4): Cima = Conv 2 (En curso) / Base = Conv 1 (Suspensa)"]
    M2_7 -->|pila| PILA_S2["Pila LIFO (Max 4): Cima = Conv 2 (En curso) / Base = Conv 1 (Suspensa)"]

    style M0_2 fill:#b71c1c,stroke:#ff8a80,color:#ffffff
    style M0_3 fill:#b71c1c,stroke:#ff8a80,color:#ffffff
    style M2_6 fill:#b71c1c,stroke:#ff8a80,color:#ffffff
    style M2_7 fill:#b71c1c,stroke:#ff8a80,color:#ffffff
    style PILA_S1 fill:#880e4f,stroke:#f48fb1,color:#ffffff
    style PILA_S2 fill:#880e4f,stroke:#f48fb1,color:#ffffff
```

```mermaid
flowchart TD
    subgraph ARBOL_GRADO["ÁRBOL 1: GRADO EN INGENIERÍA INFORMÁTICA"]
        N_GRADO["NodoGrado: Ingeniería Informática"]
        N_PLAN["NodoPlanEstudio: Plan Oficial - Arreglo cursos 4"]
        
        N_GRADO --> N_PLAN

        C1["NodoCurso 0: 1er Curso - Arreglo semestres 2"]
        C2["NodoCurso 1: 2do Curso - Arreglo semestres 2"]
        C3["NodoCurso 2: 3er Curso - Arreglo semestres 2"]
        C4["NodoCurso 3: 4to Curso - Arreglo semestres 2"]

        N_PLAN -->|cursos 0| C1
        N_PLAN -->|cursos 1| C2
        N_PLAN -->|cursos 2| C3
        N_PLAN -->|cursos 3| C4

        C1_S1["NodoSemestre 0: 1er Semestre"]
        C1_S2["NodoSemestre 1: 2do Semestre"]
        C1 -->|semestres 0| C1_S1
        C1 -->|semestres 1| C1_S2

        C2_S1["NodoSemestre 0: 1er Semestre"]
        C2_S2["NodoSemestre 1: 2do Semestre"]
        C2 -->|semestres 0| C2_S1
        C2 -->|semestres 1| C2_S2

        C3_S1["NodoSemestre 0: 1er Semestre"]
        C3_S2["NodoSemestre 1: 2do Semestre"]
        C3 -->|semestres 0| C3_S1
        C3 -->|semestres 1| C3_S2

        C4_S1["NodoSemestre 0: 1er Semestre"]
        C4_S2["NodoSemestre 1: 2do Semestre"]
        C4 -->|semestres 0| C4_S1
        C4 -->|semestres 1| C4_S2

        A_11_1["NodoAsignatura: Tec. y Est. Ordenadores - 6 Cr - Básica - Esp"]
        A_11_2["NodoAsignatura: Programación I - 6 Cr - Básica - Esp"]
        A_11_3["NodoAsignatura: Intro. Gestión Proy. SW - 6 Cr - Oblig - Esp"]
        A_11_4["NodoAsignatura: Matemática I - 6 Cr - Básica - Esp"]
        A_11_5["NodoAsignatura: Física - 6 Cr - Básica - Esp"]
        
        C1_S1 -->|lista| A_11_1
        A_11_1 --> A_11_2 --> A_11_3 --> A_11_4 --> A_11_5

        A_12_1["NodoAsignatura: Matemática II - 6 Cr - Básica - Esp"]
        A_12_2["NodoAsignatura: Programación II - 6 Cr - Oblig - Esp"]
        A_12_3["NodoAsignatura: TIC - 6 Cr - Básica - Esp"]
        A_12_4["NodoAsignatura: Matemática Discreta - 6 Cr - Básica - Esp"]
        A_12_5["NodoAsignatura: Lógica - 6 Cr - Básica - Esp"]

        C1_S2 -->|lista| A_12_1
        A_12_1 --> A_12_2 --> A_12_3 --> A_12_4 --> A_12_5

        A_21_1["NodoAsignatura: Redes de Ordenadores - 6 Cr - Oblig - Esp"]
        A_21_2["NodoAsignatura: Estadística - 6 Cr - Básica - Esp"]
        A_21_3["NodoAsignatura: Bases de Datos I - 6 Cr - Oblig - Esp"]
        A_21_4["NodoAsignatura: EDA I - 6 Cr - Oblig - Esp"]
        A_21_5["NodoAsignatura: Matemática Numérica - 6 Cr - Básica - Esp"]

        C2_S1 -->|lista| A_21_1
        A_21_1 --> A_21_2 --> A_21_3 --> A_21_4 --> A_21_5

        A_22_1["NodoAsignatura: Lenguajes de Prog. - 6 Cr - Oblig - Esp"]
        A_22_2["NodoAsignatura: Sistemas Operativos - 6 Cr - Oblig - Esp"]
        A_22_3["NodoAsignatura: Bases de Datos II - 6 Cr - Oblig - Esp"]
        A_22_4["NodoAsignatura: EDA II - 6 Cr - Oblig - Esp"]
        A_22_5["NodoAsignatura: Inglés II - 6 Cr - Oblig - Ing"]

        C2_S2 -->|lista| A_22_1
        A_22_1 --> A_22_2 --> A_22_3 --> A_22_4 --> A_22_5

        A_31_1["NodoAsignatura: Ing. de Software I - 6 Cr - Oblig - Esp"]
        A_31_2["NodoAsignatura: Sist. Distribuidos - 6 Cr - Oblig - Esp"]
        A_31_3["NodoAsignatura: Ética y Legislación - 6 Cr - Oblig - Esp"]
        A_31_4["NodoAsignatura: Inglés III - 6 Cr - Oblig - Ing"]
        A_31_5["NodoAsignatura: Optativa I - 6 Cr - Optativa - Esp"]
        OPT_1["Lista Optativas I: Org. Empresas, Inv. Mercados, Com. Visual, Contab. I, Lab. I"]

        C3_S1 -->|lista| A_31_1
        A_31_1 --> A_31_2 --> A_31_3 --> A_31_4 --> A_31_5
        A_31_5 -.-> OPT_1

        A_32_1["NodoAsignatura: Ing. de Software II - 6 Cr - Oblig - Esp"]
        A_32_2["NodoAsignatura: Dirección Sist. Info. - 6 Cr - Oblig - Esp"]
        A_32_3["NodoAsignatura: Seguridad y Criptografía - 6 Cr - Oblig - Esp"]
        A_32_4["NodoAsignatura: Inglés IV - 6 Cr - Oblig - Ing"]
        A_32_5["NodoAsignatura: Optativa II - 6 Cr - Optativa - Esp"]
        OPT_2["Lista Optativas II: RRHH, Marketing, Soc. Info, Contab. II, Lab. II"]

        C3_S2 -->|lista| A_32_1
        A_32_1 --> A_32_2 --> A_32_3 --> A_32_4 --> A_32_5
        A_32_5 -.-> OPT_2

        A_41_1["NodoAsignatura: Practicum - 6 Cr - Oblig - Esp"]
        A_41_2["NodoAsignatura: Programación Web I - 6 Cr - Oblig - Esp"]
        A_41_3["NodoAsignatura: Inteligencia Artificial - 6 Cr - Oblig - Esp"]
        A_41_4["NodoAsignatura: Proyectos - 6 Cr - Oblig - Esp"]
        A_41_5["NodoAsignatura: Optativa III - 6 Cr - Optativa - Esp"]
        OPT_3["Lista Optativas III: Automática, Mkt Digital, Animación, Mat. Financieras, Taller Proy. I"]

        C4_S1 -->|lista| A_41_1
        A_41_1 --> A_41_2 --> A_41_3 --> A_41_4 --> A_41_5
        A_41_5 -.-> OPT_3

        A_42_1["NodoAsignatura: Trabajo Fin de Grado - 12 Cr - TFG - Esp, Ing"]
        A_42_2["NodoAsignatura: Programación Web II - 6 Cr - Oblig - Esp"]
        A_42_3["NodoAsignatura: Economía y Emprend. - 6 Cr - Oblig - Esp"]
        A_42_4["NodoAsignatura: Optativa IV - 6 Cr - Optativa - Esp"]
        OPT_4["Lista Optativas IV: Logística, Com. Corp., Multimedia, Estados Fin., Taller Proy. II"]

        C4_S2 -->|lista| A_42_1
        A_42_1 --> A_42_2 --> A_42_3 --> A_42_4
        A_42_4 -.-> OPT_4
    end

    subgraph ARBOL_ALUMNO["ÁRBOL 2: EXPEDIENTE DEL ALUMNO"]
        N_ALUMNO["NodoAlumno: Nombre - Ingreso Febrero o Septiembre"]
        
        COLA_SEM["Cola Semestres FIFO: Febrero S2-S1 / Septiembre S1-S2"]
        
        N_ALUMNO -->|colaSemestres| COLA_SEM

        P1["NodoPeriodo 1 Febrero - Lista Matrículas Min 1 Max 8"]
        P2["NodoPeriodo 2 Septiembre - Lista Matrículas Min 1 Max 8"]
        P3["NodoPeriodo 3 Febrero - Lista Matrículas Min 1 Max 8"]

        N_ALUMNO -->|listaPeriodos| P1
        P1 --> P2 --> P3

        M1["NodoMatricula: 1ra vez"]
        PILA_1["Pila Convocatorias LIFO Max 4: Cima Conv 1 Suspensa"]
        
        P1 -->|lista| M1
        M1 -->|pila| PILA_1

        M2["NodoMatricula: Repetida 1er suspenso"]
        PILA_2["Pila Convocatorias LIFO Max 4: Cima Conv 2 Suspensa / Base Conv 1 Suspensa"]
        
        P2 -->|lista| M2
        M2 -->|pila| PILA_2

        M3["NodoMatricula: Repetida 2do suspenso"]
        PILA_3["Pila Convocatorias LIFO Max 4: Cima Conv 3 Aprobada / Conv 2 / Base Conv 1 - Limite Conv 4"]
        
        P3 -->|lista| M3
        M3 -->|pila| PILA_3
    end

    COLA_SEM -.-> C1_S2
    COLA_SEM -.-> C1_S1
    M1 --> A_12_2
    M2 --> A_12_2
    M3 --> A_12_2
```

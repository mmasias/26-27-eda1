# Diagrama del estudiante
 
 
```mermaid
flowchart TD
    subgraph ARBOL_EST["ÁRBOL: ESTUDIANTE"]
        N_EST["NodoEstudiante: Nombre - N.º expediente - Ingreso Septiembre 2025"]
 
        %% ---------- Datos personales ----------
        N_DP["NodoDatosPersonales: DNI - Fecha nac. - Email - Teléfono - Dirección"]
        N_EST -->|datosPersonales| N_DP
 
        %% ---------- Situación actual ----------
        N_ACT["NodoSituacionActual: Curso 2026-2027 - 2.º curso - Semestre 1 - Grupo A"]
        N_EST -->|situacionActual| N_ACT
 
        %% ---------- Horario ----------
        HOR["Arreglo horario 5: un hueco por día, Lunes a Viernes"]
        N_EST -->|horario| HOR
 
        LUN["horario 0: Lunes - Lista de clases ordenada por hora"]
        MAR["horario 1: Martes - Lista de clases ordenada por hora"]
        MIE["horario 2..4: Miércoles a Viernes - misma estructura"]
        HOR -->|0| LUN
        HOR -->|1| MAR
        HOR -->|2..4| MIE
 
        CL1["NodoClase: EDA I - 09:00-11:00 - Aula 1 - Teoría"]
        CL2["NodoClase: Estadística - 11:00-13:00 - Aula 2 - Teoría"]
        LUN -->|lista| CL1 --> CL2
 
        CL3["NodoClase: Redes - 09:00-11:00 - Laboratorio - Prácticas"]
        CL4["NodoClase: Bases de Datos I - 11:00-13:00 - Aula 3 - Teoría"]
        MAR -->|lista| CL3 --> CL4
 
        %% ---------- Expediente ----------
        N_EXP["NodoExpediente: Créditos superados - Nota media"]
        N_EST -->|expediente| N_EXP
 
        PE1["NodoPeriodo: 2025-2026 S1"]
        PE2["NodoPeriodo: 2025-2026 S2"]
        PE3["NodoPeriodo: 2026-2027 S1 - en curso"]
        N_EXP -->|listaPeriodos doble| PE1
        PE1 <--> PE2 <--> PE3
 
        MT1["NodoMatricula: Programación I - Aprobada"]
        MT2["NodoMatricula: Matemática I - Suspensa"]
        PE1 -->|listaMatriculas| MT1 --> MT2
 
        MT3["NodoMatricula: Programación II - Aprobada"]
        PE2 -->|listaMatriculas| MT3
 
        MT4["NodoMatricula: EDA I - 1.ª vez"]
        MT5["NodoMatricula: Matemática I - Repetida"]
        PE3 -->|listaMatriculas| MT4 --> MT5
 
        %% Detalle de una matrícula: notas
        NT1["NodoNota: Evaluación continua - 30 %"]
        NT2["NodoNota: Parcial 1 - 30 %"]
        NT3["NodoNota: Examen final - 40 %"]
        MT4 -->|listaNotas| NT1 --> NT2 --> NT3
 
        %% Detalle de una matrícula repetida: convocatorias
        PILA_C["Pila Convocatorias LIFO Max 4: Cima Conv 2 en curso / Base Conv 1 Suspensa"]
        MT5 -->|pilaConvocatorias| PILA_C
 
        %% ---------- Calendario ----------
        CAL["Cola de prioridad por fecha: el evento más próximo sale primero"]
        N_EST -->|calendario| CAL
 
        EV1["NodoEvento: Entrega reto EDA I"]
        EV2["NodoEvento: Parcial 2 Estadística"]
        EV3["NodoEvento: Examen final Redes"]
        CAL -->|frente| EV1 --> EV2 --> EV3
 
        %% ---------- Trámites ----------
        TRA["Cola Trámites FIFO: se atienden por orden de llegada"]
        N_EST -->|tramites| TRA
 
        TR1["NodoTramite: Certificado académico"]
        TR2["NodoTramite: Solicitud de beca"]
        TRA -->|frente| TR1 --> TR2
 
        %% ---------- Pagos ----------
        PAG["Lista Pagos: un recibo por plazo"]
        N_EST -->|pagos| PAG
 
        RC1["NodoRecibo: Plazo 1 - Pagado"]
        RC2["NodoRecibo: Plazo 2 - Pendiente"]
        PAG -->|lista| RC1 --> RC2
    end
 
    subgraph PLAN["PLAN DE ESTUDIOS (referencia)"]
        AS_P1["NodoAsignatura: Programación I - 6 Cr - 1.º S1"]
        AS_M1["NodoAsignatura: Matemática I - 6 Cr - 1.º S1"]
        AS_P2["NodoAsignatura: Programación II - 6 Cr - 1.º S2"]
        AS_EDA["NodoAsignatura: EDA I - 6 Cr - 2.º S1"]
    end
 
    %% Cada matrícula apunta a su asignatura del plan, no la copia
    MT1 -.-> AS_P1
    MT2 -.-> AS_M1
    MT5 -.-> AS_M1
    MT3 -.-> AS_P2
    MT4 -.-> AS_EDA
```
# Diagrama del grado
 
 
```mermaid
flowchart TD
    subgraph ARBOL_GRADO["ÁRBOL: GRADO"]
        G["NodoGrado: Ingeniería Informática - 240 Cr - Universidad Europea del Atlántico"]
 
        %% ---------- Plan y cursos ----------
        PL["NodoPlan: Plan de estudios 2026"]
        G -->|plan| PL
        ARR_C["Arreglo cursos 4: un hueco por curso, 1.º a 4.º"]
        PL -->|cursos| ARR_C
 
        CU1["NodoCurso: 1.º curso"]
        ARR_C -->|0| CU1
        CU2["NodoCurso: 2.º curso"]
        ARR_C -->|1| CU2
        CU3["NodoCurso: 3.º curso"]
        ARR_C -->|2| CU3
        CU4["NodoCurso: 4.º curso"]
        ARR_C -->|3| CU4
 
        %% ---------- 1.º curso ----------
        ARR_S1["Arreglo semestres 2: 1.º curso"]
        CU1 -->|semestres| ARR_S1
        SEM11["NodoSemestre: 1.º S1 - Arreglo asignaturas 5"]
        ARR_S1 -->|0| SEM11
        A11_0["NodoAsignatura: Tec. y Est. Ordenadores - 6 Cr - Básica"]
        SEM11 -->|0| A11_0
        A11_1["NodoAsignatura: Programación I - 6 Cr - Básica"]
        SEM11 -->|1| A11_1
        A11_2["NodoAsignatura: Intro. Gestión Proy. SW - 6 Cr - Oblig."]
        SEM11 -->|2| A11_2
        A11_3["NodoAsignatura: Matemática I - 6 Cr - Básica"]
        SEM11 -->|3| A11_3
        A11_4["NodoAsignatura: Física - 6 Cr - Básica"]
        SEM11 -->|4| A11_4
        SEM12["NodoSemestre: 1.º S2 - Arreglo asignaturas 5"]
        ARR_S1 -->|1| SEM12
        A12_0["NodoAsignatura: Matemática II - 6 Cr - Básica"]
        SEM12 -->|0| A12_0
        A12_1["NodoAsignatura: Programación II - 6 Cr - Oblig."]
        SEM12 -->|1| A12_1
        A12_2["NodoAsignatura: TIC - 6 Cr - Básica"]
        SEM12 -->|2| A12_2
        A12_3["NodoAsignatura: Matemática Discreta - 6 Cr - Básica"]
        SEM12 -->|3| A12_3
        A12_4["NodoAsignatura: Lógica - 6 Cr - Básica"]
        SEM12 -->|4| A12_4
 
        %% ---------- 2.º curso ----------
        ARR_S2["Arreglo semestres 2: 2.º curso"]
        CU2 -->|semestres| ARR_S2
        SEM21["NodoSemestre: 2.º S1 - Arreglo asignaturas 5 - semestre actual"]
        ARR_S2 -->|0| SEM21
        A21_0["NodoAsignatura: Redes de Ordenadores - 6 Cr - Oblig. - Dr. Mariano Benito"]
        SEM21 -->|0| A21_0
        A21_1["NodoAsignatura: Estadística - 6 Cr - Básica - Dr. Jose Breñosa"]
        SEM21 -->|1| A21_1
        A21_2["NodoAsignatura: Bases de Datos I - 6 Cr - Básica - Lorenzo Pérez"]
        SEM21 -->|2| A21_2
        A21_3["NodoAsignatura: EDA I - 6 Cr - Oblig. - Dr. Manuel Masías"]
        SEM21 -->|3| A21_3
        T1["NodoTema 1: Introducción y complejidad"]
        T2["NodoTema 2: Listas, pilas y colas"]
        T3["NodoTema 3: Árboles"]
        T4["NodoTema 4: Grafos"]
        T5["NodoTema 5: Ficheros"]
        T6["NodoTema 6: Temas transversales"]
        A21_3 -->|listaTemas| T1 --> T2 --> T3 --> T4 --> T5 --> T6
        A21_4["NodoAsignatura: Matemática Numérica - 6 Cr - Oblig. - Dr. Jorge Crespo"]
        SEM21 -->|4| A21_4
        SEM22["NodoSemestre: 2.º S2 - Arreglo asignaturas 5"]
        ARR_S2 -->|1| SEM22
        A22_0["NodoAsignatura: Lenguajes de Prog. - 6 Cr - Oblig."]
        SEM22 -->|0| A22_0
        A22_1["NodoAsignatura: Sistemas Operativos - 6 Cr - Oblig."]
        SEM22 -->|1| A22_1
        A22_2["NodoAsignatura: Bases de Datos II - 6 Cr - Oblig."]
        SEM22 -->|2| A22_2
        A22_3["NodoAsignatura: EDA II - 6 Cr - Oblig."]
        SEM22 -->|3| A22_3
        A22_4["NodoAsignatura: Inglés II - 6 Cr - Oblig. - Inglés"]
        SEM22 -->|4| A22_4
 
        %% ---------- 3.º curso ----------
        ARR_S3["Arreglo semestres 2: 3.º curso"]
        CU3 -->|semestres| ARR_S3
        SEM31["NodoSemestre: 3.º S1 - Arreglo asignaturas 5"]
        ARR_S3 -->|0| SEM31
        A31_0["NodoAsignatura: Ing. de Software I - 6 Cr - Oblig."]
        SEM31 -->|0| A31_0
        A31_1["NodoAsignatura: Sist. Distribuidos - 6 Cr - Oblig."]
        SEM31 -->|1| A31_1
        A31_2["NodoAsignatura: Ética y Legislación - 6 Cr - Oblig."]
        SEM31 -->|2| A31_2
        A31_3["NodoAsignatura: Inglés III - 6 Cr - Oblig. - Inglés"]
        SEM31 -->|3| A31_3
        A31_4["NodoAsignatura: Optativa I - 6 Cr - Optativa"]
        SEM31 -->|4| A31_4
        O31_0["NodoOpcion: Org. Empresas"]
        O31_1["NodoOpcion: Inv. Mercados"]
        O31_2["NodoOpcion: Com. Visual"]
        O31_3["NodoOpcion: Contabilidad I"]
        O31_4["NodoOpcion: Laboratorio I"]
        A31_4 -.->|listaOpciones| O31_0 --> O31_1 --> O31_2 --> O31_3 --> O31_4
        SEM32["NodoSemestre: 3.º S2 - Arreglo asignaturas 5"]
        ARR_S3 -->|1| SEM32
        A32_0["NodoAsignatura: Ing. de Software II - 6 Cr - Oblig."]
        SEM32 -->|0| A32_0
        A32_1["NodoAsignatura: Dirección Sist. Info. - 6 Cr - Oblig."]
        SEM32 -->|1| A32_1
        A32_2["NodoAsignatura: Seguridad y Criptografía - 6 Cr - Oblig."]
        SEM32 -->|2| A32_2
        A32_3["NodoAsignatura: Inglés IV - 6 Cr - Oblig. - Inglés"]
        SEM32 -->|3| A32_3
        A32_4["NodoAsignatura: Optativa II - 6 Cr - Optativa"]
        SEM32 -->|4| A32_4
        O32_0["NodoOpcion: RRHH"]
        O32_1["NodoOpcion: Marketing"]
        O32_2["NodoOpcion: Soc. de la Información"]
        O32_3["NodoOpcion: Contabilidad II"]
        O32_4["NodoOpcion: Laboratorio II"]
        A32_4 -.->|listaOpciones| O32_0 --> O32_1 --> O32_2 --> O32_3 --> O32_4
 
        %% ---------- 4.º curso ----------
        ARR_S4["Arreglo semestres 2: 4.º curso"]
        CU4 -->|semestres| ARR_S4
        SEM41["NodoSemestre: 4.º S1 - Arreglo asignaturas 5"]
        ARR_S4 -->|0| SEM41
        A41_0["NodoAsignatura: Practicum - 6 Cr - Oblig."]
        SEM41 -->|0| A41_0
        A41_1["NodoAsignatura: Programación Web I - 6 Cr - Oblig."]
        SEM41 -->|1| A41_1
        A41_2["NodoAsignatura: Inteligencia Artificial - 6 Cr - Oblig."]
        SEM41 -->|2| A41_2
        A41_3["NodoAsignatura: Proyectos - 6 Cr - Oblig."]
        SEM41 -->|3| A41_3
        A41_4["NodoAsignatura: Optativa III - 6 Cr - Optativa"]
        SEM41 -->|4| A41_4
        O41_0["NodoOpcion: Automática"]
        O41_1["NodoOpcion: Marketing Digital"]
        O41_2["NodoOpcion: Animación"]
        O41_3["NodoOpcion: Mat. Financieras"]
        O41_4["NodoOpcion: Taller Proyectos I"]
        A41_4 -.->|listaOpciones| O41_0 --> O41_1 --> O41_2 --> O41_3 --> O41_4
        SEM42["NodoSemestre: 4.º S2 - Arreglo asignaturas 4"]
        ARR_S4 -->|1| SEM42
        A42_0["NodoAsignatura: Trabajo Fin de Grado - 12 Cr - TFG - Esp. e Inglés"]
        SEM42 -->|0| A42_0
        A42_1["NodoAsignatura: Programación Web II - 6 Cr - Oblig."]
        SEM42 -->|1| A42_1
        A42_2["NodoAsignatura: Economía y Emprend. - 6 Cr - Oblig."]
        SEM42 -->|2| A42_2
        A42_3["NodoAsignatura: Optativa IV - 6 Cr - Optativa"]
        SEM42 -->|3| A42_3
        O42_0["NodoOpcion: Logística"]
        O42_1["NodoOpcion: Com. Corporativa"]
        O42_2["NodoOpcion: Multimedia"]
        O42_3["NodoOpcion: Estados Financieros"]
        O42_4["NodoOpcion: Taller Proyectos II"]
        A42_3 -.->|listaOpciones| O42_0 --> O42_1 --> O42_2 --> O42_3 --> O42_4
 
    end
```
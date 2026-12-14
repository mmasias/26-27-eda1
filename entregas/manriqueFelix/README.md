# Modelado del Grado en Ingeniería Informática y del Alumno

Contrato estructural e instancias reales en **PlantUML** modelando dos estructuras interconectadas: el catálogo estático del **Grado en Ingeniería Informática** y el expediente dinámico de un **Alumno** que se construye periodo a periodo mirando al Grado.

## Resumen de estructuras empleadas

| Modelo | Elemento | Estructura | Rol en el diseño |
| :--- | :--- | :--- | :--- |
| **Grado (Estático)** | `Grado → Curso → Semestre → Asignatura / BloqueOptativa` | **Árbol n-ario** | Jerarquía fija del plan oficial (4 cursos, 8 semestres, 240 créditos, sin prerrequisitos bloqueantes). |
| **Grado (Estático)** | Contenido de cada `Semestre` y `BloqueOptativa` | **Lista** | Absorbe la excepción de 4º S2 (4 huecos por el TFG de 12 créditos) y las 5 opciones de cada bloque optativo. |
| **Alumno (Dinámico)** | `Alumno → AnioAcademico → SemestreCursado → Matricula` | **Árbol dinámico** | Crece por tiempo real cursado; soporta ingreso en febrero (`1..2` semestres) y carga variable (`4`, `5` o `6` asignaturas). |
| **Alumno (Dinámico)** | Convocatorias dentro de una `Matricula` | **Pila (LIFO, `0..2`)** | Apila `ORDINARIA` y, si aplica, `EXTRAORDINARIA` (julio); la cima devuelve el estado vigente sin perder historial. |
| **Conexión entre modelos** | Referencias `Matricula → Asignatura` | **Grafo dirigido** | Nodos comunes sin duplicar datos: las repeticiones (2ª o 3ª matrícula) crean múltiples flechas entrantes hacia el mismo nodo del Grado. |

## Recorrido por fases

1. **[Fase 1 — Decisiones de modelado del Grado](docs/fase1-decisiones-grado.md):** Reglas de la malla real, excepción del TFG, bloques optativos y ausencia de prerrequisitos.
2. **[Fase 2 — Modelo del Grado](docs/fase2-modelo-grado.md):** Contrato estructural ([`.puml`](docs/modelos/grado-contrato.puml)), instancia representativa ([`.puml`](docs/modelos/grado-malla.puml)) y catálogo oficial completo con códigos `GII-*`.
3. **[Fase 3 — Decisiones de modelado del Alumno](docs/fase3-decisiones-alumno.md):** Ingreso en febrero, mezcla libre de cursos, convocatorias en julio, repeticiones y descarte justificado de Colas.
4. **[Fase 4 — Modelo del Alumno e instancia real](docs/fase4-modelo-alumno.md):** Contrato de conexión ([`.puml`](docs/modelos/alumno-contrato.puml)), instancia validada sobre el expediente real de `ESTUDIANTE M` ([`.puml`](docs/modelos/alumno-instancia.puml)) y tabla completa de las 25 matrículas.

## Diagramas principales

| Diagrama | Código fuente | Imagen |
| :--- | :--- | :--- |
| Contrato del Grado | [`docs/modelos/grado-contrato.puml`](docs/modelos/grado-contrato.puml) | [`grado-contrato.png`](docs/modelos/grado-contrato.png) |
| Instancia representativa del Grado | [`docs/modelos/grado-malla.puml`](docs/modelos/grado-malla.puml) | [`grado-malla.png`](docs/modelos/grado-malla.png) |
| Contrato del Alumno y conexión | [`docs/modelos/alumno-contrato.puml`](docs/modelos/alumno-contrato.puml) | [`alumno-contrato.png`](docs/modelos/alumno-contrato.png) |
| Instancia real (`ESTUDIANTE M`) | [`docs/modelos/alumno-instancia.puml`](docs/modelos/alumno-instancia.puml) | [`alumno-instancia.png`](docs/modelos/alumno-instancia.png) |
# Modelado del Grado en Ingeniería Informática (UNEATLANTICO) con árboles

Dos árboles que se relacionan entre sí:

1. **Árbol del plan:** qué ofrece el grado en sus 4 programas. Es el mismo para todos los estudiantes.
2. **Árbol del estudiante:** qué ha cursado cada alumno. Hay uno por estudiante, y sus hojas **referencian** (no copian) los nodos del plan.

**Enfoque:** primero el **modelo general** (estructura y datos). La mayoría de los datos opcionales son **atributos** que existen en el modelo y solo toman valor si el caso lo requiere. Las **restricciones** quedan registradas en la sección 6 y se aplicarán en una fase posterior.

---

## Índice

1. [Árbol 1: plan del grado](#1-árbol-1-plan-del-grado)
2. [Árbol 2: expediente del estudiante](#2-árbol-2-expediente-del-estudiante)
3. [Qué se transmite en cada árbol](#3-qué-se-transmite-en-cada-árbol)
4. [Diagramas de clases](#4-diagramas-de-clases)
5. [Diagrama de objetos de ejemplo](#5-diagrama-de-objetos-de-ejemplo)
6. [Restricciones (fase posterior)](#6-restricciones-fase-posterior)
7. [Pendiente de confirmar](#7-pendiente-de-confirmar)
8. [Fuentes](#fuentes)

---

## 1. Árbol 1: plan del grado

### Los 4 programas

| Programa | Qué añade al grado base |
|---|---|
| **II** | — (grado base, 240 ECTS) |
| **II + Experto en Ciberseguridad** | 🛡️ Ciberinteligencia (4.º S1) y Desarrollo y Seguridad del Software (4.º S2) |
| **II + Experto en Big Data e IA** | 🤖 Técnicas de Programación en IA (3.º S1), Gestión de Grandes Volúmenes de Datos (3.º S2) y Aplicación de Análisis de Datos (4.º S2) |
| **II + IOI (doble grado)** | 🏭 **Caso abierto** (ver [1.1](#11-doble-grado-ii--ioi-caso-abierto)): no hay plan publicado del doble grado |

### Idea clave: un solo árbol, cuatro vistas

No se construyen 4 árboles. Hay **un único árbol** con todas las asignaturas, y cada asignatura lleva atributos que dicen a qué programa pertenece. Al **seleccionar un programa**, un recorrido muestra solo las asignaturas que le corresponden:

```
vista(programa) = asignaturas con grado II o AMBOS          (grado base)
                + asignaturas del experto, si el programa lo incluye
                + asignaturas con grado IOI, si el programa es el doble grado   (abierto, ver 1.1)
```

Así, al elegir un experto **aparecen** sus asignaturas, sin duplicar las 40 asignaturas comunes.

### Estructura

Leyenda: 📄 obligatoria · 🔀 hueco de optativa (se elige 1 de 5) · 🎯 TFG · 🛡️ experto Ciberseguridad · 🤖 experto Big Data e IA · 🏭 solo IOI (por añadir, ver P1)

```
🎓 Grado en Ingeniería Informática
 ├── 📘 Curso 1
 │    ├── 🗓️ Semestre 1 ── 📄 Tecnología y Estructura de Ordenadores · 📄 Programación I
 │    │                    📄 Introducción a la Gestión de Proyectos de Software
 │    │                    📄 Matemática I · 📄 Física
 │    └── 🗓️ Semestre 2 ── 📄 Matemática II · 📄 Programación II
 │                         📄 Tecnologías de la Información y Comunicación
 │                         📄 Matemática Discreta · 📄 Lógica
 ├── 📘 Curso 2
 │    ├── 🗓️ Semestre 1 ── 📄 Redes de Ordenadores · 📄 Estadística · 📄 Bases de Datos I
 │    │                    📄 Estructuras de Datos y Algoritmos I · 📄 Matemática Numérica
 │    └── 🗓️ Semestre 2 ── 📄 Lenguajes de Programación · 📄 Sistemas Operativos
 │                         📄 Bases de Datos II · 📄 Estructuras de Datos y Algoritmos II · 📄 Inglés II
 ├── 📘 Curso 3
 │    ├── 🗓️ Semestre 1 ── 📄 Ingeniería de Software I
 │    │                    📄 Sistemas Distribuidos y Programación en Paralelo
 │    │                    📄 Ética y Legislación Informática · 📄 Inglés III
 │    │                    🤖 Técnicas de Programación en Inteligencia Artificial
 │    │                    🔀 Optativa I ── Organización de Empresas · Investigación de Mercados
 │    │                                     Teoría y Práctica de la Comunicación Visual
 │    │                                     Contabilidad I · Lab. de Nuevas Tendencias en Tecnologías I
 │    └── 🗓️ Semestre 2 ── 📄 Ingeniería de Software II · 📄 Dirección de Sistemas de Información
 │                         📄 Seguridad Informática y Criptografía · 📄 Inglés IV
 │                         🤖 Gestión de Grandes Volúmenes de Datos
 │                         🔀 Optativa II ── Recursos Humanos · Marketing Estratégico y Operativo
 │                                          Sociedad de la Información y el Conocimiento
 │                                          Contabilidad II · Lab. de Nuevas Tendencias en Tecnologías II
 └── 📘 Curso 4
      ├── 🗓️ Semestre 1 ── 📄 Practicum · 📄 Programación Web I · 📄 Inteligencia Artificial
      │                    📄 Proyectos
      │                    🛡️ Ciberinteligencia
      │                    🔀 Optativa III ── Automática y Control
      │                                       Marketing Digital y Medios Interactivos
      │                                       Animación Digital · Matemáticas Financieras
      │                                       Taller de Gestión de Proyectos de Software I
      └── 🗓️ Semestre 2 ── 🎯 Trabajo de Fin de Grado (12) · 📄 Programación Web II
                           📄 Economía de la Empresa y Emprendedores
                           🛡️ Desarrollo y Seguridad del Software
                           🤖 Aplicación de Análisis de Datos
                           🔀 Optativa IV ── Administración de la Producción y Logística
                                            Comunicación Corporativa e Institucional
                                            Creación de Productos Multimedia
                                            Análisis de Estados Financieros
                                            Taller de Gestión de Proyectos de Software II
```

### Diagrama del árbol (extracto)

Un extracto del árbol con una rama por cada tipo de nodo. Los colores marcan: 🟪 experto Big Data e IA · 🟩 experto Ciberseguridad · 🟧 hueco de optativa · 🟥 TFG.

```plantuml
@startuml
hide circle
hide empty members
skinparam objectBorderColor #555555
skinparam ArrowColor #555555

object "Grado en Ingeniería Informática" as grado #E3F2FD

object "Curso 1" as c1 #FFF3E0
object "Curso 2" as c2 #FFF3E0
object "Curso 3" as c3 #FFF3E0
object "Curso 4" as c4 #FFF3E0

object "Semestre 1" as c1s1 #F1F8E9
object "Semestre 2" as c1s2 #F1F8E9
object "Semestre 1" as c3s1 #F1F8E9
object "Semestre 2" as c4s2 #F1F8E9

object "Matemática I" as mat1 {
  creditos = 6
  tipo = OBLIGATORIA
  experto = NINGUNO
}
object "Física" as fis {
  creditos = 6
  tipo = OBLIGATORIA
}
object "Programación II" as prog2 {
  creditos = 6
  tipo = OBLIGATORIA
}
object "Ingeniería de Software I" as is1 {
  creditos = 6
  tipo = OBLIGATORIA
}
object "Técnicas de Prog. en IA" as tpia #EDE7F6 {
  creditos = 6
  experto = BIG_DATA_IA
}
object "Optativa I" as op1 #FFCC80
object "Organización de Empresas" as oe {
  tipo = OPTATIVA
}
object "Contabilidad I" as cont1 {
  tipo = OPTATIVA
}
object "Trabajo de Fin de Grado" as tfg #FCE4EC {
  creditos = 12
  tipo = TFG
}
object "Desarrollo y Seguridad del Software" as dss #E0F2F1 {
  creditos = 6
  experto = CIBERSEGURIDAD
}
object "Aplicación de Análisis de Datos" as aad #EDE7F6 {
  creditos = 6
  experto = BIG_DATA_IA
}

grado -d-> c1
grado -d-> c2
grado -d-> c3
grado -d-> c4

c1 -d-> c1s1
c1 -d-> c1s2
c3 -d-> c3s1
c4 -d-> c4s2

c1s1 -d-> mat1
c1s1 -d-> fis
c1s2 -d-> prog2
c3s1 -d-> is1
c3s1 -d-> tpia
c3s1 -d-> op1
op1 -d-> oe
op1 -d-> cont1
c4s2 -d-> tfg
c4s2 -d-> dss
c4s2 -d-> aad

note bottom of c2
  (resto de semestres
  y asignaturas)
end note
@enduml
```

*Fuente: [modelosUML/arbolPlan.puml](modelosUML/arbolPlan.puml)*

Todas las asignaturas tienen 6 ECTS, salvo el TFG (12). En la web, el plan del experto en Big Data e IA muestra Economía (12) y TFG (6) en 4.º S2, y un total de 24 en 4.º S1: **es un error de la web**, así que se usan los valores del grado base.

El **Practicum** cuelga de 4.º S1 en el plan, pero un estudiante lo puede cursar **desde 3.º** (ver R14). El curso del plan indica dónde está la asignatura, no cuándo la cursa cada alumno.

### Qué guarda cada nodo

| Nodo | Datos | Opcionales (solo si aplica) |
|---|---|---|
| 🎓 Grado | Nombre | — |
| 📘 Curso | Número (1 a 4; hasta 5 en el doble grado) | — |
| 🗓️ Semestre | Número (1 o 2) | — |
| 🔀 Hueco de optativa | Nombre (Optativa I a IV) | — |
| 📄 Asignatura | Nombre, código (p. ej. `GII-IYA025`), créditos, **tipo** (`OBLIGATORIA`, `OPTATIVA` o `TFG`), **experto** (`NINGUNO`, `CIBERSEGURIDAD` o `BIG_DATA_IA`), **grado** (`II`, `IOI` o `AMBOS`) | Enlace a la guía docente |

El atributo **grado** dice qué grado lleva la asignatura:

| Valor | Ejemplo | Visible en |
|---|---|---|
| `II` | Redes de Ordenadores | Los 4 programas |
| `AMBOS` | Matemática I | Los 4 programas (en el doble grado se cursa **una sola vez**) |
| `IOI` | Electricidad y Electrónica | Solo en II + IOI |

⚠️ Este atributo es **provisional**: no basta para el doble grado (ver 1.1).

Para saber si un semestre tiene asignaturas obligatorias, optativas o TFG, se recorre ese semestre y se mira el **tipo** de sus hojas: `semestre.contieneTipo(tipo)`.

### Decisiones de modelado

| Decisión | Elegido | Alternativa descartada y por qué |
|---|---|---|
| Programas | **Un árbol** con atributos por asignatura y una **vista filtrada** por programa | **4 árboles separados:** repetirían las ~40 asignaturas comunes; un cambio en una común habría que hacerlo 4 veces |
| Asignaturas de experto | Atributo `experto` en la hoja | **Un nivel "Experto" en el árbol:** las asignaturas de experto están repartidas en semestres distintos (3.º y 4.º) |
| Doble grado | **Abierto** (ver 1.1) | — |
| Tipo de árbol | **N-ario**: 4 cursos, 2 semestres por curso y 4 a 6 asignaturas por semestre | **Binario:** un semestre tiene más de 2 asignaturas |
| Nodo | **Un `NodoPlan` genérico** con `tipo` | **Una clase por nivel:** repite código sin aportar reglas distintas |
| Hijos | `Lista` de hijos | **Array de tamaño fijo:** el número de hijos varía por nivel y por programa |
| Créditos | Solo las **hojas** los guardan; el resto se **calcula** sobre la vista del programa | **Guardarlos en cada nivel:** cambian según el programa (un semestre suma 30 o 36) |
| Optativas | Nodo **🔀 Hueco de optativa**: vale los créditos de **una** opción (6) | **Tratarlo como un semestre:** sumaría 30 en vez de 6 |
| Relaciones entre asignaturas | **Ninguna** | **Grafo dirigido:** solo haría falta si hubiera prerrequisitos, y en este grado no existen |

### Invariantes

- Créditos de `GRADO`, `CURSO` o `SEMESTRE` = suma de los créditos de sus hijos **visibles en el programa elegido**.
- Créditos de un `HUECO_OPTATIVA` = créditos de una de sus opciones.
- Una asignatura con `experto ≠ NINGUNO` solo es visible en el programa de ese experto.
- Una asignatura con `grado = IOI` solo es visible en el doble grado; con `II` o `AMBOS`, en todos.
- Cada asignatura aparece **una sola vez** en el árbol, aunque la lleven los dos grados.

### 1.1 Doble grado II + IOI: caso abierto

No se decide todavía cómo modelarlo, porque la universidad no publica el plan del doble grado. Esto es lo que se sabe comparando los planes de II e IOI (2026-27).

**Una asignatura compartida tiene el mismo código en los dos grados.** Matemática I es `GII-IYA009` en II y `GIOI-IYA009` en IOI. Hay 26 compartidas, y algunas cambian de nombre:

| Código | En II | En IOI |
|---|---|---|
| IYA003 | Programación I | Informática |
| IYA005 | Programación II | Programación |
| CSJ038 | Estadística | Estadística I |

**Problema:** una compartida no siempre está en el mismo curso ni es del mismo tipo en los dos grados.

| Asignatura | En II | En IOI |
|---|---|---|
| Estructuras de Datos y Algoritmos I | 2.º S1, 📄 obligatoria | 4.º S1, 🔀 optativa |
| Contabilidad I | 3.º S1, 🔀 optativa | 1.º S1, 📄 obligatoria |
| Automática y Control | 4.º S1, 🔀 optativa | 4.º S1, 📄 obligatoria |

Con un solo árbol y `grado = AMBOS`, EDA I tendría que estar en 2.º y en 4.º a la vez, y ser obligatoria y optativa a la vez.

**Opciones que quedan abiertas:**

| Opción | Idea | Pega |
|---|---|---|
| A. Un árbol + atributo `grado` | Lo que hay ahora | No representa una compartida con distinta posición o tipo en cada grado |
| B. Catálogo + dos árboles | Cada asignatura existe una vez (por código); los árboles de II e IOI tienen sus propias hojas, que **referencian** la asignatura. "Compartida" se calcula: los dos árboles apuntan al mismo objeto (`==`) | Hay que saber en qué curso va cada asignatura **dentro del doble grado**, y eso no está publicado |

**Duración:** el doble grado dura **5 cursos**, uno más que cada grado por separado. Con cualquiera de las dos opciones hace falta un **Curso 5** que solo exista en el doble grado:
- **Opción A:** un nodo 📘 Curso 5 en el árbol, visible solo en el programa II + IOI.
- **Opción B:** el doble grado tendría su propio árbol de 5 cursos, cuyas hojas referencian asignaturas del catálogo.

**Prácticas:** II tiene un Practicum (`PRII01`) e IOI tiene Practicum I y II (`PRIOI02`, `PRIOI03`). Son asignaturas distintas.

---

## 2. Árbol 2: expediente del estudiante

### Estructura

```
👩‍🎓 Estudiante · programa: II + Experto Big Data e IA · becario: sí
 └── 🎓 Expediente ┄┄► (referencia al árbol del plan, vista del programa)
      ├── 📅 Curso académico 2025-26
      │    └── 📝 Matrícula
      │         ├── 📄 Matemática I ┄┄► nodo del plan
      │         │    └── 🔢 Vez de matrícula n.º 1
      │         │         ├── 🗓️ Convocatoria ordinaria
      │         │         │    ├── 📝 Actividades (peso, nota)
      │         │         │    ├── 📝 Parciales (peso, nota)
      │         │         │    └── 📝 Examen final (peso, nota)
      │         │         └── 🗓️ Convocatoria extraordinaria (julio)
      │         │              └── 📝 Examen final (peso, nota)
      │         └── 📄 Física ┄┄► nodo del plan
      │              └── 🔢 Vez de matrícula n.º 1 ── 🗓️ …
      ├── 📅 Curso académico 2026-27
      │    ├── 📝 Matrícula
      │    │    ├── 📄 Física ── 🔢 Vez de matrícula n.º 2 ── 🗓️ …
      │    │    └── 📄 Estructuras de Datos y Algoritmos I ── 🔢 Vez n.º 1 ── 🗓️ …
      │    └── ✈️ Movilidad (Erasmus) ── universidad de destino
      │         └── 📄 Asignatura cursada fuera ┄┄► reconocida por un nodo del plan
      └── …
```

El diagrama de objetos de un expediente de ejemplo está en la [sección 5](#5-diagrama-de-objetos-de-ejemplo).

### Niveles

| Nivel | Qué representa | Hijos | Datos | Opcionales (solo si aplica) |
|---|---|---|---|---|
| 👩‍🎓 Estudiante | La persona | 1 expediente | Nombre, **programa** (II, II + Ciberseguridad, II + Big Data e IA o II + IOI) | **Becario** (`boolean`) |
| 🎓 Expediente | Su paso por el grado | Cursos académicos | Referencia al plan | — |
| 📅 Curso académico | Un año (2025-26…) | 1 matrícula y, como mucho, 1 movilidad | Año | — |
| 📝 Matrícula | Lo que se matricula ese año | Asignaturas matriculadas | — | — |
| ✈️ Movilidad | Estancia Erasmus | Asignaturas cursadas fuera | Universidad de destino | — |
| 📄 Asignatura matriculada | La asignatura ese año, **referenciando** el nodo del plan | 1 vez de matrícula | Referencia al nodo del plan | — |
| 🔢 Vez de matrícula | 1.ª, 2.ª, 3.ª o 4.ª | Hasta 2 convocatorias | Número | — |
| 🗓️ Convocatoria | Ordinaria, extraordinaria de julio o adelanto para finalizar estudios | Actividades de evaluación | Tipo | — |
| 📝 Actividad de evaluación | Actividades, parciales o examen final | — (hojas) | Tipo, nota | **Peso** (lo fija cada profesor en la guía docente) |

### Decisiones de modelado

| Decisión | Elegido | Alternativa descartada y por qué |
|---|---|---|
| Becario | Un **atributo** `boolean` en el estudiante | **Modelar la beca (horas, etc.):** es parte administrativa, fuera del alcance |
| Programa | Atributo `programa` en el estudiante; decide qué **vista** del plan sigue | **Un expediente por grado:** con el doble grado como atributo de la asignatura, basta un expediente |
| Nodos | **Una clase por nivel**, porque cada nivel tendrá sus propias reglas | **Nodo genérico:** las reglas quedarían todas mezcladas en una clase |
| Asignatura del plan | **Referencia** al `NodoPlan` (alias a propósito) | **Copia:** cientos de duplicados; si el plan cambia, las copias quedan desactualizadas |
| Evaluación | 3 tipos de actividad: actividades, parciales y examen final; el **peso** lo pone cada profesor | **Pesos fijos en el modelo:** cada guía docente los define distinto |
| Número de matrícula (1.ª, 2.ª…) | Se **calcula** contando cuántas veces aparece esa asignatura del plan en el expediente | **Guardarlo:** se podría desincronizar del historial |
| Nota de una convocatoria | Se **calcula** como media ponderada de sus actividades | **Guardarla:** se rompería si se corrige una actividad |
| Créditos superados y nota media | **Suben** por el árbol con un recorrido en postorden | **Guardarlos en el estudiante:** habría que actualizarlos a mano tras cada nota |
| Erasmus | Hijo opcional ✈️ del curso académico | **Un expediente aparte:** lo cursado fuera pertenece al mismo grado |

---

## 3. Qué se transmite en cada árbol

| Árbol | ⬆️ Sube (se calcula de hojas a raíz) | ⬇️ Baja (lo hereda el hijo) |
|---|---|---|
| 🌳 Plan | Créditos de la vista elegida; qué tipos de asignatura contiene un semestre | El curso y semestre de una asignatura |
| 🌳 Estudiante | Nota de la convocatoria, créditos superados, nota media | El **programa** del estudiante, que decide qué asignaturas del plan puede matricular |

---

## 4. Diagramas de clases

### Plan del grado

```plantuml
@startuml
hide circle
hide empty members

class PlanDeEstudios {
  - nombre: String
  - raiz: NodoPlan
  + buscar(nombre: String): NodoPlan
  + vista(programa: Programa): Lista
  + creditosDe(nombre: String, programa: Programa): int
  + imprimir(programa: Programa)
}

class NodoPlan {
  - nombre: String
  - tipo: TipoNodo
  - hijos: Lista
  + agregarHijo(hijo: NodoPlan)
  + calcularCreditos(programa: Programa): int
  + contieneTipo(tipo: TipoAsignatura): boolean
  + esHoja(): boolean
}

class Asignatura {
  - codigo: String
  - creditos: int
  - tipoAsignatura: TipoAsignatura
  - experto: Experto
  - grado: GradoAsignatura
  - guiaDocente: String
  + esVisibleEn(programa: Programa): boolean
}

enum TipoNodo {
  GRADO
  CURSO
  SEMESTRE
  HUECO_OPTATIVA
  ASIGNATURA
}

enum TipoAsignatura {
  OBLIGATORIA
  OPTATIVA
  TFG
}

enum Experto {
  NINGUNO
  CIBERSEGURIDAD
  BIG_DATA_IA
}

enum GradoAsignatura {
  II
  IOI
  AMBOS
}

enum Programa {
  II
  II_CIBERSEGURIDAD
  II_BIG_DATA_IA
  II_IOI
}

PlanDeEstudios o-r-> "1" NodoPlan : raiz
NodoPlan o--> "0..*" NodoPlan : hijos
NodoPlan --> TipoNodo
NodoPlan --> "0..1" Asignatura : datos (solo hojas)
Asignatura --> TipoAsignatura
Asignatura --> Experto
Asignatura --> GradoAsignatura
PlanDeEstudios ..> Programa
@enduml
```

*Fuente: [modelosUML/clasesPlan.puml](modelosUML/clasesPlan.puml)*

### Expediente del estudiante

```plantuml
@startuml
hide circle
hide empty members

class Estudiante {
  - nombre: String
  - programa: Programa
  - becario: boolean
  - expediente: Expediente
  + creditosSuperados(): int
}

class Expediente {
  - plan: PlanDeEstudios
  - cursos: Lista
  + numeroDeMatricula(asignatura: NodoPlan): int
  + notaMedia(): double
}

class CursoAcademico {
  - anio: String
  - matricula: Matricula
  - movilidad: Movilidad
}

class Matricula {
  - asignaturas: Lista
  + matricular(asignatura: NodoPlan)
  + numeroAsignaturas(): int
}

class Movilidad {
  - universidadDestino: String
  - cursadas: Lista
  + reconocer(cursada: String, equivalente: NodoPlan)
}

class AsignaturaMatriculada {
  - asignatura: NodoPlan
  - vez: VezMatricula
  + estaSuperada(): boolean
}

class VezMatricula {
  - numero: int
  - convocatorias: Lista
}

class Convocatoria {
  - tipo: TipoConvocatoria
  - actividades: Lista
  + nota(): double
  + calificacion(): String
}

enum TipoConvocatoria {
  ORDINARIA
  EXTRAORDINARIA
  ADELANTO_FIN_ESTUDIOS
}

class ActividadEvaluacion {
  - tipo: TipoActividad
  - peso: double
  - nota: double
}

enum TipoActividad {
  ACTIVIDADES
  PARCIALES
  EXAMEN_FINAL
}

Estudiante *--> "1" Expediente
Expediente *--> "1..*" CursoAcademico
CursoAcademico *--> "1" Matricula
CursoAcademico *--> "0..1" Movilidad
Matricula *--> "0..*" AsignaturaMatriculada
AsignaturaMatriculada *--> "1" VezMatricula
VezMatricula *--> "1..2" Convocatoria
Convocatoria --> TipoConvocatoria
Convocatoria *--> "1..*" ActividadEvaluacion
ActividadEvaluacion --> TipoActividad

Expediente ..> "1" PlanDeEstudios : sigue
AsignaturaMatriculada ..> "1" NodoPlan : referencia
Movilidad ..> "0..*" NodoPlan : reconoce
@enduml
```

*Fuente: [modelosUML/clasesExpediente.puml](modelosUML/clasesExpediente.puml)*

---

## 5. Diagrama de objetos de ejemplo

Una estudiante de ejemplo del programa II + Big Data e IA. Suspende Física en 2025-26 y la vuelve a matricular en 2026-27, cuando además se va de Erasmus. Solo se despliega la 1.ª vez de Física hasta las actividades de evaluación.

```plantuml
@startuml
hide circle
hide empty members
skinparam objectBorderColor #555555
skinparam ArrowColor #555555

object "estudiante : Estudiante" as est #E3F2FD {
  programa = II_BIG_DATA_IA
  becario = true
}
object ": Expediente" as exp #E3F2FD

object "2025-26 : CursoAcademico" as ca1 #FFF3E0
object "2026-27 : CursoAcademico" as ca2 #FFF3E0

object ": Matricula" as m1 #F1F8E9
object ": Matricula" as m2 #F1F8E9
object ": Movilidad" as mov #F1F8E9 {
  universidadDestino = "..."
}

object "Física : AsignaturaMatriculada" as f1
object "Física : AsignaturaMatriculada" as f2
object "EDA I : AsignaturaMatriculada" as eda

object ": VezMatricula" as v1 #FFFDE7 {
  numero = 1
}
object ": VezMatricula" as v2 #FFFDE7 {
  numero = 2
}

object "ordinaria : Convocatoria" as ord #FCE4EC
object "extraordinaria : Convocatoria" as ext #FCE4EC

object "actividades : ActividadEvaluacion" as act {
  peso
  nota
}
object "parciales : ActividadEvaluacion" as par {
  peso
  nota
}
object "examenFinal : ActividadEvaluacion" as exf {
  peso
  nota
}
object "examenFinal : ActividadEvaluacion" as exf2 {
  peso
  nota
}

object "Física : NodoPlan" as nodoFis #EEEEEE {
  creditos = 6
}

est -d-> exp
exp -d-> ca1
exp -d-> ca2
ca1 -d-> m1
ca2 -d-> m2
ca2 -d-> mov
m1 -d-> f1
m2 -d-> f2
m2 -d-> eda
f1 -d-> v1
f2 -d-> v2
v1 -d-> ord
v1 -d-> ext
ord -d-> act
ord -d-> par
ord -d-> exf
ext -d-> exf2

f1 .r.> nodoFis : referencia
f2 .l.> nodoFis : referencia
@enduml
```

*Fuente: [modelosUML/arbolEstudiante.puml](modelosUML/arbolEstudiante.puml)*

Las dos `AsignaturaMatriculada` de Física **apuntan al mismo objeto** `Física : NodoPlan` del plan: hay identidad (`f1.asignatura == f2.asignatura`), y así se cuenta que es la 2.ª matrícula.

---

## 6. Restricciones (fase posterior)

Están registradas aquí para no perderlas, pero **todavía no se aplican** en el modelo.

| # | Restricción | Dónde se aplicará | Origen |
|---|---|---|---|
| R1 | Como máximo **15 asignaturas por curso académico y estudiante**, contando también las cursadas fuera (Erasmus) | `Matricula` + `Movilidad` del mismo curso | Decisión del modelo |
| R2 | Hasta **3 matrículas** por asignatura; la 4.ª solo si se solicita y se concede | `Expediente.numeroDeMatricula()` | 📜 Normativa de permanencia |
| R3 | Si no se supera tras la 4.ª matrícula, se abandona la titulación (salvo dispensa del Rector) | `Expediente` | 📜 Normativa de permanencia |
| R4 | Cada matrícula da 1 convocatoria ordinaria y 1 extraordinaria en julio | `VezMatricula` | 📜 Reglamento académico |
| R5 | No presentarse cuenta como convocatoria agotada | `Convocatoria` | 📜 Normativa de permanencia |
| R6 | En la ordinaria hay al menos una prueba parcial, y el examen final es obligatorio | `Convocatoria` | 📜 Reglamento académico |
| R7 | Adelanto para finalizar estudios: como máximo 2 asignaturas o 12 ECTS pendientes (sin contar el TFG) | `Convocatoria` | 📜 Reglamento académico |
| R8 | Para matricular el TFG hay que tener 168 ECTS superados | `Matricula` | 📜 Normativa de permanencia |
| R9 | En 1.º, si no se aprueba ninguna asignatura básica u obligatoria en todo el año, no se puede continuar | `Expediente` | 📜 Normativa de permanencia |
| R10 | El TFG no es reconocible desde una movilidad | `Movilidad` | 📜 Reglamento académico |
| R11 | Solo se pueden matricular asignaturas visibles en el programa del estudiante | `Matricula` | Decisión del modelo |
| R12 | El precio de una asignatura sube cada vez que se repite | — (parte administrativa) | Fuera de alcance por ahora |
| R13 | Calificaciones: SS < 5 ≤ AP < 7 ≤ NT < 9 ≤ SB; Matrícula de Honor desde 9,8 | `Convocatoria.calificacion()` | 📜 Reglamento académico |
| R14 | Las prácticas (Practicum) son obligatorias y se pueden cursar desde 3.º | `Matricula` | Indicado por la usuaria |

---

## 7. Pendiente de confirmar

| # | Pregunta | Por qué importa |
|---|---|---|
| P1 | Plan del doble grado: en qué curso y semestre va cada asignatura, y si es obligatoria u optativa. La web no lo publica | Para elegir entre las opciones A y B de la sección 1.1 |

---

## Fuentes

- [Grados oficiales y dobles grados – UNEATLANTICO](https://www.uneatlantico.es/estudios-grados-oficiales-y-dobles-grados)
- [Grado en Ingeniería Informática – UNEATLANTICO](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-en-ingenieria-informatica)
- [Grado en Ingeniería Informática + Experto en Ciberseguridad – UNEATLANTICO](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-grado-en-ingenieria-informatica-experto-universitario-en-ciberseguridad)
- [Grado en Ingeniería Informática + Experto en Big Data e IA – UNEATLANTICO](https://www.uneatlantico.es/escuela-politecnica-superior/estudios-grado-oficial-en-ingenieria-informatica-experto-universitario-en-big-data-e-inteligencia-artificial)
- [Grado en Ingeniería de Organización Industrial – guías docentes 2026-27 (códigos GIOI-…)](https://www.uneatlantico.es/guias-docentes/GIOI/2026-2027/GIOI-IYA009.pdf)
- [Normativa de permanencia y continuación de estudios en títulos de grado](https://drupal.uneatlantico.es/normativas/NormPerm-ContEstudios-TG.pdf)
- [Reglamento académico y del alumno](https://www.uneatlantico.es/normativas/Regl-Academico-y-Alumno.pdf)

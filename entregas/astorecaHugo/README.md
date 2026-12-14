# Modelado de Ingeniería Informática mediante árboles

## 1. Introducción

En este trabajo se realizan dos modelos mediante árboles generales:

- **Árbol de la carrera:** representa la estructura completa del Grado en Ingeniería Informática, organizada por cursos, semestres y asignaturas.
- **Árbol del alumno:** representa el recorrido académico de un estudiante durante la carrera, incluyendo las asignaturas matriculadas, aprobadas o suspensas.

Se utiliza un árbol general porque cada elemento puede tener varios elementos dependientes. Por ejemplo, un curso contiene dos semestres y cada semestre contiene varias asignaturas.

Para representar los árboles se utiliza la estructura de **primer hijo y siguiente hermano**. Cada nodo tendrá:

- Un dato.
- Una referencia al primer hijo.
- Una referencia al siguiente hermano.

De esta forma se puede representar un árbol con cualquier número de hijos sin utilizar matrices.

---

# 2. Modelo 1: Árbol de la carrera

## 2.1. Objetivo

El objetivo de este árbol es representar toda la estructura oficial del Grado en Ingeniería Informática.

La organización de la carrera será la siguiente:



Grado en Ingeniería Informática
│
├── Curso 1
│   ├── Semestre 1
│   │   ├── Tecnología y Estructura de Ordenadores (Obligatoria)
│   │   ├── Programación I (Obligatoria)
│   │   ├── Introducción a la Gestión de Proyectos de Software (Obligatoria)
│   │   ├── Matemática I (Obligatoria)
│   │   └── Física (Obligatoria)
│   │
│   └── Semestre 2
│       ├── Matemática II (Obligatoria)
│       ├── Programación II (Obligatoria)
│       ├── Tecnologías de la Información y Comunicación (Obligatoria)
│       ├── Matemática Discreta (Obligatoria)
│       └── Lógica (Obligatoria)
│
├── Curso 2
│   ├── Semestre 1
│   │   ├── Redes de Ordenadores (Obligatoria)
│   │   ├── Estadística (Obligatoria)
│   │   ├── Bases de Datos I (Obligatoria)
│   │   ├── Estructuras de Datos y Algoritmos I (Obligatoria)
│   │   └── Matemática Numérica (Obligatoria)
│   │
│   └── Semestre 2
│       ├── Lenguajes de Programación (Obligatoria)
│       ├── Sistemas Operativos (Obligatoria)
│       ├── Bases de Datos II (Obligatoria)
│       ├── Estructuras de Datos y Algoritmos II (Obligatoria)
│       └── Inglés II (Obligatoria)
│
├── Curso 3
│   ├── Semestre 1
│   │   ├── Ingeniería de Software I (Obligatoria)
│   │   ├── Sistemas Distribuidos y Programación en Paralelo (Obligatoria)
│   │   ├── Ética y Legislación Informática (Obligatoria)
│   │   ├── Inglés III (Obligatoria)
│   │   ├── Organización de Empresas (Optativa)
│   │   ├── Investigación de Mercados (Optativa)
│   │   ├── Teoría y Práctica de la Comunicación Visual (Optativa)
│   │   ├── Contabilidad I (Optativa)
│   │   └── Laboratorio de Nuevas Tendencias en Tecnologías I (Optativa)
│   │
│   └── Semestre 2
│       ├── Ingeniería de Software II (Obligatoria)
│       ├── Dirección de Sistemas de Información (Obligatoria)
│       ├── Seguridad Informática y Criptografía (Obligatoria)
│       ├── Inglés IV (Obligatoria)
│       ├── Recursos Humanos (Optativa)
│       ├── Marketing Estratégico y Operativo (Optativa)
│       ├── Sociedad de la Información y el Conocimiento (Optativa)
│       ├── Contabilidad II (Optativa)
│       └── Laboratorio de Nuevas Tendencias en Tecnologías II (Optativa)
│
└── Curso 4
    ├── Semestre 1
    │   ├── Practicum (Obligatoria)
    │   ├── Programación Web I (Obligatoria)
    │   ├── Inteligencia Artificial (Obligatoria)
    │   ├── Proyectos (Obligatoria)
    │   ├── Automática y Control (Optativa)
    │   ├── Marketing Digital y Medios Interactivos (Optativa)
    │   ├── Animación Digital (Optativa)
    │   ├── Matemáticas Financieras (Optativa)
    │   └── Taller de Gestión de Proyectos de Software I (Optativa)
    │
    └── Semestre 2
        ├── Trabajo de Fin de Grado (Obligatoria)
        ├── Programación Web II (Obligatoria)
        ├── Economía de la Empresa y Emprendedores (Obligatoria)
        ├── Administración de la Producción y Logística (Optativa)
        ├── Comunicación Corporativa e Institucional (Optativa)
        ├── Creación de Productos Multimedia (Optativa)
        ├── Análisis de Estados Financieros (Optativa)
        └── Taller de Gestión de Proyectos de Software II (Optativa)

me puedes poner este arbol para que se vea tipo foto como un arbol dibujado




Las asignaturas optativas aparecen directamente dentro de su semestre. Esto permite representar todas las opciones disponibles sin necesidad de crear un bloque adicional de optativas.

El árbol contiene todas las asignaturas que ofrece el plan de estudios, aunque el alumno no tenga que cursar todas las optativas disponibles.

## 2.2. Estructura del árbol

Se utilizarán los siguientes tipos de elementos:

- **Grado:** representa la carrera completa.
- **Curso:** representa uno de los cuatro cursos académicos.
- **Semestre:** representa uno de los dos semestres de cada curso.
- **Asignatura:** representa una materia de la carrera e indica si es obligatoria u optativa.

## 2.3. Diagrama UML de clases

El siguiente diagrama representa las clases necesarias para construir el árbol de la carrera.

```plantuml
@startuml
title UML - Árbol de la carrera

abstract class ElementoAcademico {
    - nombre : String
}

class Grado {
    - creditosTotales : int
}

class Curso {
    - numero : int
}

class Semestre {
    - numero : int
}

class Asignatura {
    - creditos : int
    - tipo : TipoAsignatura
}

enum TipoAsignatura {
    OBLIGATORIA
    OPTATIVA
}

class NodoArbol {
    - dato : ElementoAcademico
    - primerHijo : NodoArbol
    - siguienteHermano : NodoArbol
}

class ArbolGrado {
    - raiz : NodoArbol
    + crearArbol() : void
    + insertarRaiz(grado : Grado) : void
    + insertarHijo(padre : NodoArbol, dato : ElementoAcademico) : void
    + buscar(nombre : String) : NodoArbol
    + eliminar(nodo : NodoArbol) : void
    + esVacio() : boolean
    + obtenerRaiz() : NodoArbol
    + obtenerPrimerHijo(nodo : NodoArbol) : NodoArbol
    + obtenerSiguienteHermano(nodo : NodoArbol) : NodoArbol
    + recorrerPreorden() : void
    + contarNodos() : int
    + altura() : int
}

ElementoAcademico <|-- Grado
ElementoAcademico <|-- Curso
ElementoAcademico <|-- Semestre
ElementoAcademico <|-- Asignatura

Asignatura --> TipoAsignatura

ArbolGrado *-- NodoArbol : raiz
NodoArbol --> NodoArbol : primerHijo
NodoArbol --> NodoArbol : siguienteHermano
NodoArbol --> ElementoAcademico : dato

@enduml
```

## 2.4. Explicación del diagrama

La clase `ElementoAcademico` es la clase general de la que heredan los distintos elementos de la carrera.

Las clases `Grado`, `Curso`, `Semestre` y `Asignatura` permiten distinguir los diferentes niveles de la estructura.

La clase `Asignatura` contiene los siguientes atributos:

- `creditos`: indica los créditos de la asignatura.
- `tipo`: indica si la asignatura es obligatoria u optativa.

El tipo de asignatura se representa mediante el enumerado `TipoAsignatura`, que tiene dos posibles valores: `OBLIGATORIA` y `OPTATIVA`.

La clase `NodoArbol` representa cada posición del árbol y contiene tres atributos:

- `dato`: almacena la información del elemento académico.
- `primerHijo`: apunta al primer hijo del nodo.
- `siguienteHijo`: apunta al siguiente hermano del nodo.

La clase `ArbolGrado` administra el árbol completo. Contiene una referencia a la raíz y proporciona las operaciones necesarias para trabajar con él.

## 2.5. Reglas de organización del árbol

Para mantener una estructura correcta, se establecen las siguientes reglas:

| Padre | Hijos permitidos |
|---|---|
| Grado | Curso |
| Curso | Semestre |
| Semestre | Asignatura |
| Asignatura | No puede tener hijos |

Además, cada asignatura debe tener indicado su tipo, que puede ser obligatorio u optativo.

Estas reglas evitan insertar elementos en niveles que no les corresponden.

## 2.6. Contrato del TAD ArbolGrado

**Datos:**

Un árbol general cuya raíz representa el grado y cuyos nodos contienen cursos, semestres y asignaturas.

**Operaciones:**

| Operación | Descripción |
|---|---|
| `crearArbol()` | Crea un árbol vacío. |
| `insertarRaiz(grado)` | Inserta el grado como raíz del árbol. |
| `insertarHijo(padre, dato)` | Añade un elemento como hijo de otro nodo. |
| `buscar(nombre)` | Busca un elemento por su nombre. |
| `eliminar(nodo)` | Elimina un nodo y todos sus descendientes. |
| `esVacio()` | Comprueba si el árbol está vacío. |
| `obtenerRaiz()` | Devuelve la raíz del árbol. |
| `obtenerPrimerHijo(nodo)` | Devuelve el primer hijo de un nodo. |
| `obtenerSiguienteHermano(nodo)` | Devuelve el siguiente hermano de un nodo. |
| `recorrerPreorden()` | Recorre el árbol comenzando por la raíz. |
| `contarNodos()` | Devuelve el número total de nodos. |
| `altura()` | Devuelve la altura del árbol. |

**Precondiciones y postcondiciones:**

- `insertarRaiz`: el árbol debe estar vacío y, después de la operación, la raíz contendrá el grado.
- `insertarHijo`: el padre debe existir y el elemento debe respetar las reglas de organización.
- `buscar`: no modifica el árbol y devuelve el nodo encontrado o un resultado vacío.
- `eliminar`: el nodo debe pertenecer al árbol. Se eliminará también su subárbol.
- `obtenerRaiz`: devuelve la raíz si el árbol no está vacío.
- `recorrerPreorden`: visita todos los nodos sin modificar su contenido.

**Invariante:**

Todos los nodos deben respetar la jerarquía establecida: grado, curso, semestre y asignaturas. Cada asignatura debe tener definido su tipo.

## 2.7. Justificación de la estructura elegida

Se utiliza un árbol general porque la carrera tiene una organización jerárquica y cada elemento puede tener varios hijos.

No se utiliza un árbol binario porque un curso puede contener dos semestres y un semestre puede contener cinco o más asignaturas.

Tampoco se utilizan matrices, ya que el número de hijos puede variar y la representación mediante primer hijo y siguiente hermano permite gestionar los elementos de forma dinámica.

---

# 3. Modelo 2: Árbol del alumno

## 3.1. Objetivo

El segundo árbol representa el recorrido académico de un estudiante concreto.

A diferencia del árbol anterior, que contiene toda la estructura oficial de la carrera, este árbol permite conocer la situación académica de un alumno.

Se podrán representar:

- Los cursos del alumno.
- Los semestres.
- Las asignaturas matriculadas.
- Las asignaturas aprobadas o suspensas.
- Las calificaciones obtenidas.
- Los distintos intentos de una asignatura cuando se repite.

La organización será la siguiente:

```text
Alumno
│
├── Curso 1
│   ├── Semestre 1
│   │   ├── Asignatura 1
│   │   │   └── Intentos
│   │   ├── Asignatura 2
│   │   └── ...
│   │
│   └── Semestre 2
│       ├── Asignatura 1
│       └── ...
│
├── Curso 2
│   ├── Semestre 1
│   └── Semestre 2
│
├── Curso 3
│   ├── Semestre 1
│   └── Semestre 2
│
└── Curso 4
    ├── Semestre 1
    └── Semestre 2
```

Cada asignatura del alumno estará relacionada con su correspondiente asignatura del árbol oficial de la carrera.

## 3.2. Elementos del árbol

Se utilizarán los siguientes elementos:

- **Alumno:** representa al estudiante.
- **CursoAlumno:** representa el curso académico del estudiante.
- **SemestreAlumno:** representa el semestre correspondiente.
- **AsignaturaAlumno:** representa una asignatura dentro del expediente del alumno.
- **IntentoAsignatura:** representa una matrícula o intento de superar una asignatura.

Cada asignatura tendrá un estado que permitirá conocer su situación académica.

Los estados serán:

- `NO_MATRICULADA`
- `MATRICULADA`
- `APROBADA`
- `SUSPENDIDA`

## 3.3. Diagrama UML de clases

```plantuml
@startuml
title UML - Árbol del alumno

abstract class ElementoAlumno {
    - nombre : String
}

class Alumno {
    - identificador : String
}

class CursoAlumno {
    - numero : int
}

class SemestreAlumno {
    - numero : int
}

class AsignaturaAlumno {
    - estado : EstadoAsignatura
    - asignaturaOficial : Asignatura
}

class IntentoAsignatura {
    - numeroIntento : int
    - calificacion : double
    - cursoAcademico : String
}

enum EstadoAsignatura {
    NO_MATRICULADA
    MATRICULADA
    APROBADA
    SUSPENDIDA
}

class NodoAlumno {
    - dato : ElementoAlumno
    - primerHijo : NodoAlumno
    - siguienteHermano : NodoAlumno
}

class ArbolAlumno {
    - raiz : NodoAlumno
    + crearArbol(alumno : Alumno) : void
    + insertarHijo(padre : NodoAlumno, dato : ElementoAlumno) : void
    + buscarAsignatura(nombre : String) : NodoAlumno
    + matricularAsignatura(asignatura : AsignaturaAlumno) : void
    + registrarCalificacion(asignatura : AsignaturaAlumno, nota : double) : void
    + aprobarAsignatura(asignatura : AsignaturaAlumno) : void
    + suspenderAsignatura(asignatura : AsignaturaAlumno) : void
    + consultarEstado(asignatura : AsignaturaAlumno) : EstadoAsignatura
    + creditosAprobados() : int
    + contarAsignaturasAprobadas() : int
    + obtenerAsignaturasPendientes() : void
    + recorrerPreorden() : void
}

ElementoAlumno <|-- Alumno
ElementoAlumno <|-- CursoAlumno
ElementoAlumno <|-- SemestreAlumno
ElementoAlumno <|-- AsignaturaAlumno
ElementoAlumno <|-- IntentoAsignatura

AsignaturaAlumno --> EstadoAsignatura
AsignaturaAlumno --> Asignatura : referencia oficial
AsignaturaAlumno *-- "0..*" IntentoAsignatura : intentos

ArbolAlumno *-- NodoAlumno : raiz
NodoAlumno --> NodoAlumno : primerHijo
NodoAlumno --> NodoAlumno : siguienteHermano
NodoAlumno --> ElementoAlumno : dato

@enduml
```

## 3.4. Explicación del diagrama

La clase `Alumno` representa al estudiante y contiene su identificador.

Las clases `CursoAlumno` y `SemestreAlumno` organizan las asignaturas según el curso y semestre correspondientes.

La clase `AsignaturaAlumno` representa una asignatura dentro del expediente del estudiante. Se relaciona con la asignatura oficial del primer árbol para no duplicar la información general de la carrera.

La clase `IntentoAsignatura` permite almacenar los diferentes intentos de una asignatura. Por ejemplo, si un alumno suspende una asignatura y vuelve a matricularse, se podrá registrar un nuevo intento sin crear otra asignatura oficial.

La clase `NodoAlumno` utiliza la misma representación que el árbol de la carrera: dato, primer hijo y siguiente hermano.

Por último, `ArbolAlumno` contiene las operaciones necesarias para gestionar el expediente académico.

## 3.5. Reglas de organización del árbol

| Padre | Hijos permitidos |
|---|---|
| Alumno | CursoAlumno |
| CursoAlumno | SemestreAlumno |
| SemestreAlumno | AsignaturaAlumno |
| AsignaturaAlumno | IntentoAsignatura |
| IntentoAsignatura | No puede tener hijos |

Cada alumno tendrá su propio árbol y sus asignaturas estarán relacionadas con las asignaturas existentes en el árbol oficial de la carrera.

## 3.6. Contrato del TAD ArbolAlumno

**Datos:**

Un árbol general cuya raíz representa a un alumno y cuyos nodos contienen sus cursos, semestres, asignaturas e intentos académicos.

**Operaciones:**

| Operación | Descripción |
|---|---|
| `crearArbol(alumno)` | Crea el árbol del estudiante. |
| `insertarHijo(padre, dato)` | Añade un elemento al árbol respetando la jerarquía. |
| `buscarAsignatura(nombre)` | Busca una asignatura en el expediente. |
| `matricularAsignatura(asignatura)` | Registra la matrícula de una asignatura. |
| `registrarCalificacion(asignatura, nota)` | Registra la calificación de un intento. |
| `aprobarAsignatura(asignatura)` | Cambia el estado de la asignatura a aprobada. |
| `suspenderAsignatura(asignatura)` | Cambia el estado de la asignatura a suspensa. |
| `consultarEstado(asignatura)` | Devuelve el estado académico de una asignatura. |
| `creditosAprobados()` | Calcula los créditos de las asignaturas aprobadas. |
| `contarAsignaturasAprobadas()` | Cuenta las asignaturas aprobadas. |
| `obtenerAsignaturasPendientes()` | Obtiene las asignaturas que todavía no están aprobadas. |
| `recorrerPreorden()` | Recorre el árbol completo. |

**Precondiciones y postcondiciones:**

- `crearArbol`: recibe un alumno válido y crea la raíz del árbol.
- `insertarHijo`: el padre debe existir y el elemento debe respetar la jerarquía.
- `matricularAsignatura`: la asignatura debe existir en el árbol oficial y no debe estar ya matriculada en el mismo intento.
- `registrarCalificacion`: la asignatura debe estar matriculada y la nota debe estar dentro del intervalo permitido.
- `aprobarAsignatura`: la asignatura debe tener una calificación suficiente para aprobar.
- `suspenderAsignatura`: la asignatura debe tener una calificación insuficiente.
- `consultarEstado`: devuelve el estado actual sin modificar el árbol.
- `creditosAprobados`: suma únicamente los créditos de las asignaturas aprobadas.

**Invariante:**

Cada alumno tiene una única raíz. Los cursos contienen semestres, los semestres contienen asignaturas y las asignaturas pueden contener sus diferentes intentos.

Una asignatura solamente se considera aprobada cuando tiene una calificación suficiente.

## 3.7. Justificación de la estructura elegida

Se utiliza un árbol general porque el expediente académico también tiene una estructura jerárquica.

Un alumno puede tener varios cursos, cada curso tiene dos semestres y cada semestre puede contener varias asignaturas.

La utilización de un árbol permite consultar y recorrer el expediente de forma organizada.

Además, los intentos de una asignatura se guardan como hijos de la propia asignatura, evitando duplicar la materia cada vez que se vuelve a cursar.

---

# 4. Relación entre los dos árboles

Los dos árboles tienen objetivos diferentes, pero están relacionados.

| Árbol de la carrera | Árbol del alumno |
|---|---|
| Contiene todas las asignaturas oficiales. | Contiene las asignaturas del expediente del alumno. |
| Representa la estructura del grado. | Representa el progreso académico. |
| Almacena los créditos oficiales. | Permite calcular los créditos aprobados. |
| Contiene todas las asignaturas obligatorias y optativas. | Registra las asignaturas que cursa el alumno. |
| No almacena calificaciones personales. | Almacena los estados y calificaciones. |

La relación se realiza mediante una referencia desde `AsignaturaAlumno` hacia `Asignatura`.

De esta forma, la información oficial de cada asignatura se mantiene en un único lugar y el expediente del alumno almacena únicamente la información académica personal.

---

# 5. Conclusión

Para representar la carrera y el expediente académico se han elegido árboles generales.

El primer árbol permite almacenar toda la estructura del Grado en Ingeniería Informática, incluyendo las asignaturas obligatorias y todas las opciones optativas disponibles. El segundo permite gestionar el recorrido académico de cada estudiante.

La representación mediante primer hijo y siguiente hermano permite trabajar con árboles de varios niveles y con un número variable de hijos, sin necesidad de utilizar matrices.

Esta solución permite realizar búsquedas, inserciones, eliminaciones y recorridos, además de consultar la información académica de forma organizada.

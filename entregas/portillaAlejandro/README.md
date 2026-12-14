[README.md](https://github.com/user-attachments/files/36322574/README.md)
# Árbol del Grado en Ingeniería Informática

## Diagrama del árbol

<img width="1384" height="1705" alt="diagrama" src="https://github.com/user-attachments/assets/2fc9eb2a-dc96-4ec6-98a7-88a3c213a86d" />

## Decisiones

| Dato | Decisión | Justificación | Alternativa descartada | Limitación asumida |
|-|-|-|-|-|
| Plan de estudios | Árbol | Cada semestre pertenece a un curso y cada asignatura a un semestre | Lista única de asignaturas: repite curso y semestre en cada una | Una asignatura anual no cabe en un solo semestre |
| Hijos de un nodo | `primerHijo` y `siguienteHermano` | El número de hijos varía: 2, 5 o las optativas que se oferten | Array de hijos: obliga a fijar un tamaño | Llegar al hijo n obliga a recorrer los anteriores |
| Profesor | Atributo de la asignatura | Cada asignatura tiene un profesor | Nodo hijo: añade un nivel con un solo hijo | Si da dos asignaturas, su nombre se repite |
| Matrícula | Lista enlazada que apunta a nodos del árbol | Las suspensas y optativas cambian según el alumno, el plan no | Marcar el estado en el árbol: afectaría a todos los alumnos | Saber si una asignatura está matriculada obliga a recorrer la lista |

## Supuestos

- En cada semestre de 3º y 4º, una de las cinco asignaturas es optativa. Se ofertan dos (A y B) como ejemplo.
- El máximo de 15 asignaturas por curso suma nuevas y pendientes.
- Una suspensa se puede volver a matricular en cualquier curso posterior, sin prioridad.
- Los nombres de asignaturas y profesores son de ejemplo.
- El código no impide matricular dos optativas del mismo grupo.

## Diagrama de clases

<img width="706" height="881" alt="diagramaDeClases" src="https://github.com/user-attachments/assets/14e63788-ebb0-489f-ba20-c20f4d4d73e2" />

## Explicación del código

### Nodo

Representa cualquier elemento del árbol: el grado, un curso, un semestre, un grupo de optativas o una asignatura.

- Guarda un `nombre` y, solo si es una asignatura, un `profesor`.
- `primerHijo` apunta a su primer hijo y `siguienteHermano` al siguiente nodo que cuelga del mismo padre. Así un nodo puede tener cualquier número de hijos sin usar arrays.
- `agregarHijo` añade el hijo al final de la cadena de hermanos.
- `esAsignatura` indica si el nodo tiene profesor, es decir, si se puede matricular.

### NodoMatricula

Es cada asignatura en la que está matriculado un alumno.

- Apunta a una asignatura del árbol, sin copiarla ni moverla.
- Guarda si está aprobada o pendiente.
- Apunta al siguiente, formando una lista enlazada.

### Matricula

Es la matrícula de un alumno en un año.

- Guarda el alumno, el año, la lista de asignaturas y cuántas lleva.
- `puedeMatricular` comprueba que no se ha llegado al máximo de 15.
- `matricular` añade una asignatura al principio de la lista. Como precondiciones, con `assert`, debe quedar hueco, ser una asignatura y no estar ya en la lista.
- `aprobar` busca la asignatura en la lista y la marca como aprobada.
- `mostrar` escribe la matrícula con el estado de cada asignatura.

### Ejemplo

Crea el plan de estudios y simula varios casos:

- Muestra el árbol completo.
- Una alumna suspende una asignatura en primero.
- En segundo vuelve a matricularla junto a las nuevas.
- En tercero elige sus optativas.
- Un alumno llega a las 15 asignaturas y ya no puede matricular más.
endlegend
@endmindmap
```

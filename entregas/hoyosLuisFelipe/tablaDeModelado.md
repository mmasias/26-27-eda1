# Tabla de modelado

[← Volver al modelo](README.md)

Una fila por cada cosa que guarda el modelo. Cada fila dice qué se eligió, qué se descartó y por qué.

## El grado

<div align=center>

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|Limitación|
|-|-|-|-|-|-|
|El plan: grado, cursos, semestres y asignaturas|Una vez, cuando se publica el plan|Bajando desde la raíz: `Grado → Segundo → Semestre I → EDA I`|Árbol|**Lista** de asignaturas con curso y semestre: para saber qué hay en 2.º hay que recorrerla entera. **Array** 4×2×5: no cabe un semestre de 6 ni una optativa|Si cambia el plan, hay que hacer otro árbol|
|Los hijos de cada nodo|Al final, en el orden del plan|En orden: 1.º antes que 2.º|Lista|**Array de 5:** 4.º S1 tiene 6. **Árbol binario:** un semestre tiene 5 o 6 hijos, no 2|No todos los nodos tienen el mismo número de hijos|
|Las optativas|Como un hijo más del semestre|El alumno se matricula de una de sus opciones|Nodo con 5 hijos|**Hoja sin hijos:** la convocatoria de Lab. NTT I no tendría a qué apuntar|Nada impide aprobar dos opciones de la misma optativa|
|El profesorado|Junto con la asignatura, desde su guía docente|Al llegar a la asignatura|Lista de nombres|**Un solo nombre:** Ética, TIC, TEO, Lab. NTT I y Economía tienen dos profesores|Es el profesorado de 2026-2027|

</div>

## El alumno

<div align=center>

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|Limitación|
|-|-|-|-|-|-|
|La historia del alumno: años, periodos y convocatorias|Por el final: lo más nuevo entra el último. Nunca se borra nada|Por año (`2025-2026` y lo que cuelga) o recorriéndolo entero|Árbol, ordenado por tiempo|**Notas colgadas del árbol del grado:** se pierde cuándo pasó cada intento. **Lista** de convocatorias: para ver un año hay que recorrerla entera|Un alumno, un grado|
|Los años y los periodos|Siempre al final|Del más antiguo al más nuevo|Lista|**Pila:** saldría primero lo más nuevo. **Cola:** al leerla se vacía, y un expediente no se gasta al consultarlo|Un año puede tener 1, 2 o 3 periodos|
|Cada convocatoria (cada intento)|Al matricularse, como hoja del periodo|Con su nota y su estado. Si no aprueba, se crea otra convocatoria|Hoja con grupo, nota y estado|**Solo la nota:** no sirve para *en curso*, *matriculada* ni *no presentado*, que no tienen nota|No se guarda la matrícula de honor|
|El enlace entre convocatoria y asignatura|Al crear la convocatoria|Se sigue para saber nombre, créditos y profesorado|Apunta al nodo del grado|**Copiar los datos:** Mate I estaría cinco veces copiada, y un cambio habría que hacerlo en cinco sitios|Si la asignatura desaparece del plan, la convocatoria apunta a la nada|

</div>

## ¿Tiene sitio el árbol aquí?

**Sí.** En los dos casos, cada cosa está dentro de **una sola** cosa:

- Una asignatura está en un solo semestre, y un semestre en un solo curso.
- Una convocatoria está en un solo periodo, y un periodo en un solo año.

La convocatoria y la asignatura no son padre e hijo, por eso se **apuntan**. Si la convocatoria fuera hija de la asignatura, Mate I tendría seis padres (su semestre y cinco convocatorias) y ya no sería un árbol.

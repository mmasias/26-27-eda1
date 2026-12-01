# Máquina expendedora

## Tabla de modelado (Fase 2)

| # | Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|---|
| 1 | **Unidades de un canal** (todas del mismo producto) | Por atrás, al reponer | Por delante, al vender | **Cola** | **Pila:** saldría antes la unidad repuesta hoy que la de ayer, y la regla de la realidad lo prohíbe. |
| 2 | **Canales de la máquina** (código, precio, cola de unidades) | Al configurar la máquina, al final | No sale. Se consulta por código recorriendo de principio a fin | **Lista** | **Árbol (ABB por código):** buscaría más rápido, pero con 20 o 40 canales la diferencia no se nota. Además, la inserción en el orden de configuración es más simple y el árbol obligaría a recursión, que el ejercicio prohíbe. |
| 3 | **Monedas de cambio de un tipo** (un tubo por valor: 5, 10, 20, 50 c, 1 € y 2 €, con capacidad máxima) | Por arriba, al cobrar una venta, solo si el tubo no está lleno | Por arriba, al dar cambio | **Pila** (una por tipo, con capacidad) | **Cola:** daría igual porque las monedas de un mismo valor son indistinguibles, pero la pila refleja un tubo que se llena y se vacía por el mismo extremo y es más simple de implementar. Un **contador entero** también serviría, pero oculta la capacidad y el "tubo lleno" como comportamiento de la estructura. |
| 4 | **Tubos de monedas** (los 6 tipos, ordenados de mayor a menor valor) | Al configurar la máquina | Se recorren de mayor a menor al calcular el cambio | **Lista** de pilas | **Un solo montón de monedas mezcladas:** obligaría a buscar cada valor cada vez y perdería la regla de "separadas por valor". |
| 5 | **Monedas insertadas en la operación actual** (para poder devolverlas) | Por arriba, al insertar | Por arriba, al cancelar (se devuelven las mismas monedas) o al cerrar la venta (pasan a los tubos) | **Pila** | **Solo un saldo entero:** no recordaría qué monedas físicas hay que devolver al cancelar. **Cola:** el orden de devolución no importa, así que no aporta nada frente a la pila. |
| 6 | **Monedas rechazadas por tubo lleno** (excedente) | Al final, cuando su tubo está lleno | No sale hacia el usuario. Se vacía al recaudar | **Lista** | **Descartarlas sin más:** perdería dinero que sí se ha cobrado. **Pila:** el orden de recaudación es irrelevante, así que no hace falta una restricción de acceso. |

> **Nota:** el saldo en sí no es una fila. Es un entero en céntimos (`saldo`), porque solo se suma y se resta. Guardarlo como estructura no aportaría nada.

### ¿Tiene sitio el árbol? **No**

- El único candidato era buscar el canal por código (fila 2), pero el número de canales es pequeño y fijo, así que una búsqueda lineal en una lista cuesta lo mismo en la práctica.
- Un árbol añadiría complejidad (recursión o pilas auxiliares para recorrerlo) sin ganar nada medible.
- Se reconsideraría en la extensión del **menú por categorías** (categoría → productos), que sí es jerárquica. Si se hace, se añadirá como fila nueva con su justificación.

### Resumen de cobertura

- **Cola:** fila 1.
- **Pila:** filas 3 y 5.
- **Lista:** filas 2, 4 y 6.

Aparecen las tres estructuras estudiadas y hay seis filas, más del mínimo de tres.

## 2Think: el cambio con "la moneda mayor que quepa primero"

Sí, el método voraz puede fallar teniendo monedas suficientes. Ejemplo: hay que dar **60 c** y la máquina tiene una moneda de 50 c y tres de 20 c.

- El voraz coge 50 c, quedan 10 c y no hay monedas de 10 ni de 5, así que rechaza el cambio.
- Sin embargo, 20 + 20 + 20 sí suma 60.

En una máquina real importa poco: los tubos se mantienen surtidos y, con los valores 5, 10, 20, 50, 100 y 200, el voraz es óptimo cuando hay existencias ilimitadas. Con existencias limitadas puede fallar, y la decisión razonable es **rechazar la venta y devolver lo insertado** antes que dar un cambio incompleto.

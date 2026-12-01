# Fase 2. Tabla de modelado – Máquinas expendedoras

## 1. Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales | Al crear un canal | Al buscar su código | Lista enlazada | Pila o cola, porque necesito buscar por código. |
| Productos | Al reponer | Al vender | Cola | Pila, porque saldría primero el producto más nuevo. |
| Monedas del usuario | Al introducir monedas | Al comprar o cancelar | Pila | Cola, porque quiero recuperar primero la última moneda introducida. |
| Monedas de la máquina | Al aceptar monedas | Al devolver cambio | Array | Pila, porque resulta más sencillo controlar la cantidad de cada moneda. |

## 2. Decisión sobre los árboles

He decidido no utilizar árboles porque una lista enlazada es suficiente para guardar y buscar los canales. Utilizar un árbol complicaría el programa sin aportar ventajas necesarias.

## 3. Otras decisiones

- Cada canal tiene un código, un precio y una cola de productos.
- Cada tipo de moneda tiene una capacidad máxima.
- El saldo se acumula al introducir monedas.
- Si no hay cambio suficiente, se cancela la compra.
- Si el usuario cancela, recupera sus monedas.
- Los productos salen por orden de reposición.

## 4. Gestión del cambio (2Think)

No siempre funciona utilizar primero las monedas de mayor valor.

Por ejemplo, para devolver 60 céntimos, una moneda de 50 no sirve si no tengo 10 céntimos. En cambio, tres monedas de 20 sí sirven.

Por eso utilizo `calcularCambio(int cantidad)`, que comprueba diferentes combinaciones antes de cancelar una venta.

---

# Nota final – Máquinas expendedoras

## 1. Decisiones que cambié

Al implementar el programa decidí guardar las monedas de la máquina en un array, utilizando una posición para cada tipo de moneda.

También tuve que cambiar la forma de calcular el cambio, porque utilizar siempre las monedas de mayor valor no garantiza encontrar una combinación correcta.

## 2. Decisiones que mantuve

Mantuve la cola para los productos, la lista enlazada para los canales y la pila para las monedas del usuario.

También mantuve el atributo `saldo` para conocer directamente el dinero introducido.

## 3. Conclusión

Con este ejercicio he aprendido a elegir estructuras de datos según lo que necesita el programa y a justificar por qué utilizo unas en lugar de otras.
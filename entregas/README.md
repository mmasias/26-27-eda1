# Máquinas expendedoras

Ejercicio de modelado e implementación de una máquina expendedora mediante listas, pilas y colas propias.

## Requisitos

- Java 17 o superior.
- No se utilizan `ArrayList`, `Stack`, `Queue` ni otras colecciones de Java.
- Las estructuras `Lista`, `Pila` y `Cola` están implementadas mediante nodos enlazados.

## Modelo

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales | Al configurar la máquina | Al buscar por código | Lista | Cola: no se consultan en orden de llegada ni se retiran por FIFO. |
| Productos de cada canal | Al reponer por detrás | Al vender por delante | Cola | Pila: vendería primero la unidad repuesta más recientemente. |
| Monedas insertadas durante el pago | Al introducir una moneda | Al comprar o cancelar | Pila | Cola: para cancelar no es necesario devolverlas en orden de inserción; la pila permite recuperarlas en orden inverso. |
| Monedas disponibles para cambio | Al aceptar el pago de una venta | Al devolver cambio | Lista de pilas, una por denominación | Una única pila: obligaría a buscar monedas entre valores mezclados. Las pilas separadas permiten consultar cada valor y limitar su capacidad. |

### ¿Por qué no se utiliza un árbol?

No se considera necesario. Los canales se identifican mediante un código y el número de canales del ejercicio permite buscarlos recorriendo una lista. Un árbol añadiría complejidad sin una ventaja relevante para este escenario.

## Decisiones de funcionamiento

- Los importes se representan en céntimos (`int`) para evitar errores de precisión con `double`.
- Las denominaciones admitidas son 5, 10, 20, 50, 100 y 200 céntimos.
- Cada tubo tiene una capacidad configurable.
- Si el tubo de una denominación está lleno, esa moneda se rechaza y no aumenta el saldo.
- Las monedas insertadas permanecen en una pila temporal hasta que la compra se confirma.
- La cancelación devuelve las monedas introducidas en orden LIFO.
- La máquina comprueba que puede formar el cambio exacto antes de dispensar el producto.
- Para encontrar el cambio se utiliza programación dinámica iterativa con las monedas disponibles; no se crean monedas.
- Si no hay cambio exacto, se rechaza la venta y se devuelve el pago.

## Ejecutar

Desde la carpeta del proyecto:

```bash
mvn package
java -cp target/classes expendedora.Main
```

También se puede abrir el proyecto directamente en IntelliJ IDEA o VS Code y ejecutar `Main.java`.

## Estructura

```text
src/main/java/expendedora/
├── Main.java
├── MaquinaExpendedora.java
├── Canal.java
├── Producto.java
├── Moneda.java
├── Monedero.java
└── estructuras/
    ├── Nodo.java
    ├── Lista.java
    ├── Pila.java
    └── Cola.java
```

## Casos límite incluidos en la demostración

1. Saldo insuficiente.
2. Canal agotado.
3. Código inexistente.
4. Imposibilidad de devolver el cambio exacto.
5. Tubo lleno: moneda rechazada.
6. Cancelación y devolución del saldo.
7. Compra correcta con cambio.

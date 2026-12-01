# Reto 006 - Máquina expendedora

## Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura | Alternativa descartada |
|---|---|---|---|---|
| Canales | Al añadirlos | Al retirarlos | Lista | Una cola dificulta buscar por código. |
| Productos | Al reponer | Al comprar | Cola | Una pila sacaría primero los productos nuevos. |
| Monedas del usuario | Al pagar | Al cancelar o comprar | Pila | No es necesario respetar el orden de entrada. |
| Monedas de cambio | Al almacenar | Al devolver cambio | Pila por cada valor | Una sola pila mezclaría las monedas. |

No utilizo árboles porque con una lista es suficiente para buscar los canales.

## Casos límite

- Saldo insuficiente: se mantiene el saldo.
- Canal agotado: se informa al usuario.
- Código inexistente: se mantiene el saldo.
- Sin cambio: se cancela la compra y se devuelve el dinero.
- Tubo lleno: la moneda pasa al depósito auxiliar.
- Cancelar: se devuelve todo el dinero introducido.

## 2Think

Si tenemos que devolver 60 céntimos, elegir primero una moneda de 50 puede fallar si no tenemos monedas de 10. Sin embargo, podemos utilizar tres monedas de 20.

Por eso, el programa comprueba diferentes combinaciones.

## Nota final

Cambié la forma de calcular el cambio para encontrar combinaciones exactas y añadí un depósito auxiliar para las monedas sobrantes.

Mantuve las colas para los productos, la lista para los canales y las pilas para las monedas.

No he añadido extensiones porque he preferido centrarme en el núcleo obligatorio.
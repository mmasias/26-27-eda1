# Máquinas expendedoras - Katerine Lisbeth Rafael Bourdierd

## 1. Objetivo

El objetivo de este proyecto es representar el funcionamiento de una máquina expendedora utilizando las estructuras de datos estudiadas en clase: listas, pilas y colas.

Antes de programar, se analiza qué información guarda la máquina, cómo se introduce y cómo se utiliza.

## 2. ¿Cómo funciona nuestra máquina?

La máquina tiene varios canales, cada uno identificado por un código. Cada canal contiene un único tipo de producto, su precio y las unidades disponibles.

Cuando un usuario selecciona un producto, la máquina busca el canal correspondiente y entrega una unidad, siempre que tenga existencias y el usuario haya introducido suficiente dinero.

También debe gestionar las monedas recibidas y comprobar que dispone de cambio antes de completar una venta.

## 3. Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura | Alternativa descartada y por qué |
|---|---|---|---|---|
| Canales | Al configurar la máquina | Al buscar un código | Lista | Árbol: los canales no necesitan organizarse jerárquicamente. |
| Productos de cada canal | Al reponer | Al vender | Cola | Pila: saldría primero el último producto repuesto. |
| Monedas del usuario | Al introducirlas | Al comprar o cancelar | Pila | Cola: no necesitamos mantener el orden de entrada. |
| Monedas de 2 € | Al aceptar monedas | Al devolver cambio | Pila | Cola: no importa el orden de entrada de monedas iguales. |
| Monedas de 1 € | Al aceptar monedas | Al devolver cambio | Pila | Cola: no importa el orden de entrada de monedas iguales. |
| Monedas de 50 céntimos | Al aceptar monedas | Al devolver cambio | Pila | Cola: no importa el orden de entrada de monedas iguales. |
| Monedas de 20 céntimos | Al aceptar monedas | Al devolver cambio | Pila | Cola: no importa el orden de entrada de monedas iguales. |
| Monedas de 10 céntimos | Al aceptar monedas | Al devolver cambio | Pila | Cola: no importa el orden de entrada de monedas iguales. |
| Monedas de 5 céntimos | Al aceptar monedas | Al devolver cambio | Pila | Cola: no importa el orden de entrada de monedas iguales. |

## 4. ¿Por qué elegí estas estructuras?

- **Lista:** para guardar los canales y poder encontrar uno mediante su código.
- **Cola:** cada canal tiene su propia cola porque los primeros productos que se reponen deben ser los primeros en venderse.
- **Pila:** para guardar las monedas del usuario y las monedas de cambio. Se utiliza una pila independiente para cada valor de moneda.

No considero necesario utilizar un árbol porque los canales no tienen una relación entre padres e hijos. Una lista es suficiente para localizarlos.

## 5. Funcionamiento del dinero

Las monedas que introduce el usuario se guardan temporalmente y se acumula su valor.

La máquina tiene seis compartimentos de monedas, uno para cada denominación. Cada compartimento tiene una capacidad máxima.

Si un compartimento está lleno, la moneda se devuelve al usuario.

Cuando se realiza una compra, la máquina comprueba primero si puede devolver el cambio exacto. Para hacerlo, intenta utilizar las monedas de mayor valor, buscando otra combinación si es necesario.

Si no puede devolver el cambio exacto, no realiza la venta y devuelve el dinero introducido.

Si el usuario cancela, la máquina intenta devolver el importe utilizando monedas de mayor valor para conservar las monedas pequeñas. Si no encuentra una combinación exacta, devuelve las monedas originales.

## 6. Casos que se deben probar

| Caso | Qué debe ocurrir |
|---|---|
| Saldo insuficiente | Solicitar más dinero. |
| Canal agotado | Informar de que no hay productos. |
| Código inexistente | Informar de que el canal no existe. |
| Sin cambio | Rechazar la venta y devolver el dinero. |
| Compartimento lleno | Devolver la moneda introducida. |
| Cancelación | Devolver el dinero del usuario. |

## 7. Decisión final

He elegido estas estructuras porque cada una resuelve una parte del funcionamiento de la máquina. No he utilizado árboles porque no los considero necesarios para organizar los canales.

La idea principal es que el programa represente lo que ocurre en una máquina expendedora real y que las estructuras elegidas tengan una justificación.
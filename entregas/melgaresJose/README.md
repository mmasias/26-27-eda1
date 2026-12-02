# Reto 006 - Máquinas expendedoras

Simular el funcionamiento de las máquinas expendedoras de la -2

## Fase 1 - Observar

Acompañé a un amigo a comprar a las máquinas, y le observé pelear con la máquina, y al reponedor... reponer. Para el interior me ví un vídeo de YT.

## Fase 2 - Tabla de Modelado

|Qué se guarda|Cómo entra|Cómo sale|Estructura elegida|Alternativa descartada y por qué|
|-|-|-|-|-|
| Monedas | Entran por arriba a un tubo | Sale por debajo del mismo tubo | Array, al haber un límite al tubo | Cola, por la forma de insertarse  |
| Productos | Desde adelante al fondo por el reponedor| Por el frente | Pila | Array, pues hay un número fijo de *slots* |
| Catálogo de productos | Por medio de la pantalla | Por el mismo lugar | Lista | Array, aunque limita el número de productos posibles |
| Teclas marcadas por el usuario |	En el orden exacto para armar el código	| Cola  | Array de tamaño 2 |

Tiene lugar el árbol binario/no-binario? **SI**, para la búsqueda de productos en el catálogo de forma más rápida y efectiva. Permite evitar buscarlos secuencialmente como en una lista y ordenar los datos internamente.

## Fase 3 - Nucleo

[Ver `src`](./src/Cliente.java)
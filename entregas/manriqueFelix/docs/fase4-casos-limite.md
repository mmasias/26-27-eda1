# Fase 4: Casos límite

## 1. Decisiones por cada caso

| Caso | Decisión tomada |
| :--- | :--- |
| **Saldo insuficiente** | No se rechaza la operación ni se pierde el dinero: se avisa de cuánto falta y se mantiene el saldo para que el usuario meta más monedas o cancele. |
| **Canal agotado** | Se imprime el aviso de canal agotado, no se dispensa nada y se mantiene el saldo para elegir otro producto o cancelar. |
| **Código inexistente** | No se pierde el saldo: se informa de que el código no existe y la máquina sigue esperando otra selección o cancelación. |
| **Sin monedas para el cambio** | Se rechaza la compra y se devuelven íntegras las monedas insertadas. Nunca se vende sin dar el cambio completo ni inventando monedas. |
| **Tubo de monedas lleno** | La moneda se acepta para pagar, pero al no caber en su tubo de cambio se desvía a la `cajaSobrante` (no queda disponible para devolver cambio). |
| **Cancelar a mitad de operación** | Se vacían las `monedasEnCurso` y se devuelven exactamente las mismas monedas que introdujo el usuario, sin tocar los tubos de cambio. |

## 2. Reflexión (*2Think*): fallo del algoritmo voraz para el cambio

El método de escoger siempre **la moneda más grande que quepa primero** sí puede fallar aunque haya dinero suficiente en los tubos, porque en una máquina real el stock de cada denominación es limitado.

**Ejemplo:**
- Hay que devolver **0,60 €**.
- En los tubos solo quedan **1 moneda de 0,50 €** y **3 monedas de 0,20 €** (ninguna de 0,10 € ni de 0,05 €).
- El método voraz coge primero la de **0,50 €** → quedan **0,10 €** por devolver → no tiene monedas pequeñas → **falla y cancela la venta**.
- Sin embargo, existía una combinación válida: **3 monedas de 0,20 € = 0,60 €**.

**¿Importa para esta máquina?**
Mientras los tubos de monedas pequeñas (`5c` y `10c`) tengan stock, el fallo no aparece. Solo afecta cuando se vacían esas denominaciones, provocando algún rechazo de venta evitable. Para una expendedora sencilla se asume como una limitación razonable frente a complicar el código con búsquedas exhaustivas o *backtracking* (especialmente sin recursión).

## 3. Salida del programa

```text
=== Estado inicial ===
Tubos de cambio -> 2,00€:2/2  1,00€:1/2  0,50€:2/2  0,20€:2/2  0,10€:2/2  0,05€:0/2  | Caja sobrante: 0 monedas

--- CASO 1: Saldo insuficiente ---
Insertada moneda de 1,00€ | Saldo actual: 1,00€
Saldo insuficiente. Faltan 0,30€. Saldo mantenido: 1,00€
Insertada moneda de 0,50€ | Saldo actual: 1,50€
Tubo de 0,50€ lleno -> moneda desviada a caja sobrante.
Dispensado canal 33: Agua 50cl (repuesta ayer)
Cambio entregado: [0,20€]

--- CASO 2: Canal agotado ---
Insertada moneda de 1,00€ | Saldo actual: 1,00€
Error: canal 23 agotado. Saldo mantenido: 1,00€
Operación cancelada. Devueltas las monedas insertadas: [1,00€]

--- CASO 3: Código inexistente ---
Insertada moneda de 0,50€ | Saldo actual: 0,50€
Error: el código 99 no existe. Saldo mantenido: 0,50€
Operación cancelada. Devueltas las monedas insertadas: [0,50€]

--- CASO 4: Tubo de monedas lleno ---
Insertada moneda de 2,00€ | Saldo actual: 2,00€
Tubo de 2,00€ lleno -> moneda desviada a caja sobrante.
Dispensado canal 45: Patatas (lote 1)
Cambio entregado: [0,50€]
Tubos de cambio -> 2,00€:2/2  1,00€:2/2  0,50€:1/2  0,20€:1/2  0,10€:2/2  0,05€:0/2  | Caja sobrante: 2 monedas

--- CASO 5: Sin monedas para el cambio ---
Insertada moneda de 2,00€ | Saldo actual: 2,00€
Error: sin monedas suficientes para devolver 0,80€. Se cancela la compra.
Operación cancelada. Devueltas las monedas insertadas: [2,00€]

--- CASO 6: Cancelar a mitad de operación ---
Insertada moneda de 1,00€ | Saldo actual: 1,00€
Insertada moneda de 0,20€ | Saldo actual: 1,20€
Insertada moneda de 0,10€ | Saldo actual: 1,30€
Operación cancelada. Devueltas las monedas insertadas: [0,10€] [0,20€] [1,00€]
```
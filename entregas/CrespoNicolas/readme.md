# Máquinas Expendedoras (-2)

Modelado e implementación del núcleo de una máquina expendedora utilizando estructuras de datos lineales propias (`Lista`, `Pila` y `Cola`), sin colecciones estándar ni recursividad.

---

## Fase 1: Observación de la realidad

### Esquema del funcionamiento interno

```text
[ ENTRADA ]                  [ INTERIOR ]                    [ SALIDA ]
Monedas ──> (Filtro) ──┬──> Tubos de cambio (por valor) ──> Cajetín de devolución
                       └──> Cajón recaudador (si tubo lleno)

Teclado ──> (Código) ────> Canales (espiral) ──────────────> Trampilla producto
```

### Reglas observadas
* **Almacenamiento y reposición:** Los productos se colocan en espirales (canales). Al reponer, los productos nuevos entran por detrás para empujar hacia adelante a los antiguos y evitar que caduquen.
* **Gestión de monedas:** Las monedas aceptadas (5, 10, 20, 50 cts, 1 € y 2 €) suman saldo y se clasifican por valor en tubos con capacidad limitada. Si un tubo está lleno, la moneda sobrante cae al cajón recaudador y deja de estar disponible para dar cambio.
* **Cancelación:** Si el usuario pulsa cancelar antes de completar la compra, recupera exactamente el dinero introducido.
* **Incidencias:** Ante saldo insuficiente, producto agotado, código erróneo o falta de cambio, la máquina informa por pantalla y nunca retiene el dinero del usuario sin entregar producto.

---

## Fase 2: Tabla de modelado

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Unidades de producto en un canal** | Por detrás (al reponer). | Por delante (al dispensar). | **Cola** (`Cola`) | **Pila:** Sacaría primero el producto más nuevo (LIFO), provocando que los productos más antiguos caduquen en el fondo. |
| **Monedas en un tubo de cambio** | Por arriba (al validar compra o reponer). | Por arriba (al dar cambio, respetando el tope de capacidad). | **Pila** (`Pila`) | **Cola:** En los tubos verticales reales con muelle, las monedas entran y salen por el extremo superior; además facilita controlar el límite de capacidad. |
| **Monedas insertadas en la compra actual** | De una en una según el usuario las introduce. | Todas en orden inverso al pulsar *Cancelar*, o pasan a los tubos al confirmar la venta. | **Pila** (`Pila`) | **Lista:** No se requiere acceso por índice; basta con apilar según entran y desapilar todas si se cancela la operación. |
| **Conjunto de canales de la máquina** | Al configurar la máquina (pocos elementos, ~20-50). | Buscando secuencialmente por código (`33`, `45`, `23`...). | **Lista** (`Lista`) | **Cola / Pila:** Impedirían consultar un canal intermedio sin extraer o rotar toda la estructura. |
| **Cajón recaudador (monedas sobrantes)** | Cuando un tubo de cambio alcanza su capacidad máxima. | Al vaciar la recaudación completa. | **Lista** (`Lista`) | **Pila / Cola:** El orden de entrada en la recaudación es irrelevante; solo interesa acumular los valores. |

### Decisión sobre el Árbol
**No se incluye en el núcleo.** Una máquina expendedora maneja entre 20 y 60 canales. La búsqueda secuencial sobre una `Lista` de ese tamaño es instantánea y evita la complejidad de mantener un árbol binario de búsqueda equilibrado. Únicamente tendría justificación si se implementara la Extensión 3 (menú jerárquico por categorías y subcategorías en pantalla), donde encajaría un **Árbol General**.

---

## Fase 4: Casos límite y pruebas

### Decisiones de diseño ante casos límite

| Caso | Decisión tomada | Motivo |
| :--- | :--- | :--- |
| **Saldo insuficiente** | Se mantiene el saldo y se informa de cuánto dinero falta. | Permite al usuario seguir introduciendo monedas hasta alcanzar el precio. |
| **Canal agotado** | No se dispensa nada, se avisa y se conserva el saldo. | Permite seleccionar otro producto sin obligar a volver a meter monedas. |
| **Código inexistente** | Se muestra mensaje de error y se conserva el saldo. | Evita penalizar errores de tecleo del usuario. |
| **Sin monedas para el cambio** | Se rechaza la venta y se devuelven las monedas insertadas. | Cumple la regla de no vender si no se puede devolver el cambio exacto con monedas reales. |
| **Tubo de monedas lleno** | La compra se realiza, pero la moneda sobrante va al **cajón recaudador**. | Evita bloquear ventas al cliente sin superar la capacidad física de los tubos de cambio. |
| **Cancelar a mitad de operación** | Se devuelve la pila exacta de monedas que introdujo el usuario. | Impide usar la máquina como cambiador de monedas grandes por sueltas. |

### Salida ejecutada de los casos límite (`Main.java`)

```text
--- 1. CÓDIGO INEXISTENTE Y SALDO INSUFICIENTE ---
[MONEDA] +100 cts | Saldo actual: 100 cts
[ERROR] Código 99 no existe. Saldo conservado: 100 cts.
[SALDO INSUFICIENTE] Cuesta 120 cts. Faltan 20 cts.

--- 2. SIN CAMBIO DISPONIBLE ---
[MONEDA] +50 cts | Saldo actual: 150 cts
[SIN CAMBIO] No hay monedas suficientes para devolver 30 cts. Operación abortada.
[CANCELAR] Devolviendo monedas exactas insertadas: 50cts 100cts (Total: 150 cts)

--- 3. CANCELAR A MITAD DE OPERACIÓN ---
[MONEDA] +100 cts | Saldo actual: 100 cts
[MONEDA] +20 cts | Saldo actual: 120 cts
[CANCELAR] Devolviendo monedas exactas insertadas: 20cts 100cts (Total: 120 cts)

--- 4. COMPRA EXITOSA (FIFO) Y TUBO LLENO ---
[MONEDA] +100 cts | Saldo actual: 100 cts
[MONEDA] +20 cts | Saldo actual: 120 cts
   -> [INFO] Tubo de 100 cts lleno. Moneda enviada al cajón recaudador.
[VENTA OK] Dispensado: Agua (Lote Ayer). Cambio devuelto: 0 cts.

--- 5. CANAL AGOTADO ---
[MONEDA] +100 cts | Saldo actual: 100 cts
[AGOTADO] El canal 45 está vacío. Elija otro producto o pulse cancelar. Saldo: 100 cts.
[CANCELAR] Devolviendo monedas exactas insertadas: 100cts (Total: 100 cts)
```

### Reflexión *2Think*
* **¿Existe una situación en la que "la moneda mayor que quepa primero" falle teniendo monedas suficientes?**
  **Sí.** Ocurre cuando faltan denominaciones intermedias. Por ejemplo, si hay que devolver **60 céntimos** y en los tubos solo quedan **1 moneda de 50 cts** y **3 monedas de 20 cts** (sin monedas de 10 cts), el algoritmo voraz elige primero la de 50 cts y falla al buscar los 10 cts restantes, aunque sí disponía de cambio exacto mediante tres monedas de 20 cts ($20 + 20 + 20 = 60$).
* **¿Importa para una máquina de estas?**
  En la práctica no compensa la complejidad adicional de programar búsqueda exhaustiva (*backtracking*) o programación dinámica para un escenario poco frecuente. Las máquinas reales asumen esta limitación y muestran el aviso de *"Introduzca importe exacto"* cuando escasea la moneda fraccionaria.

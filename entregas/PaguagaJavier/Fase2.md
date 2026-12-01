# Fase 2: Tabla de Modelado - Máquina Expendedora

## 1. Tabla de modelado

### Núcleo obligatorio

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Unidades de producto en cada canal** (resorte helicoidal) | Por frente al reponer desde la puerta frontal, y recogiendo las unidades más antiguas antes de reponer. | Por delante al girar el resorte en una compra | **Pila** | **Cola:** aunque se pudiera decir que el producto de hoy deberia estar atras y el de ayer al frente, la forma de reponer sigue siendo en formato de pila.<br>**Lista:** no se insertan ni extraen unidades en mitad del resorte. |
| **Canales de la máquina** (códigos `XY` de las 6 filas, ej. `11`..`60` con saltos) | Al inicializar los canales reales existentes de la máquina | No salen; se buscan por su código `XY` o se recorren al consultar | **Lista** | **Cola / Pila:** solo permiten acceder a un extremo, y aquí se necesita localizar cualquier código directamente (además de haber huecos en la numeración como `13`, `43`, etc.). |
| **Tubos de monedas de cambio** (`2€`, `1€`, `50c`, `20c`, `10c`, `5c`) | Se cargan los 6 depósitos ordenados de mayor a menor valor | No salen; se busca el tubo del valor insertado o se recorren de mayor a menor al devolver cambio | **Lista** | **Cola / Pila:** para dar cambio priorizando euros completos hay que recorrer los tubos de mayor a menor sin destruir ni extraer los propios tubos. |
| **Monedas dentro de cada tubo** (capacidad limitada por tipo) | Por la boca superior al recargar o al insertar una moneda válida si hay espacio | Entran por arriba al insertar/recargar y salen por abajo al dispensar cambio | **Cola** | **Lista:** en un tubo físico cerrado no se extraen monedas intermedias.<br>**Pila:** aunque las ponedas si entre por la parte superior, seria extraño que la maquina sacala por el lado superior tambien. |
| **Caja de exceso / hucha** (monedas cuyo tubo ya está lleno) | Por desvío automático cuando llega una moneda a un tubo lleno (no usable para cambio) | Solo al vaciarla durante el mantenimiento | **Pila** | **Lista:** no se busca ni se extrae ninguna moneda intermedia de la hucha, solo se acumulan hasta que el técnico la vacía. |
| **Dígitos del panel de código** (teclado `0-9` y botón de borrar último) | Al pulsar una tecla numérica `0-9` (máximo 2 dígitos para `XY`) | El último dígito al pulsar *"quitar último número"*, o todos al cancelar/confirmar | **Pila** | **Cola:** al borrar eliminaría el primer dígito (`X`, la fila) en lugar del último pulsado (`Y`, la columna).<br>**Lista:** no se editan dígitos intermedios. |

### Extensiones previstas (Fase 5)

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Menú por categorías en pantalla** *(Extensión 3)* | Al configurar la jerarquía del catálogo (`Categoría -> Subcategoría -> Producto/Canal`) | No salen; se navega por niveles en pantalla (bajar a una categoría o volver atrás) | **Árbol** | **Lista:** obligaría a guardar una lista plana perdiendo la jerarquía padre-hijo o a filtrar repetidamente toda la lista en cada nivel.<br>**Pila / Cola:** no representan relaciones jerárquicas de varios hijos por categoría. |

---

## 2. Decisión sobre el Árbol

**¿Tiene sitio el árbol en este modelo?** **Sí.**

* **Justificación:** Aunque en el núcleo la selección directa por código numérico `XY` se resuelve de forma más simple con una **Lista** de canales, el diseño de esta máquina contempla la **Extensión 3 (Menú por categorías en pantalla)**. Para mostrar productos agrupados por niveles (por ejemplo: *Bebidas -> Frías / Calientes -> Producto*), el **Árbol** es la estructura natural porque refleja la jerarquía padre-hijo sin duplicar datos ni aplanar categorías.

* **Implementación sin recursión (Fase 3):** Para respetar la restricción de no usar recursión, el árbol se navegará de forma iterativa (mediante un nodo cursor actual y referencias al padre o una pila/cola auxiliar para recorridos).

---

## 3. Reglas de comportamiento ligadas al modelo

* **Código inexistente o falta de cambio:** Se cancela el pedido, se devuelve el efectivo ingresado y se muestra un mensaje breve con la causa (si es un fallo más específico/interno, se muestra *"Por favor probar más tarde"*).

* **Error o atasco al dispensar (o canal agotado):** Se cancela el pedido, no se descuenta unidad y se devuelve el dinero.

* **Pago con tarjeta (Extensión 1 - Fase 5):** No mueve monedas ni requiere una nueva estructura de colección; se modelará mediante estados de la transacción (`esperando_confirmacion`, `aprobado`, `rechazado`, `tiempo_agotado`) y el código pendiente de doble confirmación.
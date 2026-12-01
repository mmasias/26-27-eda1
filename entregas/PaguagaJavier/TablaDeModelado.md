# Fase 5: Tabla de Modelado Actualizada - Máquina Expendedora

## 1. Tabla de modelado

### Núcleo obligatorio

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Unidades de producto en cada canal** (resorte helicoidal) | Por el frente al reponer desde la puerta frontal, extrayendo antes las unidades antiguas a una `pilaAuxiliar` para dejar las nuevas al fondo y volver a colocar las antiguas encima. | Por delante al girar el resorte en una compra (`desapilar`). | **Pila** | **Cola:** aunque físicamente deba salir antes lo antiguo que lo nuevo, la puerta frontal impide insertar por detrás sin sacar primero lo que ya está en el canal; por ello se modela como pila con reposición asistida.<br>**Lista:** no se insertan ni extraen unidades en mitad del resorte. |
| **Canales de la máquina** (códigos `XY` de las 6 filas, ej. `11`..`60` con saltos/huecos) | Al inicializar los canales reales existentes de la máquina. | No salen; se buscan por su código `XY` o se recorren al consultar. | **Lista** | **Cola / Pila:** solo permiten acceder a un extremo, y aquí se necesita localizar cualquier código directamente (además de haber huecos en la numeración como `13`, `43`, etc.). |
| **Tubos de monedas de cambio** (`2€`, `1€`, `50c`, `20c`, `10c`, `5c`) | Se cargan los 6 depósitos ordenados de mayor a menor valor (`200` a `5` céntimos). | No salen; se busca el tubo del valor insertado o se recorren de mayor a menor al calcular y devolver cambio. | **Lista** | **Cola / Pila:** para dar cambio priorizando denominaciones mayores hay que recorrer los tubos de mayor a menor sin destruir ni extraer los propios tubos. |
| **Monedas dentro de cada tubo** (capacidad limitada por tipo) | Por la boca superior al recargar o al insertar una moneda válida si hay espacio (`encolar`). | Salen por abajo en orden de llegada al dispensar cambio o devolver efectivo (`desencolar`). | **Cola** (acotada) | **Lista:** en un tubo físico cerrado no se extraen monedas intermedias.<br>**Pila:** aunque las monedas entren por arriba, en la máquina salen por la base inferior hacia el cajetín de cambio. |
| **Caja de exceso / hucha** (monedas cuyo tubo ya está lleno) | Por desvío automático cuando llega una moneda a un tubo lleno (no usable para cambio). | Solo al vaciarla durante el mantenimiento. | **Pila** | **Lista:** no se busca ni se extrae ninguna moneda intermedia de la hucha; solo se acumulan hasta que el técnico la vacía. |
| **Dígitos del panel de código** (teclado `0-9` y botón de borrar último) | Al pulsar una tecla numérica `0-9` (máximo 2 dígitos para `XY`). | El último dígito al pulsar *"borrar último dígito"* (`desapilar`), o todos al cancelar/confirmar (`limpiar`). | **Pila** | **Cola:** al borrar eliminaría el primer dígito (`X`, la fila) en lugar del último pulsado (`Y`, la columna).<br>**Lista:** no se editan dígitos intermedios. |

### Extensiones implementadas (Fase 5)

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Pago con tarjeta** *(Extensión 1)* | Al marcar el código `XY` en el teclado una primera vez (`iniciarPagoConTarjeta`) y volver a marcarlo como segunda confirmación (`confirmarPagoConTarjeta`), procesando la respuesta del terminal (`aprobado`, `rechazado`, `tiempo_agotado`). | No se acumula saldo; tras validar la coincidencia de los códigos y el estado final, se dispensa el producto (si `aprobado`) o se cancela sin cargo. | **Objeto de estado (`PagoTarjeta`) + `Pila` (`TecladoCodigo`)** | **Cola o Lista dedicada:** en cada operación presencial solo existe una transacción de tarjeta activa a la vez, mientras que la doble confirmación reutiliza de forma natural la `Pila` del teclado para introducir y validar ambos códigos. |
| **Historial de ventas** *(Extensión 2)* | Al completar con éxito una compra en efectivo o con tarjeta aprobada, agregando un `RegistroVenta` al final. | No salen; se recorren secuencialmente de inicio a fin para imprimir el historial y calcular la recaudación total por método de pago. | **Lista** (de `RegistroVenta`) | **Pila / Cola:** consultar el historial o sumar los importes obligaría a vaciar todos los registros a una estructura auxiliar para no perderlos; la `Lista` permite lecturas repetidas sin destruir los datos. |
| **Menú por categorías en pantalla** *(Extensión 3)* | Al configurar la jerarquía binaria del catálogo (`CategoriaMenu`: nombre de categoría y `Lista` de códigos de canal) mediante `NodoArbol`. | No salen; se recorre el árbol de forma iterativa en preorden, inorden o postorden para mostrar categorías, precios y stock actual. | **`ArbolBinario`** (`NodoArbol` con `izquierdo` y `derecho` + recorridos iterativos con `Pila`) | **Lista plana:** perdería la jerarquía padre-hijo entre categorías generales y subcategorías.<br>**Árbol n-ario:** la especificación del proyecto restringe la estructura arbórea a `ArbolBinario` (`izquierdo` y `derecho`) con recorridos iterativos mediante `Pila`. |

---

## 2. Decisión sobre el Árbol

**¿Tiene sitio el árbol en este modelo?** **Sí.**

* **Justificación:** Aunque en el núcleo la selección directa por código numérico `XY` se resuelve de forma más simple con una **Lista** de canales, el diseño de esta máquina incluye la **Extensión 3 (Menú por categorías en pantalla)**. Para mostrar productos agrupados por niveles (por ejemplo: *Menú Principal -> Bebidas (Bebidas Frías / Bebidas Calientes) y Snacks (Salados / Dulces)*), el **Árbol** es la estructura natural porque refleja la jerarquía padre-hijo sin duplicar la información de los canales.

* **Implementación sin recursión (Fases 3–5):** Para cumplir la restricción de no usar recursión y respetar el diseño obligatorio, se utiliza un **`ArbolBinario`** (`NodoArbol` con enlaces `izquierdo` y `derecho`) cuyos recorridos (`recorrerPreorden`, `recorrerInorden` y `recorrerPostorden`) se ejecutan de forma **iterativa utilizando `Pila`** y devuelven una `Lista` de objetos `CategoriaMenu` para su visualización en pantalla.

---

## 3. Reglas de comportamiento ligadas al modelo

* **Dinero interno en céntimos enteros:** Todos los precios, saldos, monedas y totales recaudados se operan como enteros (`int`) en céntimos (`5, 10, 20, 50, 100, 200`) y solo se formatean a euros al imprimirse por pantalla.

* **Código inexistente o falta de cambio (efectivo):** Se cancela el pedido, se devuelve el efectivo ingresado y se muestra un mensaje breve con la causa (si el plan de cambio voraz no puede completarse, los tubos no se modifican previamente; ante fallos internos o falta de efectivo para devolver, se muestra *"Por favor probar más tarde"*).

* **Error o atasco al dispensar (o canal agotado):** Se cancela el pedido, no se descuenta unidad de la `Pila` del canal y se devuelve el dinero ingresado (o se anula el cargo si el pago era con tarjeta). Ante fallo mecánico simulado se imprime *"Por favor probar más tarde"*.

* **Pago con tarjeta (Extensión 1 - Fase 5):** No mueve monedas de los tubos de cambio (y si había efectivo previo insertado, lo devuelve antes de iniciar el pago con tarjeta). Exige doble confirmación del código `XY` en el teclado (`TecladoCodigo`), maneja los estados `pendiente`, `aprobado`, `rechazado` y `tiempo_agotado`, y solo dispensa el producto y registra la venta si los códigos coinciden y el terminal responde `aprobado`.
# Reto 006 - Máquinas expendedoras (Daniel Mora)

Modelo de las máquinas de la -2 con las estructuras vistas: listas, pilas, colas y un árbol para el menú. Primero se observa, luego la tabla de modelado y, al final, el código.

## Fase 1: observar

```
 ┌─────────────────────────────┐
 │ [33] [45] [23] [12]  ...    │  ← canales (espirales), cada uno con UN producto y un código
 │  ▓    ▓    ▓    ·           │     la unidad de delante es la que cae
 │  ▓    ▓    ▓                │     al reponer, el técnico mete las nuevas por detrás
 │  ▓         ▓                │
 ├─────────────────────────────┤   ┌──────────┐
 │ pantalla: saldo / mensajes  │   │ ranura   │ → monedas insertadas (quedan "en espera")
 │ teclado: código, CANCELAR   │   │ CANCELAR │ → devuelve lo insertado
 ├─────────────────────────────┤   └──────────┘
 │ tubos de cambio: 2€ 1€ 50 20 10 5   (uno por valor, con tope)
 │ cajón de recaudación: lo que no cabe en los tubos
 │ bandeja: producto + cambio
 └─────────────────────────────┘
```

- **Qué se guarda y en qué orden se repone:** cada canal tiene un solo producto. La unidad que cae es la de delante; el técnico repone por detrás, así que lo repuesto ayer sale antes que lo de hoy.
- **Al insertar una moneda:** la pantalla suma el saldo. Si la moneda no es válida (1 o 2 céntimos, por ejemplo), cae directamente a la bandeja.
- **Al pulsar cancelar:** se devuelve lo insertado.
- **Sin cambio:** la pantalla pide "importe exacto" y no vende.
- **Producto agotado / código que no existe:** muestra un aviso y el saldo se queda en la pantalla. No se pierde.
- **Deducido (no se ve desde fuera):** las monedas del cambio se guardan separadas por valor en tubos con un tope; cuando un tubo está lleno, la moneda tiene que ir a otro sitio (el cajón de recaudación) del que ya no sale cambio.

## Fase 2: la tabla de modelado

| Qué se guarda                                    | Cómo entra                                                   | Cómo sale                                                                     | Estructura elegida                                                                                                  | Alternativa descartada y por qué                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------ | ------------------------------------------------------------ | ----------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Unidades de un canal                             | Por detrás, al reponer                                       | Por delante, al vender                                                        | **Cola** (`Cola<Unidad>` en `Canal`)                                                                                | **Pila**: saldría antes la unidad repuesta hoy y la de ayer se quedaría al fondo (y caducaría). Rompe la regla "lo repuesto hoy no sale antes que lo de ayer".                                                                                                                                                                                    |
| Monedas insertadas en la operación en curso      | Una a una, por la ranura                                     | Al **cancelar**: todas de vuelta al usuario. Al **vender**: todas a los tubos | **Pila** (`monedasInsertadas` en `Maquina`)                                                                         | **Un entero `saldo` solo**: dice cuánto dinero hay, pero no qué monedas son, así que al cancelar no se podrían devolver las mismas ni saber a qué tubo va cada una. **Cola**: funcionaría igual (siempre se vacía entera), pero solo hace falta un extremo y el orden no aporta nada.                                                             |
| Monedas de un tubo de cambio (un valor)          | Por arriba, al confirmar una venta o cuando carga el técnico | Por el mismo extremo, al dar cambio                                           | **Pila** (`Pila<Integer>` en `TuboMonedas`) con capacidad                                                           | **Cola**: el tubo real suelta por abajo, pero todas las monedas de un tubo son idénticas, así que el orden no cambia nada; la pila usa un solo extremo y es más simple. **Contador `int`**: daría el número, pero el reto pide que el cambio salga de monedas que existen. Con la pila, cada moneda que sale es una que entró.                    |
| Los tubos (uno por valor: 2€, 1€, 50, 20, 10, 5) | Fijos al fabricar la máquina                                 | No salen; se consultan por valor                                              | **Array** `TuboMonedas[6]` en `Monedero`                                                                            | **Lista**: su ventaja (crecer, decrecer, quitar del medio) no se usa: los seis valores no cambian nunca. El array da acceso directo por posición.                                                                                                                                                                                                 |
| Cajón de recaudación                             | Moneda que llega a un tubo lleno: cae encima de las demás    | Solo lo vacía el técnico. **Nunca** sale para dar cambio                      | **Pila** (`cajonRecaudacion` en `Monedero`)                                                                         | **Cola o lista**: no se recorre ni se consulta por el medio; solo se acumula. Meterla en el tubo estaría mal: superaría la capacidad y se usaría para cambio.                                                                                                                                                                                     |
| Canales de la máquina                            | Los instala el técnico                                       | No salen; se buscan por código al pulsar                                      | **Lista** (`Lista<Canal>` en `Maquina`)                                                                             | **Árbol binario de búsqueda por código**: buscaría en tiempo logarítmico, pero una máquina tiene unas pocas decenas de canales y el recorrido lineal es inmediato. No compensa la complejidad (además habría que mantenerlo equilibrado). **Array**: también serviría; se prefiere la lista porque no obliga a fijar un número máximo de canales. |
| *Ext. 1* · Pago con tarjeta en curso             | Al acercar la tarjeta                                        | Se resuelve en el momento: aprobado, rechazado o tiempo agotado               | **Ninguna**: un atributo `estado` en `Datafono`                                                                     | **Cola de pagos pendientes**: la máquina atiende a una persona cada vez, así que nunca hay dos pagos esperando. No mueve monedas.                                                                                                                                                                                                                 |
| *Ext. 2* · Historial de ventas                   | Al final, tras cada venta                                    | Se consulta entero, en orden, **sin borrarlo**                                | **Lista** (`historialVentas` en `Maquina`)                                                                          | **Cola**: guarda el mismo orden, pero para leerla hay que desencolar y el historial se pierde. **Pila**: mostraría primero la última venta y además también se vacía al leerla.                                                                                                                                                                   |
| *Ext. 3* · Menú por categorías                   | El técnico crea categorías y cuelga productos de ellas       | Se recorre entero para pintar la pantalla                                     | **Árbol** n-ario (`Arbol`: primer hijo / siguiente hermano), recorrido en preorden **con una pila** (sin recursión) | **Lista de canales con un campo "categoría"**: para pintar cada categoría hay que recorrer todos los canales, y no admite subcategorías (Bebidas → Frías / Calientes). El menú es una jerarquía, y eso es justo lo que representa un árbol.                                                                                                       |

### ¿Tiene sitio el árbol?

- **En el núcleo, no.** El candidato era un árbol de búsqueda de canales por código. Con unas pocas decenas de canales, la lista basta y es más fácil de explicar (regla 3: un modelo pequeño y defendible).
- **En la extensión 3, sí.** El menú por categorías es una jerarquía (pantalla → categorías → productos). Ahí la forma de los datos ya es un árbol.

## Fase 3: el núcleo

Cada estructura aparece en el código con el mismo nombre que en la tabla. Las estructuras son propias (`Cola`, `Pila`, `Lista`, `Arbol`), con el nodo como clase privada interna, sin colecciones de Java y sin recursión.

| Clase                          | Qué hace                                                    |
| ------------------------------ | ----------------------------------------------------------- |
| `Cola`, `Pila`, `Lista`        | Estructuras de la asignatura (nodos enlazados)              |
| `Arbol`                        | Menú por categorías; recorrido iterativo con `Pila`         |
| `Unidad`, `Canal`              | Un canal = código + producto + precio + `Cola<Unidad>`      |
| `TuboMonedas`                  | Un valor + capacidad + `Pila<Integer>`                      |
| `Monedero`                     | Array de 6 tubos + cajón (`Pila`) + cálculo del cambio      |
| `Maquina`                      | Insertar, seleccionar, cancelar, pagar con tarjeta          |
| `Venta`, `Tarjeta`, `Datafono` | Extensiones 1 y 2                                           |
| `Formato`                      | Escribir euros y monedas                                    |
| `Ejemplo`                      | Ejecuta el núcleo, los casos de la fase 4 y las extensiones |

**Nombres** (convención de `prg1/documentos/nombresVariables.md` y `nombresMetodos.md`): variables con sustantivos del dominio en camelCase y sin abreviar (`saldoEnCentimos`, `planCambio`, `importeRestante`, `canalElegido`, `nodoActual`); métodos que empiezan por un verbo en infinitivo (`seleccionarProducto`, `planificarCambio`, `contarElementos`, `dispensarUnidad`); getters `getX` (`getPrecioEnCentimos`); booleanos con es/está/tiene/puede (`estaLleno`, `estaAgotado`, `tieneCodigo`, `puedeCubrir`, `haEntradoEnTubo`); constantes en mayúsculas (`VALORES_ADMITIDOS`, `TIEMPO_AGOTADO`, `SIN_CANAL`).

**Cómo se vende (en `Maquina.seleccionarProducto`):**
1. Se busca el canal en la lista. Si no existe o está agotado, se avisa y el saldo se conserva.
2. Si el saldo no llega, se piden más monedas.
3. Se calcula el **plan de cambio sin mover nada**: monedas de los tubos + las insertadas que **cabrían** en su tubo (las que irían al cajón no cuentan).
4. Si no hay plan, se rechaza la venta y el saldo se conserva.
5. Si hay plan: las insertadas pasan a los tubos (o al cajón si el tubo está lleno), sale la unidad más antigua de la cola y se sacan de los tubos las monedas del plan.

Todo o nada: hasta el paso 5 no se toca ninguna estructura, así que una venta rechazada no deja la máquina a medias.

## Fase 4: casos límite

| Caso                          | Decisión                                                                              | Por qué                                                                                                                                           |
| ----------------------------- | ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| Saldo insuficiente            | **Se piden más monedas**; el saldo se conserva                                        | Es lo que hace la máquina real, y rechazar obligaría a volver a meterlo todo.                                                                     |
| Canal agotado                 | **No se dispensa nada**, se imprime "AGOTADO" y el saldo se conserva para elegir otro | El usuario no ha hecho nada mal; si quiere el dinero, cancela.                                                                                    |
| Código inexistente            | **El saldo no se pierde**                                                             | Igual que el anterior: un error al teclear no debe costar dinero.                                                                                 |
| Sin monedas para el cambio    | **Se rechaza la venta** y el saldo se conserva: importe exacto o cancelar             | Vender sin dar el cambio sería quedarse dinero del usuario. Con importe exacto sí vende (se ve en la salida).                                     |
| Tubo de monedas lleno         | La moneda va al **cajón de recaudación** y no se usa para cambio                      | Respeta la capacidad del tubo. El cálculo del cambio ya no la cuenta.                                                                             |
| Cancelar a mitad de operación | Se devuelven **las mismas monedas** que se insertaron                                 | Siguen en la pila `monedasInsertadas` y todavía no han ido a los tubos, así que no hace falta calcular cambio ni hay riesgo de no poder devolver. |

Extra: una moneda no admitida (1 o 2 cént.) no suma saldo y se devuelve en el momento.

La salida completa de cada caso está en [`salida.txt`](salida.txt).

### 2Think: "la moneda mayor que quepa primero"

**Sí falla teniendo monedas suficientes.** Ejemplo (se ejecuta en `Ejemplo.pensarCambioVoraz`):

- Tubos: 1 × 0,50 € y 3 × 0,20 €. Ninguna de 0,10 €. Hay que devolver **0,60 €**.
- Voraz: coge 0,50 €, faltan 0,10 € y no hay → "sin cambio".
- Pero 0,20 + 0,20 + 0,20 = 0,60 € sí era posible.

**¿Importa en esta máquina?** Poco:
- Con los valores del euro (5, 10, 20, 50, 100, 200) y **tubos con monedas suficientes**, el método voraz siempre da la solución con menos monedas. Solo falla cuando un tubo pequeño se queda vacío o casi.
- El fallo es **seguro**: la máquina rechaza la venta y no pierde ni se queda dinero. El peor caso es que el usuario tenga que meter el importe exacto.
- Arreglarlo del todo exige probar combinaciones (vuelta atrás), algo más complejo y fuera de lo visto. Se acepta el voraz y se deja documentado.

## Fase 5: extensiones

Las tres, en orden, y cada una con su fila en la tabla:

1. **Pago con tarjeta** (`Datafono`, `Tarjeta`): estados `ESPERANDO RESPUESTA` → `APROBADO` / `RECHAZADO` / `TIEMPO AGOTADO`. Solo se dispensa si se aprueba. No mueve ninguna moneda (el monedero sale igual antes y después).
2. **Historial de ventas** (`Lista<Venta>`): guarda canal, producto, precio y medio de pago, en orden de venta.
3. **Menú por categorías** (`Arbol`): Bebidas / Snacks con sus productos, pintado con un recorrido en preorden sin recursión.

## Nota final

**¿Qué decisión de modelado se cambió al implementar?**

Al principio las monedas insertadas iban **directamente a los tubos**, como parece que hace la máquina real, y el saldo era solo un número. Al implementar aparecieron dos problemas:

1. **Cancelar:** si las monedas ya estaban en los tubos, había que devolver el saldo "como cambio", y podía no haber monedas para hacerlo. Además, una moneda que había caído al cajón (tubo lleno) ya no se podía devolver.
2. **Calcular el cambio antes de vender:** para saber si hay cambio hay que contar con las monedas que acaba de meter el usuario, pero sin moverlas todavía, por si al final la venta se rechaza.

Por eso se añadió la fila **"monedas insertadas en la operación en curso" → Pila**. Las monedas esperan ahí hasta que la venta se confirma: cancelar devuelve exactamente esas monedas y el plan de cambio se calcula antes de tocar nada (todo o nada). Contar las monedas insertadas sin perderlas se hace pasándolas a una pila auxiliar y volviéndolas a apilar.

**¿Cuál se mantuvo aunque costara?**

- **La Lista para los canales en lugar de un árbol de búsqueda.** Buscar un código obliga a recorrer la lista desde el principio (coste lineal), y con `obtenerEnPosicion(posicion)` cada paso vuelve a recorrer desde la cabeza. Se mantuvo porque una máquina tiene pocas decenas de canales y el modelo queda más pequeño y fácil de defender. El árbol se reservó para donde la forma de los datos es de verdad jerárquica: el menú.
- **El cambio voraz**, sabiendo que falla en casos como el del 2Think. Se mantuvo porque falla de forma segura y la alternativa es mucho más compleja.
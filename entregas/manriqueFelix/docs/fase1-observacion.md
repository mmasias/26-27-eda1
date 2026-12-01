# Máquinas expendedoras (la -2)

> **Nota sobre los diagramas:** Se usa **Mermaid** en lugar de PlantUML porque GitHub lo renderiza directamente en el Markdown sin tener que exportar imágenes aparte.

## Fase 1: Observación

### 1. Qué hay dentro y cómo se repone
- **Canales:** Cada canal tiene un código (`33`, `45`, `23`...), un precio y guarda unidades de un solo producto en fila.
- **Reposición:** Los productos nuevos entran por atrás y al comprar sale siempre el de delante (el más antiguo).

```mermaid
graph LR
    A[Reposición] -->|Entra por atrás| B[Producto nuevo]
    B --> C[Producto intermedio]
    C --> D[Producto más antiguo]
    D -->|Sale al comprar| E[Bandeja de entrega]
```

- **Monedas:** Se aceptan de `5c`, `10c`, `20c`, `50c`, `1€` y `2€`. Las monedas para cambio se guardan separadas por valor en tubos con límite. Si un tubo está lleno, la moneda va a una caja aparte y no se usa para dar cambio.

```mermaid
graph LR
    A[Usuario mete moneda] --> B[Monedas en curso]
    B -->|Si cancela| C[Bandeja de devolución]
    B -->|Si compra y hay hueco| D[Tubos de cambio]
    B -->|Si compra y tubo lleno| E[Caja sobrante]
    D -->|Dar cambio| C
```

### 2. Qué pasa al comprar, cancelar o cuando falla algo
- Al meter monedas se acumula el saldo.
- Si se pulsa cancelar, se devuelven las monedas metidas.
- Si el código no existe, el canal está vacío o falta dinero, la máquina avisa en pantalla pero **no borra el saldo**.
- Si no hay monedas suficientes en los tubos para dar el cambio, se cancela la compra y se devuelve lo insertado.

```mermaid
graph TD
    A([Esperando acción]) -->|Meter moneda: suma saldo| A
    A -->|Cancelar| B[Devuelve monedas]
    A -->|Elegir código| C{¿Existe y hay stock?}
    C -->|Sí| D{¿Alcanza el saldo?}
    C -->|No| E[Aviso en pantalla, mantiene saldo]
    D -->|Sí| F{¿Hay cambio?}
    D -->|No| E
    E --> A
    F -->|Sí| G[Suelta producto y cambio]
    F -->|No| H[Sin cambio, devuelve monedas]
```
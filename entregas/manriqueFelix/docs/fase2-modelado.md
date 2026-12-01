# Fase 2: Tabla de modelado

## 1. Estructuras elegidas

| Qué se guarda | Cómo entra | Cómo sale | Estructura elegida | Alternativa descartada y por qué |
| :--- | :--- | :--- | :--- | :--- |
| **Canales de la máquina** (`33`, `45`, `23`...) | Al configurar la máquina | Búsqueda por código cuando el usuario elige un producto | **Lista** (`ListaCanales`) | **Cola o Pila:** solo dejan mirar un extremo; habría que sacar y volver a meter canales solo para buscar el código elegido. |
| **Unidades de un canal** | Por atrás, al reponer | Por delante, al comprar | **Cola** (`ColaProductos`) | **Pila:** saldría antes la unidad recién repuesta, incumpliendo la regla de que lo más antiguo debe salir primero. |
| **Tubos de cambio** (uno por valor: `5c`, `10c`, `20c`, `50c`, `1€`, `2€`, con tope máximo) | Por arriba, al aceptar el pago o recargar (si no está lleno) | Por arriba, al devolver cambio | **Pila** (`PilaMonedas`) | **Lista:** permite meter o sacar por el medio, algo que no tiene sentido en un tubo físico donde todas las monedas valen lo mismo y solo se accede por arriba. |
| **Monedas en curso** (insertadas antes de confirmar compra) | Por arriba, conforme el usuario las mete | Se vacían todas al cancelar o al pasar el pago a los tubos/caja | **Pila** (`PilaMonedas`) | **Cola:** también funcionaría, pero obliga a mantener punteros a ambos extremos cuando el orden de devolución al cancelar no importa; una Pila es más simple. |
| **Caja sobrante** (monedas que llegan a un tubo ya lleno) | Por arriba, cuando el tubo de su valor está al límite | Solo al vaciar la caja (no salen para dar cambio) | **Pila** (`PilaMonedas`) | **Lista o Cola:** no hace falta buscar monedas concretas ni respetar orden de llegada para vaciar la caja. |

## 2. ¿Tiene sitio el Árbol en este modelo?

- **En el núcleo obligatorio: No.** Los canales se identifican con códigos directos (`33`, `45`, `23`...) sin una jerarquía entre ellos, y una máquina tiene pocos canales. Guardarlos en una `Lista` es directo y evita la complejidad extra de construir y mantener un árbol sin ganar nada a cambio.
- **Si se añadiera la extensión de menú por categorías: Sí.** Ahí los datos sí tienen jerarquía (Menú → Bebidas / Snacks → Frías / Calientes → Canales), por lo que un árbol sería la estructura natural.

## 3. Esquema de relaciones entre estructuras

```mermaid
graph TD
    M[MaquinaExpendedora] --> LC[ListaCanales]
    LC --> C[Canal]
    C --> CP[ColaProductos]
    M --> T["Tubos de cambio x6 (PilaMonedas)"]
    M --> E["Monedas en curso (PilaMonedas)"]
    M --> B["Caja sobrante (PilaMonedas)"]
```
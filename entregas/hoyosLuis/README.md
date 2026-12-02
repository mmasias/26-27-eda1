# Reto 006 - Máquinas expendedoras

El dinero lo puse en céntimos (200 = 2 €).

## Fase 1: observación

```
 +-----------------------+--------------+
 |  [12]   [23]   [33]   |   pantalla   |
 |  [45]   [..]   [..]   |   teclado    |
 |                       |  ranura (o)  |
 |                       |  [cancelar]  |
 |   [  cajón salida  ]  | [devolución] |
 +-----------------------+--------------+

  canal 33:  [hoy] [hoy] [ayer] -> cae          tubo 0,20:  | 20 | <- entra / sale
                                                            | 20 |
  1 y 2 cént. -> devolución                                 +----+  fondo cerrado
  cancelar    -> mis mismas monedas
  tubo lleno  -> hucha
```

## Fase 2: modelo

```mermaid
flowchart LR
    R([Reponedor]) -- "por detrás" --> C["Canal<br/>COLA unidades"]
    C -- "por delante" --> S([Cajón salida])

    U([Cliente]) -- moneda --> M["monedasInsertadas<br/>PILA"]
    M -- cancelar --> U
    M -- venta --> T["tubos<br/>LISTA de Tubo"]
    T --> P["Tubo<br/>PILA con capacidad"]
    P -- "lleno" --> H["hucha<br/>int"]
    P -- cambio --> U
```

|Qué se guarda|Entra|Sale|Estructura|Descartada|
|-|-|-|-|-|
|Unidades de un canal|Por detrás|Por delante|Cola|Pila: lo de hoy taparía lo de ayer|
|Monedas de un tubo|Por arriba|Por arriba|Pila (capacidad)|Cola: el tubo tiene una sola boca|
|Monedas del cliente|Una a una|Todas: a tubos o de vuelta|Pila|`int saldo`: no sabría qué monedas devolver|
|Canales|Al montar|Se recorren por código|Lista|Árbol: pocos canales, no gana nada|
|Tubos|Al montar, 2 € → 5 cént.|Se recorren en ese orden|Lista|6 variables: código repetido|
|Hucha|Moneda a tubo lleno|Solo el técnico|`int`|Pila: no se reutilizan|

Árbol: no. Solo tendría sentido en el menú por categorías (extensión no hecha).

## Fase 3: clases

```mermaid
classDiagram
    direction LR
    class Maquina {
        -Lista~Canal~ canales
        -Lista~Tubo~ tubos
        -Pila~Integer~ monedasInsertadas
        -int saldo
        -int hucha
        +insertarMoneda(valor)
        +seleccionar(codigo)
        +cancelar()
        +hayCambio(importe) boolean
        -pagarConTubos(importe, sacar) int
    }
    class Canal {
        -int codigo
        -int precio
        -Cola~Integer~ unidades
        +reponer(cantidad, dia)
        +dispensar() int
    }
    class Tubo {
        -int valor
        -int capacidad
        -Pila~Integer~ monedas
        +guardar()
        +sacar() int
        +estaLleno() boolean
    }
    Maquina "1" o-- "*" Canal
    Maquina "1" o-- "6" Tubo
    Canal ..> Cola
    Tubo ..> Pila
    Maquina ..> Lista
    Maquina ..> Pila
```

```
javac *.java
java -ea Ejemplo
```

## Fase 4: casos límite

```mermaid
flowchart TD
    A([Pulsa código]) --> B{¿Existe?}
    B -- no --> B1[/"Código inexistente<br/>saldo se conserva"/]
    B -- sí --> C{¿Quedan unidades?}
    C -- no --> C1[/"Agotado<br/>saldo se conserva"/]
    C -- sí --> D{¿Saldo alcanza?}
    D -- no --> D1[/"Faltan X €<br/>saldo se conserva"/]
    D -- sí --> E{"¿Hay cambio?<br/>(solo tubos previos)"}
    E -- no --> E1[/"Rechaza<br/>devuelve lo insertado"/]
    E -- sí --> F[Dispensa la unidad más vieja]
    F --> G{¿Tubo lleno?}
    G -- sí --> G1[Moneda a la hucha]
    G -- no --> G2[Moneda al tubo]
    G1 --> H[Da el cambio]
    G2 --> H

    X([Cancelar]) --> X1[/"Devuelve las mismas monedas"/]
```

Salida de cada caso: [`SALIDA.txt`](SALIDA.txt)

## 2Think

```
 Tubos: [50 x1] [20 x3]      Cambio: 60

 Mayor primero:  50 -> faltan 10 -> no hay
 Posible:        20 + 20 + 20
```

Sí falla, y en la máquina importa porque los tubos se vacían. Lo acepto: lo peor que pasa es que no vende, nunca da mal el cambio.

## Nota final

- Cambié: el saldo iba a ser un `int`, pero al hacer cancelar vi que tenía que devolver las mismas monedas, así que puse una pila.
- Cambié: antes sacaba el cambio de una vez, ahora primero miro si hay (`hayCambio`) y después lo saco.
- Mantuve: el tubo como pila con capacidad aunque bastaba un contador, porque así es el tubo de verdad.
- Mantuve: la moneda más grande primero aunque a veces falla.

Extensiones: ninguna, preferí un núcleo pequeño y defendible.

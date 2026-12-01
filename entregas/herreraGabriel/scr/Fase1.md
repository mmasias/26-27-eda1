# Fase 1
 
## Que se guarda dentro
 
```
   FRENTE (cristal)
 +---------------------------+
 | [33] Agua      1,00e      |   cada canal = un solo producto
 |  ( )( )( )( ) <- reponer  |   el de delante cae al vender
 | [45] Chocolatina 1,40e    |
 |  ( )( )( )( ) <- reponer  |
 | [23] Patatas   1,20e      |
 |  ( ) . . . .              |
 +---------------------------+
 | [ teclado ]  [ ranura ]   |
 | [CANCELAR]   [bandeja $]  |
 +---------------------------+
```
 
- Varios **canales**, cada uno con un **codigo** (33, 45, 23...), un **producto** y un **precio**.
- Al vender sale **el de delante**.
- El reponedor **mete por detras** y empuja lo viejo hacia delante, para que lo de ayer salga antes que lo de hoy (si no, se le caduca).
- Dentro hay **dinero para dar cambio**, separado por tipo de moneda. Se deduce porque el cambio sale con monedas concretas y a veces la maquina avisa de "importe exacto".
- Hay un sitio donde acaba el **dinero que sobra** y solo lo saca el operador (la recaudacion).
```
 tubos de cambio (uno por valor)      cajon (recaudacion)
   2e  1e  50c 20c 10c 5c
   |o| |o| |o| |o| |o| |o|            \ o o o /
   |o| |o| | | |o| |o| | |             \_o_o_/
   |o| | | | | |o| | | | |   lleno -> cae aquí
   v   v   v   v   v   v
   salen por abajo hacia la bandeja
```
 
## Al insertar una moneda y al pulsar cancelar
 
- Al meter una moneda, la pantalla **suma el saldo**. Las monedas que no valen (1 y 2 centimos) **salen solas** por la bandeja.
- Mientras no se compra, la moneda **se queda retenida**, todavia no es de la maquina.
- Al pulsar **cancelar**, devuelve **lo insertado** y el saldo vuelve a 0.
## Que pasa si
 
<div align=center>

|Situacion|Lo que se ve|
|-|-|
|No hay cambio|Aviso tipo "importe exacto". No vende y devuelve el dinero|
|Producto agotado|Aviso de agotado. No sale nada y **el saldo sigue ahi**|
|Codigo no existe|Aviso de codigo incorrecto. **El saldo sigue ahi**|
|Falta dinero|Muestra el precio y espera mas monedas|
 
</div>

## Que importa y que no
 
<div align=center>

|Importa|No importa|
|-|-|
|Orden de las unidades dentro del canal|Como gira la espiral, motores, sensores|
|Precio y codigo de cada canal|Colores, marca, luces de la maquina|
|Cuantas monedas de cada valor hay y cuantas caben|Como se reconoce una moneda falsa|
|Saldo de la operacion actual|Billetes y tarjetas (no estan en el nucleo)|
|Fecha de reposicion / caducidad|Temperatura, publicidad de la pantalla|
 
</div>
 
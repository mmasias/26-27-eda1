# Fase 4: casos límite
 
Se ejecutan con ` CasosLimite`.
 
<div align=center>

|Caso|Pregunta|Decision|Lo que deberia imprimir el programa|
|-|-|-|-|
|Saldo insuficiente|Se pide mas dinero o se rechaza?|**Se pide mas.** El saldo se conserva y se puede seguir insertando o cancelar|`Precio 1,00e, saldo 0,70e. Faltan 0,30e. Inserte mas o cancele.`|
|Canal agotado|Que se devuelve y que se imprime?|**No sale nada y no se devuelve nada**: el saldo se queda para elegir otro codigo o cancelar|`Patatas AGOTADO. No sale nada. Se conserva el saldo: 1,20e`|
|Codigo inexistente|Se pierde el saldo?|**No.** Se conserva|`Codigo 99 inexistente. Se conserva el saldo: 1,00e`|
|Sin monedas para el cambio|Se vende igualmente o se rechaza?|**Se rechaza y se devuelve lo insertado.** Vender igualmente seria quedarse con dinero del cliente|`No hay monedas para dar 1,00e de cambio. Venta rechazada.` / `Devuelve las mismas monedas insertadas: 2,00e`|
|Tubo de monedas lleno|A donde va la moneda que sobra?|**Al cajon** (`cajon`, pila). Cuenta para la venta, pero ya no se puede usar como cambio|`Tubo de 0,50e lleno: la moneda cae al cajon.`|
|Cancelar a mitad de operacion|Con que monedas se devuelve el saldo?|**Con las mismas que se insertaron**, sacadas de `retenidas`. No se tocan los tubos, asi que devolver siempre es posible|`Devuelve las mismas monedas insertadas: 0,10e 0,20e 0,50e`|
 
</div>
Casos extra que también se ejecutan:
 
- **Moneda no aceptada** (2 centimos): sale por la bandeja y no suma saldo.
- **Lo repuesto hoy no sale antes que lo de ayer**: se reponen 2 aguas el dia 1 y 2 el dia 2. Las dos primeras ventas dan las del dia 1 y la tercera ya da una del dia 2.
- **Cancelar dos veces**: la segunda vez responde `No hay saldo que devolver.`

## 2Think: "la moneda mayor que quepa primero"
 
**Si, falla teniendo monedas suficientes.** El caso esta en la salida:
 
- Chocolatina a 1,40e, se paga con 2,00e, asi que el cambio es 0,60e.
- En los tubos hay **1 moneda de 50c y 3 de 20c**, y ninguna de 10c.
- El metodo coge primero la de 50c. Quedan 10c y no hay monedas de 10c, asi que falla y rechaza la venta.
- Pero **20c + 20c + 20c = 60c** era una solucion valida.

 
**Importa en una maquina asi?** Poco:
 
- Solo pasa cuando algun tubo pequeño se ha vaciado. El reponedor rellena los tubos y es raro llegar a ese punto.
- Cuando pasa, el error es "seguro": la maquina rechaza la venta y devuelve el dinero. Nunca da un cambio mal.
- Una busqueda que pruebe todas las combinaciones cuesta mas y complica el codigo para un caso raro.
Se mantiene el metodo simple
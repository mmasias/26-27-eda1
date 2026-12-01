# Fase 5
 
## Extensiones añadidas
 
 
<div align=center>

|Que se guarda|Nombre en el codigo|Como entra|Como sale|Estructura elegida|Alternativa descartada y por que|
|-|-|-|-|-|-|
|Registro de ventas|`ventas` (`ListaVentas`, en `Maquina`)|Al final, una por cada venta|No sale. El operador lo lee entero sin borrarlo (`informeVentas`)|**Lista**|**Cola**: para leerla habria que desencolar y se perderia el registro. **Pila**: mostraria las ventas al reves y tambien se perderia al leer|
 
</div>

- **Retirar caducados** (`retirarCaducados`): no necesita estructura nueva. Como `unidades` es una cola, las mas viejas estan siempre delante, asi que basta con sacar por delante mientras la primera este caducada. Con una pila las caducadas quedarian al fondo, debajo de las nuevas.
- **Vaciar el cajon** (`vaciarCajon`): desapila `cajon` entero y suma lo recaudado.
- **Pasar de dia** (`pasarDia`): avanza el dia para poder probar la reposicion y la caducidad.
Ninguna extension obligo a cambiar las estructuras del nucleo: se ha ampliado sin romper.
 
## Nota final
 
 
Al principio el cambio se iba a calcular contando tambien las monedas que el cliente acababa de meter: primero pasarian a los tubos y luego se calcularia el cambio. Al implementarlo aparecio un problema: si despues no habia cambio, habia que deshacer, y las monedas que ya hubieran caido al `cajon` no se pueden recuperar una a una.
 
Se cambio a **calcular el cambio solo con lo que ya habia en los tubos antes de la venta**. Las monedas insertadas siguen en `retenidas` hasta confirmar. Si hay cambio, pasan a los tubos (o al cajon). Si no, se devuelven tal cual. Asi la venta es "todo o nada" y nunca queda a medias.
 
**Cual se mantuvo aunque costara?**
 
**Devolver las mismas monedas al cancelar** (pila `retenidas`). Habria sido mas facil guardar solo el saldo como un entero y devolverlo con monedas de los tubos, como hacen muchas maquinas reales. Se mantuvo la pila porque:
 
- Devolver siempre es posible: no depende de que haya cambio.
- El cliente recupera exactamente lo que metio.
- Responde de forma directa a la pregunta de la fase 4 "con que monedas se devuelve?".
El coste: hace falta una estructura mas y la regla de "el cambio solo con lo de antes". Por esa regla, a veces se rechaza una venta que se podria haber hecho usando la moneda recien insertada.
 
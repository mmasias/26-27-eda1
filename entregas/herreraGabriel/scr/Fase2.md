# Fase 2
 
<div align=center>

|Que se guarda|Nombre en el codigo|Como entra|Como sale|Estructura elegida|Alternativa descartada y por que|
|-|-|-|-|-|-|
|Unidades de un canal|`unidades` (`ColaProductos`, en `Canal`)|Por atras, al reponer|Por delante, al vender|**Cola**|**Pila**: saldria antes la unidad mas nueva y la de ayer se quedaria dentro hasta caducar. **Lista**: deja sacar del medio, cosa que la maquina no puede hacer|
|Canales de la maquina|`canales` (`ListaCanales`, en `Maquina`)|Al instalar la maquina, uno detras de otro|No salen. Se recorren para buscar por codigo|**Lista**|**Arbol binario de busqueda** por codigo: buscaria mas rapido, pero hay pocos canales (unas decenas), casi nunca cambian y una lista se recorre sin coste apreciable. **Cola/Pila**: para mirar un canal habria que sacar los demas|
|Monedas de un tipo para el cambio|`monedas` (`ColaMonedas`, en `Tubo`)|Por arriba, al cobrar o al cargar el operador|Por abajo, al dar cambio|**Cola**|**Pila**: daria el mismo resultado, porque dos monedas del mismo valor son iguales. Se elige cola porque es lo que se ve en el tubo: entra por un lado y sale por el otro|
|Tubos de cambio (uno por valor)|`tubos` (`ListaTubos`, en `Maquina`)|Al construir la maquina, ordenados de mayor a menor valor|No salen. Se recorren en orden para dar el cambio|**Lista**|**Pila**: para usar el tubo de 5c habria que desapilar los de 2e, 1e... y volver a meterlos. **Array**: serviria porque son 6 fijos, pero la lista ya da el recorrido de mayor a menor y deja añadir otro valor sin redimensionar|
|Monedas insertadas en la operacion actual|`retenidas` (`PilaMonedas`, en `Maquina`)|Una a una, al insertar|Todas a la vez: al cancelar vuelven al usuario y al vender pasan a los tubos|**Pila**|**Cola**: funcionaria igual, pero nunca hace falta saber cual entro primero. Cancelar es deshacer lo insertado, y deshacer es LIFO. **Entero (solo el saldo)**: no permitiria devolver las mismas monedas|
|Monedas que llegan a un tubo lleno (recaudacion)|`cajon` (`PilaMonedas`, en `Maquina`)|Caen encima de las demas|Solo el operador, vaciandolo entero|**Pila**|**Cola**: nadie las saca por orden de llegada. **Lista**: no hace falta acceder a una posicion concreta. El cajon es un monton y solo se toca por arriba|
 
</div>

## Tiene sitio el arbol?
 
No, en este modelo no. La unica operacion donde podria ayudar es buscar un canal por su codigo.
 
- Hay pocos canales (una maquina real tiene entre 20 y 60), asi que la diferencia no se nota.
- Los canales se instalan una vez y casi nunca se añaden ni se quitan, asi que no hay inserciones frecuentes que aprovechar.
- No hay ninguna jerarquia real (padre e hijos) en la maquina. Un arbol seria una estructura impuesta, no observada.
Pasaria a tener sentido en otra maquina: cientos de canales, o un sistema central que gestione muchas maquinas y busque productos por codigo constantemente.
 
## Decisiones que salen de la tabla
 
- **El saldo no es una estructura**: es un entero que suma lo que hay en `retenidas`. Se guarda aparte para no tener que vaciar la pila para saber cuanto hay.
- **El precio es del canal, no de la unidad**: en la maquina real el precio esta junto al codigo, no en cada bolsa de patatas.
- **Se cuenta en centimos (`int`)**, no en euros (`double`), para no tener errores de redondeo.
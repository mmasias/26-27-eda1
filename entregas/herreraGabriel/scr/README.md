# Maquinas expendedoras
 
Modelado de una maquina expendedora para el reto-006


## Estructuras 
 
|Estructura|Clase|Nodo|Guarda|Operaciones|
|-|-|-|-|-|
|Cola|`ColaProductos`|`NodoProducto`|`Producto`|`enqueue`, `dequeue`, `peek`|
|Cola|`ColaMonedas`|`NodoMoneda`|`Moneda`|`enqueue`, `dequeue`, `peek`|
|Pila|`PilaMonedas`|`NodoMoneda`|`Moneda`|`push`, `pop`, `peek`|
|Lista|`ListaCanales`|`NodoCanal`|`Canal`|`insertarAlFinal`, recorrido con `getPrimero` y `getSiguiente`|
|Lista|`ListaTubos`|`NodoTubo`|`Tubo`|igual que la anterior|
|Lista|`ListaVentas`|`NodoVenta`|`Venta`|igual que la anterior|
 
## Modelo
 
|Clase|Guarda|
|-|-|
|`Maquina`|`canales` (`ListaCanales`), `tubos` (`ListaTubos`), `retenidas` (`PilaMonedas`), `cajon` (`PilaMonedas`), `ventas` (`ListaVentas`), `saldo`|
|`Canal`|codigo, producto, precio y `unidades` (`ColaProductos`)|
|`Tubo`|valor, capacidad y `monedas` (`ColaMonedas`)|
|`Producto`, `Moneda`, `Venta`|Datos simples|
 

Todos los importes van en centimos: 5, 10, 20, 50, 100 y 200.
 
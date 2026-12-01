¿Qué decisión de modelado se cambió al implementar?
La primera posibilidad considerada fue guardar cada moneda directamente en su tubo al insertarla. Al analizar la cancelación, se vio que esto podía mezclar las monedas del usuario con las que ya tenía la máquina y dificultar la devolución exacta, sobre todo cuando un tubo estaba lleno. El diseño definitivo utiliza una pila provisional. Las monedas solo se distribuyen al confirmar la venta; las que no caben se destinan a recaudación. Antes de modificar los tubos se calcula qué monedas quedarían disponibles y si existe cambio exacto. Así, una compra fallida no modifica las existencias ni la recaudación.



¿Qué decisión se mantuvo aunque costara?
Se mantuvo la cola para las unidades de cada canal. Aunque sería más sencillo almacenar solamente un contador, eso no representaría el orden de reposición. La cola permite identificar cada unidad y comprobar que el lote de ayer se vende antes que el de hoy. También se mantuvieron las estructuras propias para que el comportamiento de cada una sea explícito.
# Nota Final de Modelado e Implementación

## 1. ¿Qué decisión de modelado se cambió al implementar?

En el diseño inicial planteamos que cada moneda introducida por el usuario entrara directamente en su correspondiente tubo de cambio (`Pila`) en el mismo instante en que se insertaba. 

Al comenzar a implementar los casos límite de **cancelación a mitad de operación** y **falta de cambio**, comprobamos que este enfoque contaminaba el estado interno de la máquina: si un tubo estaba lleno y la moneda pasaba al cajón recaudador, o si el usuario pulsaba cancelar tras meter varias monedas, había que deshacer movimientos entre estructuras distintas. Para resolverlo de forma limpia, incorporamos una estructura adicional en la tabla de modelado: una **Pila temporal (`monedasInsertadas`)** que retiene las monedas del cliente hasta que la compra se valida por completo.

## 2. ¿Cuál se mantuvo aunque costara?

Se mantuvo la separación estricta entre la **comprobación del cambio disponible** y la **extracción física de las monedas de los tubos**. 

Aunque habría sido más corto ir desapilando monedas de los tubos a medida que se calculaba el cambio, esto rompía la integridad de los datos si a mitad del proceso se descubría que faltaban 5 o 10 céntimos para completar la devolución. Por ello, mantuvimos el método `calcularCambio` como una simulación previa de solo lectura sobre el tamaño de cada pila, garantizando que los tubos no se modifican hasta tener la certeza absoluta de que la operación puede completarse.

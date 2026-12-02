# Nota final

## Qué cambié al implementar

Al principio el saldo iba a ser solo un número. Cuando llegué a programar el cancelar me di cuenta de que así la máquina tendría que devolver la plata con monedas de los tubos, y si el tubo estaba vacío no podía. Además en la máquina de verdad te devuelven tus mismas monedas. Por eso agregué la pila `monedasInsertadas`, y la puse en la tabla.

Otra cosa que cambié: al principio sacaba las monedas del cambio de una vez, y si a mitad de camino no alcanzaba ya había sacado algunas. Lo separé: primero miro si se puede dar el cambio sin tocar nada y después lo doy. Para no escribir el mismo bucle dos veces hice un método (`pagarConTubos`) que hace las dos cosas según le diga si saca las monedas o no.

## Qué mantuve aunque costara

Que cada tubo sea una pila con capacidad. Como todas las monedas del tubo valen lo mismo, con un contador bastaba y era más fácil. Pero el tubo de verdad funciona así (entra y sale por arriba y tiene un máximo) y con la pila la regla del tubo lleno se ve sola en el código (`estaLleno`).

También dejé lo de dar primero la moneda más grande aunque sé que a veces falla (está en el 2Think). Arreglarlo era mucho más complicado y en esta máquina pasa muy poco.

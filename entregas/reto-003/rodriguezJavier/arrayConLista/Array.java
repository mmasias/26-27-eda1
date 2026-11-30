
public class Array {

    private Nodo primero;
    private int numeroDatos;
    private final int capacidadMaxima;

    public Array(int capacidadMaxima) {
        assert capacidadMaxima > 0 : "La capacidad debe ser mayor que cero.";

        this.primero = null;
        this.numeroDatos = 0;
        this.capacidadMaxima = capacidadMaxima;
    }

    public int obtenerCapacidadDisponible() {
        return capacidadMaxima - numeroDatos;
    }

    public boolean hayEspacioDisponible() {
        return numeroDatos < capacidadMaxima;
    }

    public void añadir(int valor) {
        añadir(valor, numeroDatos);
    }

    public void añadir(int valor, int posicion) {

        assert posicion >= 0 && posicion <= numeroDatos
                : "Posición fuera de rango.";

        if (posicion < numeroDatos) {

            Nodo actual = primero;

            for (int i = 0; i < posicion; i++) {
                actual = actual.siguiente;
            }

            actual.valor = valor;

        } else {

            assert hayEspacioDisponible()
                    : "Se ha alcanzado la capacidad máxima.";

            Nodo nuevoNodo = new Nodo(valor);

            if (primero == null) {
                primero = nuevoNodo;
            } else {

                Nodo actual = primero;

                while (actual.siguiente != null) {
                    actual = actual.siguiente;
                }

                actual.siguiente = nuevoNodo;
            }

            numeroDatos++;
        }
    }

    public int obtenerValor(int posicion) {

        assert posicion >= 0 && posicion < numeroDatos
                : "Posición fuera de rango.";

        Nodo actual = primero;

        for (int i = 0; i < posicion; i++) {
            actual = actual.siguiente;
        }

        return actual.valor;
    }

    public int getNumeroDatos() {
        return numeroDatos;
    }

    public void imprimirArray() {

        System.out.print("[ ");

        for (int i = 0; i < numeroDatos; i++) {

            System.out.print(obtenerValor(i));

            if (i < numeroDatos - 1) {
                System.out.print(", ");
            }
        }

        System.out.println(" ]");
    }
}

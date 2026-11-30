
public class Lista {

    private int[] datos;
    private int numeroDatos;

    public Lista(int capacidadInicial) {

        assert capacidadInicial > 0
                : "La capacidad debe ser mayor que cero.";

        this.datos = new int[capacidadInicial];
        this.numeroDatos = 0;
    }

    public int getNumeroDatos() {
        return numeroDatos;
    }

    public int obtenerCapacidad() {
        return datos.length;
    }

    private void ampliarArray() {

        int[] nuevoArray = new int[datos.length * 2];

        for (int i = 0; i < numeroDatos; i++) {
            nuevoArray[i] = datos[i];
        }

        datos = nuevoArray;
    }

    public void añadir(int valor) {
        añadir(valor, numeroDatos);
    }

    public void añadir(int valor, int posicion) {

        assert posicion >= 0 && posicion <= numeroDatos
                : "Posicion fuera de rango.";

        if (numeroDatos == datos.length) {
            ampliarArray();
        }

        for (int i = numeroDatos; i > posicion; i--) {
            datos[i] = datos[i - 1];
        }

        datos[posicion] = valor;
        numeroDatos++;
    }

    public int obtenerValor(int posicion) {

        assert posicion >= 0 && posicion < numeroDatos
                : "Posicion fuera de rango.";

        return datos[posicion];
    }

    public void eliminar(int posicion) {

        assert posicion >= 0 && posicion < numeroDatos
                : "Posicion fuera de rango.";

        for (int i = posicion; i < numeroDatos - 1; i++) {
            datos[i] = datos[i + 1];
        }

        numeroDatos--;
    }

    public void imprimirLista() {

        System.out.print("[ ");

        for (int i = 0; i < numeroDatos; i++) {

            System.out.print(datos[i]);

            if (i < numeroDatos - 1) {
                System.out.print(", ");
            }
        }

        System.out.println(" ]");
    }
}

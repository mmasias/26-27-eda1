package entregas.garrastazuAsier;
public class Lista {

    private Object[] elementos;
    private int cantidad;

    public Lista(int capacidad) {
        elementos = new Object[capacidad];
        cantidad = 0;
    }

    public void insertar(Object elemento) {
        if (cantidad < elementos.length) {
            elementos[cantidad] = elemento;
            cantidad++;
        } else {
            System.out.println("La lista esta llena.");
        }
    }

    public Object obtener(int posicion) {
        if (posicion >= 0 && posicion < cantidad) {
            return elementos[posicion];
        }

        return null;
    }

    public int getCantidad() {
        return cantidad;
    }
}
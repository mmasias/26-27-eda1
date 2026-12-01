package entregas.garrastazuAsier;
public class Lista {

    private Object[] elementos;
    private int cantidad;

    public Lista(int capacidad) {
        elementos = new Object[capacidad];
        cantidad = 0;
    }

    public void insertar(Object elemento) {
        elementos[cantidad] = elemento;
        cantidad++;
    }

    public Object obtener(int posicion) {
        return elementos[posicion];
    }

    public int getCantidad() {
        return cantidad;
    }
}
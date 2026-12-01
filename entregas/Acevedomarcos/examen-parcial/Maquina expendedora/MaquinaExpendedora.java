public class MaquinaExpendedora {
    private final ListaCanales canales = new ListaCanales();
    private final Pila monedasUsuario = new Pila();

    private final int[] valores = {200, 100, 50, 20, 10, 5};
    private final Pila[] tubos = new Pila[6];

    private final int CAPACIDAD = 10;
    private int saldo;
    private int depositoAuxiliar;

    public MaquinaExpendedora() {
        for (int i = 0; i < tubos.length; i++) {
            tubos[i] = new Pila();
        }
    }

    public void agregarCanal(Canal canal) {
        canales.insertar(canal);
    }

    private int buscarTubo(int valor) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == valor) {
                return i;
            }
        }

        return -1;
    }
}
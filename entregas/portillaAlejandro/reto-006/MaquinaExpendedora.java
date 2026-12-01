
public class MaquinaExpendedora {

    private ListaCanales canales;
    private Pila monedasInsertadas;
    private int[] valores = {5, 10, 20, 50, 100, 200};
    private int[] tubos;
    private int capacidadTubo;
    private int saldo;

    public MaquinaExpendedora() {
        canales = new ListaCanales();
        monedasInsertadas = new Pila();
        capacidadTubo = 20;
        tubos = new int[6];
        saldo = 0;
    }

    public MaquinaExpendedora(int capacidadTubo) {
        this();
        if (capacidadTubo > 0) {
            this.capacidadTubo = capacidadTubo;
        }
    }

    public void agregarCanal(Canal canal) {
        canales.insertar(canal);
    }

    public int getSaldo() {
        return saldo;
    }

    public void mostrarCanales() {
        canales.mostrar();
    }

    public boolean insertarMoneda(int moneda) {
        int posicion = buscarMoneda(moneda);

        if (posicion == -1) {
            System.out.println("Moneda no válida.");
            return false;
        }

        int pendientes = monedasInsertadas.contar(moneda);

        if (tubos[posicion] + pendientes >= capacidadTubo) {
            System.out.println("El tubo de esa moneda está lleno.");
            System.out.println("La moneda no se acepta.");
            return false;
        }

        monedasInsertadas.apilar(moneda);
        saldo += moneda;

        System.out.println("Moneda aceptada: " + moneda + " céntimos");
        System.out.println("Saldo actual: " + saldo + " céntimos");

        return true;
    }

    private int buscarMoneda(int moneda) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == moneda) {
                return i;
            }
        }

        return -1;
    }

    public String comprar(int codigo) {
        Canal canal = canales.buscar(codigo);

        if (canal == null) {
            return "El código no existe. El saldo se conserva.";
        }

        if (!canal.hayUnidades()) {
            return "El producto está agotado.";
        }

        if (saldo < canal.getPrecio()) {
            return "Saldo insuficiente. Faltan "
                    + (canal.getPrecio() - saldo) + " céntimos.";
        }

        int cambio = saldo - canal.getPrecio();
        int[] monedasCambio = calcularCambio(cambio);

        if (monedasCambio == null) {
            String devolucion = devolverSaldo();
            return "No hay monedas suficientes para devolver el cambio.\n"
                    + "Venta cancelada.\n" + devolucion;
        }

        for (int i = 0; i < valores.length; i++) {
            int cantidad = monedasInsertadas.contar(valores[i]);
            tubos[i] += cantidad;
        }

        monedasInsertadas.vaciar();

        for (int i = 0; i < valores.length; i++) {
            tubos[i] -= monedasCambio[i];
        }

        canal.vender();

        String resultado = "Compra realizada correctamente.\n";
        resultado += "Producto: " + canal.getNombre() + "\n";
        resultado += "Precio: " + canal.getPrecio() + " céntimos.\n";
        resultado += "Cambio devuelto: " + cambio + " céntimos.\n";
        resultado += mostrarMonedas(monedasCambio);

        saldo = 0;

        return resultado;
    }

    private int[] calcularCambio(int cantidad) {
        int[] resultado = new int[valores.length];

        if (cantidad == 0) {
            return resultado;
        }

        int[] disponibles = new int[valores.length];

        for (int i = 0; i < valores.length; i++) {
            disponibles[i] = tubos[i]
                    + monedasInsertadas.contar(valores[i]);
        }

        int[] anterior = new int[cantidad + 1];
        int[] monedaUsada = new int[cantidad + 1];

        for (int i = 0; i <= cantidad; i++) {
            anterior[i] = -1;
            monedaUsada[i] = -1;
        }

        anterior[0] = 0;

        for (int i = 0; i < valores.length; i++) {
            for (int j = 0; j < disponibles[i]; j++) {
                for (int k = cantidad; k >= valores[i]; k--) {
                    if (anterior[k] == -1
                            && anterior[k - valores[i]] != -1) {
                        anterior[k] = k - valores[i];
                        monedaUsada[k] = i;
                    }
                }
            }
        }

        if (anterior[cantidad] == -1) {
            return null;
        }

        int resto = cantidad;

        while (resto > 0) {
            int posicion = monedaUsada[resto];

            if (posicion == -1) {
                return null;
            }

            resultado[posicion]++;
            resto = anterior[resto];
        }

        return resultado;
    }

    private String mostrarMonedas(int[] monedas) {
        String resultado = "Monedas entregadas:\n";

        for (int i = 0; i < valores.length; i++) {
            if (monedas[i] > 0) {
                resultado += monedas[i] + " moneda(s) de "
                        + valores[i] + " céntimos.\n";
            }
        }

        return resultado;
    }

    public String devolverSaldo() {
        if (monedasInsertadas.estaVacia()) {
            saldo = 0;
            return "No hay monedas que devolver.";
        }

        String resultado = "Dinero devuelto:\n";

        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            resultado += moneda + " céntimos.\n";
        }

        saldo = 0;

        return resultado;
    }

    public String cancelar() {
        if (saldo == 0) {
            return "No hay saldo para devolver.";
        }

        return "Operación cancelada.\n" + devolverSaldo();
    }

    public void mostrarTubos() {
        System.out.println("ESTADO DE LOS TUBOS");

        for (int i = 0; i < valores.length; i++) {
            System.out.println(valores[i] + " céntimos: "
                    + tubos[i] + "/" + capacidadTubo);
        }
    }

    public void reponerMonedas(int moneda, int cantidad) {
        int posicion = buscarMoneda(moneda);

        if (posicion == -1 || cantidad < 0) {
            return;
        }

        if (tubos[posicion] + cantidad > capacidadTubo) {
            System.out.println("No hay capacidad suficiente.");
            return;
        }

        tubos[posicion] += cantidad;
    }
}

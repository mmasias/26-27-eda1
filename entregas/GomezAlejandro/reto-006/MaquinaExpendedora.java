public class MaquinaExpendedora {
    private static final int[] VALORES = {5, 10, 20, 50, 100, 200};

    private ListaCanales canales;
    private Pila[] tubos;
    private Pila monedasIntroducidas;
    private int saldo;

    public MaquinaExpendedora(int capacidad) {
        canales = new ListaCanales();
        tubos = new Pila[VALORES.length];

        for (int i = 0; i < VALORES.length; i++) {
            tubos[i] = new Pila(capacidad);
        }

        monedasIntroducidas = new Pila(100);
        saldo = 0;
    }

    public static String formatoDinero(int importe) {
        int euros = importe / 100;
        int centimos = importe % 100;

        if (euros == 0) {
            return centimos + " céntimos";
        }

        if (centimos == 0) {
            return euros + " €";
        }

        return euros + " € y " + centimos + " céntimos";
    }

    public boolean agregarCanal(int codigo, String producto,
                                int precio, int unidades) {
        if (precio <= 0 || unidades < 0) {
            return false;
        }

        Canal canal = new Canal(codigo, producto, precio);
        canal.reponer(unidades);

        return canales.insertar(canal);
    }

    public void reponerProductos(int codigo, int cantidad) {
        Canal canal = canales.buscar(codigo);

        if (canal == null || cantidad <= 0) {
            System.out.println("No se puede realizar la reposicion.");
            return;
        }

        canal.reponer(cantidad);
        System.out.println("Productos repuestos correctamente.");
    }

    private int buscarTubo(int valor) {
        if (valor == 1) {
            valor = 100;
        } else if (valor == 2) {
            valor = 200;
        }

        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == valor) {
                return i;
            }
        }

        return -1;
    }

    public boolean reponerMonedas(int valor, int cantidad) {
        int indice = buscarTubo(valor);

        if (indice == -1 || cantidad < 0) {
            return false;
        }

        if (tubos[indice].getCantidad() + cantidad
                > tubos[indice].getCapacidad()) {
            return false;
        }

        for (int i = 0; i < cantidad; i++) {
            tubos[indice].apilar(VALORES[indice]);
        }

        return true;
    }

    public boolean insertarMoneda(int valor) {
        int indice = buscarTubo(valor);

        if (indice == -1) {
            System.out.println("Moneda no aceptada.");
            return false;
        }

        int moneda = VALORES[indice];

        if (tubos[indice].getCantidad()
                + contarMonedasIntroducidas(moneda)
                >= tubos[indice].getCapacidad()) {
            System.out.println("Tubo lleno. Moneda rechazada.");
            return false;
        }

        if (!monedasIntroducidas.apilar(moneda)) {
            System.out.println("No se pueden introducir mas monedas.");
            return false;
        }

        saldo += moneda;

        System.out.println("Moneda aceptada. Saldo: "
                + formatoDinero(saldo));

        return true;
    }

    private int contarMonedasIntroducidas(int valor) {
        int contador = 0;
        Pila auxiliar = new Pila(100);

        while (!monedasIntroducidas.estaVacia()) {
            int moneda = monedasIntroducidas.desapilar();

            if (moneda == valor) {
                contador++;
            }

            auxiliar.apilar(moneda);
        }

        while (!auxiliar.estaVacia()) {
            monedasIntroducidas.apilar(auxiliar.desapilar());
        }

        return contador;
    }

    private int[] calcularCambio(int importe) {
        int[] resultado = new int[VALORES.length];

        if (importe == 0) {
            return resultado;
        }

        if (importe < 0 || importe % 5 != 0) {
            return null;
        }

        int objetivo = importe / 5;
        boolean[] posible = new boolean[objetivo + 1];
        int[] anterior = new int[objetivo + 1];
        int[] tipoMoneda = new int[objetivo + 1];

        posible[0] = true;

        for (int i = 0; i < tubos.length; i++) {
            int valor = VALORES[i] / 5;

            for (int j = 0; j < tubos[i].getCantidad(); j++) {
                for (int total = objetivo; total >= valor; total--) {
                    if (!posible[total] && posible[total - valor]) {
                        posible[total] = true;
                        anterior[total] = total - valor;
                        tipoMoneda[total] = i;
                    }
                }
            }
        }

        if (!posible[objetivo]) {
            return null;
        }

        int actual = objetivo;

        while (actual > 0) {
            int indice = tipoMoneda[actual];
            resultado[indice]++;
            actual = anterior[actual];
        }

        return resultado;
    }

    private void guardarMonedas() {
        while (!monedasIntroducidas.estaVacia()) {
            int moneda = monedasIntroducidas.desapilar();
            int indice = buscarTubo(moneda);

            tubos[indice].apilar(moneda);
        }

        saldo = 0;
    }

    private void retirarCambio(int[] cambio) {
        for (int i = 0; i < cambio.length; i++) {
            for (int j = 0; j < cambio[i]; j++) {
                tubos[i].desapilar();
            }
        }
    }

    public void cancelar() {
        if (monedasIntroducidas.estaVacia()) {
            System.out.println("No hay saldo que devolver.");
            return;
        }

        System.out.print("Dinero devuelto: ");

        while (!monedasIntroducidas.estaVacia()) {
            int moneda = monedasIntroducidas.desapilar();

            System.out.print(formatoDinero(moneda) + " ");
        }

        saldo = 0;
        System.out.println();
    }

    public void comprar(int codigo) {
        Canal canal = canales.buscar(codigo);

        if (canal == null) {
            System.out.println("Codigo inexistente. Saldo conservado.");
            return;
        }

        if (canal.estaAgotado()) {
            System.out.println("Canal agotado. Saldo conservado.");
            return;
        }

        if (saldo < canal.getPrecio()) {
            System.out.println("Saldo insuficiente. Faltan "
                    + formatoDinero(canal.getPrecio() - saldo));
            return;
        }

        int cambioNecesario = saldo - canal.getPrecio();

        int[] cambio = calcularCambio(cambioNecesario);

        if (cambio == null) {
            System.out.println("No hay cambio exacto.");
            cancelar();
            return;
        }

        retirarCambio(cambio);

        canal.vender();

        guardarMonedas();

        System.out.println("Producto dispensado: "
                + canal.getProducto());

        if (cambioNecesario == 0) {
            System.out.println("No hay cambio que devolver.");
        } else {
            System.out.println("Cambio devuelto: "
                    + formatoDinero(cambioNecesario));
        }
    }

    public void mostrarCanales() {
        canales.mostrar();
    }

    public void mostrarSaldo() {
        System.out.println("Saldo: " + formatoDinero(saldo));
    }

    public void mostrarTubos() {
        for (int i = 0; i < tubos.length; i++) {
            System.out.println(
                formatoDinero(VALORES[i]) + ": "
                + tubos[i].getCantidad() + "/"
                + tubos[i].getCapacidad()
            );
        }
    }
}
public class MaquinaExpendedora {

    private Lista<Canal> canales;
    private Lista<Tubo> tubos;
    private Pila<Integer> monedasIntroducidas;
    private Lista<Integer> excedente;
    private int saldo;

    public MaquinaExpendedora() {

        canales = new Lista<Canal>();
        tubos = new Lista<Tubo>();
        monedasIntroducidas = new Pila<Integer>(100);
        excedente = new Lista<Integer>();

        saldo = 0;

        configurarTubos();
    }

    private void configurarTubos() {

        tubos.agregar(new Tubo(200, 20));
        tubos.agregar(new Tubo(100, 20));
        tubos.agregar(new Tubo(50, 20));
        tubos.agregar(new Tubo(20, 20));
        tubos.agregar(new Tubo(10, 20));
        tubos.agregar(new Tubo(5, 20));
    }

    public void agregarCanal(Canal canal) {
        if (buscarCanal(canal.getCodigo()) == null) {
            canales.agregar(canal);
        }
    }

    public Canal buscarCanal(String codigo) {

        for (int i = 0; i < canales.getCantidad(); i++) {

            Canal canal = canales.obtener(i);

            if (canal.getCodigo().equals(codigo)) {
                return canal;
            }
        }

        return null;
    }

    private Tubo buscarTubo(int valor) {

        for (int i = 0; i < tubos.getCantidad(); i++) {

            Tubo tubo = tubos.obtener(i);

            if (tubo.getValor() == valor) {
                return tubo;
            }
        }

        return null;
    }

    public void cargarCambio(int valor, int cantidad) {

        Tubo tubo = buscarTubo(valor);

        if (tubo != null) {
            for (int i = 0; i < cantidad; i++) {

                if (!tubo.introducirMoneda()) {
                    break;
                }
            }
        }
    }

    public void insertarMoneda(int valor) {

        if (buscarTubo(valor) == null) {
            System.out.println("Moneda no admitida. Devuelta.");
            return;
        }

        if (monedasIntroducidas.apilar(valor)) {

            saldo += valor;

            System.out.println("Saldo: " + saldo + " centimos");

        } else {
            System.out.println("Deposito lleno. Moneda devuelta.");
        }
    }

    public void mostrarProductos() {

        System.out.println("\n--- PRODUCTOS DISPONIBLES ---");

        for (int i = 0; i < canales.getCantidad(); i++) {

            Canal canal = canales.obtener(i);

            System.out.println(
                canal.getCodigo() + " - " +
                canal.getNombreProducto() + " - " +
                canal.getPrecio() + " centimos - " +
                canal.getExistencias() + " unidades"
            );
        }
    }

    private int[] calcularCambio(int cantidad) {

        int[] resultado = new int[tubos.getCantidad()];

        int[][] combinaciones =
            new int[tubos.getCantidad() + 1][cantidad + 1];

        for (int i = 0; i < combinaciones.length; i++) {
            for (int j = 0; j <= cantidad; j++) {
                combinaciones[i][j] = -1;
            }
        }

        combinaciones[tubos.getCantidad()][0] = 0;

        for (int i = tubos.getCantidad() - 1; i >= 0; i--) {

            Tubo tubo = tubos.obtener(i);

            for (int j = 0; j <= cantidad; j++) {

                for (int k = 0; k <= tubo.getCantidad(); k++) {

                    int restante = j - k * tubo.getValor();

                    if (restante < 0) {
                        break;
                    }

                    if (combinaciones[i + 1][restante] != -1) {
                        combinaciones[i][j] = k;
                    }
                }
            }
        }

        if (combinaciones[0][cantidad] == -1) {
            return null;
        }

        int restante = cantidad;

        for (int i = 0; i < tubos.getCantidad(); i++) {

            resultado[i] = combinaciones[i][restante];

            restante -= resultado[i] *
                        tubos.obtener(i).getValor();
        }

        return resultado;
    }

    private void entregarCambio(int[] cambio) {

        for (int i = 0; i < tubos.getCantidad(); i++) {

            Tubo tubo = tubos.obtener(i);

            for (int j = 0; j < cambio[i]; j++) {

                int moneda = tubo.sacarMoneda();

                System.out.println(
                    "Moneda devuelta: " + moneda + " centimos"
                );
            }
        }
    }

    private void guardarMonedas() {

        while (!monedasIntroducidas.estaVacia()) {

            int moneda = monedasIntroducidas.desapilar();

            Tubo tubo = buscarTubo(moneda);

            if (!tubo.introducirMoneda()) {
                excedente.agregar(moneda);
            }
        }

        saldo = 0;
    }

    public void comprar(String codigo) {

        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println("Codigo incorrecto.");
            return;
        }

        if (!canal.tieneProductos()) {
            System.out.println("Producto agotado.");
            return;
        }

        if (saldo < canal.getPrecio()) {
            System.out.println("Saldo insuficiente.");
            return;
        }

        int cantidadCambio = saldo - canal.getPrecio();

        int[] cambio = calcularCambio(cantidadCambio);

        if (cambio == null) {
            System.out.println("No hay cambio suficiente.");
            System.out.println("Compra cancelada.");

            cancelarCompra();
            return;
        }

        Producto producto = canal.dispensar();

        System.out.println(
            "Producto entregado: " + producto.getNombre()
        );

        entregarCambio(cambio);
        guardarMonedas();

        System.out.println("Compra realizada correctamente.");
    }

    public void cancelarCompra() {

        System.out.println("\n--- DEVOLUCION ---");

        while (!monedasIntroducidas.estaVacia()) {

            int moneda = monedasIntroducidas.desapilar();

            System.out.println(
                "Moneda devuelta: " + moneda + " centimos"
            );
        }

        saldo = 0;

        System.out.println("Operacion cancelada.");
    }

    public void mostrarTubos() {

        System.out.println("\n--- ESTADO DE LOS TUBOS ---");

        for (int i = 0; i < tubos.getCantidad(); i++) {

            Tubo tubo = tubos.obtener(i);

            System.out.println(
                tubo.getValor() + " centimos: " +
                tubo.getCantidad() + " monedas"
            );
        }
    }

    public void recaudar() {

        int total = 0;

        for (int i = 0; i < excedente.getCantidad(); i++) {
            total += excedente.obtener(i);
        }

        excedente.vaciar();

        System.out.println(
            "Excedente recaudado: " + total + " centimos"
        );
    }

    public int getSaldo() {
        return saldo;
    }
}
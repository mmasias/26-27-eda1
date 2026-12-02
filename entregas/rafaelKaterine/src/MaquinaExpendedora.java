public class MaquinaExpendedora {

    private ListaEnlazada<Canal> canales;
    private Pila<Moneda> monedasIntroducidas;
    private ReservaCambio reservaCambio;

    private int saldo;

    private int[] valores = {200, 100, 50, 20, 10, 5};
    private int[] monedasPendientes = new int[6];

    public MaquinaExpendedora(int capacidadMonedas) {
        canales = new ListaEnlazada<>();
        monedasIntroducidas = new Pila<>();
        reservaCambio = new ReservaCambio(capacidadMonedas);
        saldo = 0;
    }

    public void agregarCanal(Canal canal) {
        canales.insertarAlFinal(canal);
    }

    private Canal buscarCanal(int codigo) {
        for (int i = 0; i < canales.tamano(); i++) {

            Canal canal = canales.obtener(i);

            if (canal.getCodigo() == codigo) {
                return canal;
            }
        }

        return null;
    }

    private int buscarPosicionMoneda(int valor) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == valor) {
                return i;
            }
        }

        return -1;
    }

    public boolean insertarMoneda(int valor) {

        int posicion = buscarPosicionMoneda(valor);

        if (posicion == -1) {
            System.out.println("Moneda no admitida.");
            return false;
        }


        if (!reservaCambio.hayEspacio(
                valor, monedasPendientes[posicion])) {

            System.out.println("Compartimento lleno. Moneda devuelta.");
            return false;
        }

        Moneda moneda = new Moneda(valor);

        monedasIntroducidas.apilar(moneda);
        monedasPendientes[posicion]++;
        saldo += valor;

        System.out.println("Moneda aceptada.");
        System.out.println("Saldo: " + saldo / 100.0 + " euros");

        return true;
    }

    public int getSaldo() {
        return saldo;
    }

    private void guardarMonedasIntroducidas() {

        while (!monedasIntroducidas.estaVacia()) {

            Moneda moneda = monedasIntroducidas.desapilar();

            reservaCambio.guardar(moneda);

            int posicion =
                    buscarPosicionMoneda(moneda.getValor());

            monedasPendientes[posicion]--;
        }
    }

    private Pila<Moneda> obtenerMonedasOriginales() {
        Pila<Moneda> originales = monedasIntroducidas;

        monedasIntroducidas = new Pila<>();
        monedasPendientes = new int[6];
        saldo = 0;

        return originales;
    }

    public Pila<Moneda> cancelar() {

        System.out.println("Cancelando operación...");
        Pila<Moneda> devolucion =
                reservaCambio.devolverCambio(saldo);

        if (devolucion == null) {

            System.out.println(
                    "No hay combinación equivalente. "
                    + "Se devuelven las monedas originales."
            );

            return obtenerMonedasOriginales();
        }

        guardarMonedasIntroducidas();

        saldo = 0;

        System.out.println("Dinero devuelto: " + importeDe(devolucion) / 100.0 + " euros");

        return devolucion;
    }

    public Producto comprar(int codigo) {

        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println("Código inexistente.");
            return null;
        }

        if (canal.estaAgotado()) {
            System.out.println("Canal agotado.");
            return null;
        }

        if (saldo < canal.getPrecio()) {
            System.out.println("Saldo insuficiente.");
            return null;
        }

        int importeCambio = saldo - canal.getPrecio();

        Pila<Moneda> cambio =
                reservaCambio.devolverCambio(importeCambio);

        if (cambio == null) {

            System.out.println("No hay cambio suficiente.");
            System.out.println("Se devuelve el dinero introducido.");

            cancelar();
            return null;
        }

        guardarMonedasIntroducidas();

        Producto producto = canal.vender();

        saldo = 0;

        System.out.println("Producto dispensado: "
                + producto.getNombre());

        System.out.println("Cambio devuelto: "
                + importeDe(cambio) / 100.0 + " euros");

        return producto;
    }

    private int importeDe(Pila<Moneda> monedas) {

        Pila<Moneda> auxiliar = new Pila<>();
        int total = 0;

        while (!monedas.estaVacia()) {
            Moneda moneda = monedas.desapilar();

            total += moneda.getValor();
            auxiliar.apilar(moneda);
        }


        while (!auxiliar.estaVacia()) {
            monedas.apilar(auxiliar.desapilar());
        }

        return total;
    }

    public boolean guardarMonedaInicial(int valor) {
        return reservaCambio.guardar(new Moneda(valor));
    }
}
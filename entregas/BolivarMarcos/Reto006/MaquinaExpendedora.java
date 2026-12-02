package entregas.BolivarMarcos.Reto006;

class MaquinaExpendedora {

    private Lista canales;
    private Monedero monedero;
    private Pila monedasInsertadas;
    private int saldo;

    public MaquinaExpendedora(int capacidadPorTubo) {
        this.canales = new Lista();
        this.monedero = new Monedero(capacidadPorTubo);
        this.monedasInsertadas = new Pila();
        this.saldo = 0;
    }

    public void agregarCanal(int codigo, String nombreProducto, int precio) {
        canales.agregar(new Canal(codigo, nombreProducto, precio));
    }

    public void reponer(int codigo, int cantidad, int dia) {
        Canal canal = canales.buscar(codigo);
        if (canal != null) {
            canal.reponer(cantidad, dia);
        }
    }

    public void cargarCambio(int moneda, int cantidad) {
        monedero.cargar(moneda, cantidad);
    }

    public void insertarMoneda(int moneda) {
        if (!monedero.esValida(moneda)) {
            System.out.println("Moneda de " + moneda + " centimos rechazada: no es valida");
            return;
        }
        monedasInsertadas.apilar(moneda);
        saldo += moneda;
        System.out.println("Insertada " + Monedero.enEuros(moneda) + ". Saldo: " + Monedero.enEuros(saldo));
    }

    public void seleccionar(int codigo) {
        System.out.println("Seleccionado el codigo " + codigo);
        Canal canal = canales.buscar(codigo);

        if (canal == null) {
            System.out.println("El codigo " + codigo + " no existe. Saldo conservado: " + Monedero.enEuros(saldo));
            return;
        }
        if (canal.estaAgotado()) {
            System.out.println(canal.getNombreProducto() + " agotado. Saldo conservado: " + Monedero.enEuros(saldo));
            return;
        }
        if (saldo < canal.getPrecio()) {
            System.out.println("Saldo insuficiente para " + canal.getNombreProducto()
                    + ": faltan " + Monedero.enEuros(canal.getPrecio() - saldo));
            return;
        }

        int cambio = saldo - canal.getPrecio();
        if (!monedero.puedeDarCambio(cambio, monedasInsertadas)) {
            System.out.println("No hay monedas para devolver " + Monedero.enEuros(cambio) + " de cambio. Venta rechazada");
            cancelar();
            return;
        }
        vender(canal, cambio);
    }

    private void vender(Canal canal, int cambio) {
        guardarMonedasInsertadas();
        Producto producto = canal.dispensar();
        System.out.println("Dispensado: " + producto.getNombre()
                + " (repuesto el dia " + producto.getDiaReposicion() + ")");
        Pila monedasCambio = monedero.darCambio(cambio);
        System.out.println("Cambio de " + Monedero.enEuros(cambio) + ": " + describir(monedasCambio));
    }

    private void guardarMonedasInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            if (!monedero.guardar(moneda)) {
                System.out.println("Tubo de " + Monedero.enEuros(moneda) + " lleno: la moneda va al cajon");
            }
        }
        saldo = 0;
    }

    public void cancelar() {
        if (monedasInsertadas.estaVacia()) {
            System.out.println("No hay saldo que devolver");
            return;
        }
        System.out.println("Devuelto " + Monedero.enEuros(saldo) + ": " + describir(monedasInsertadas));
        saldo = 0;
    }

    private String describir(Pila monedas) {
        if (monedas.estaVacia()) {
            return "sin monedas";
        }
        String texto = "";
        while (!monedas.estaVacia()) {
            texto += Monedero.enEuros(monedas.desapilar());
            if (!monedas.estaVacia()) {
                texto += " + ";
            }
        }
        return texto;
    }

    public void mostrarMonedero() {
        monedero.mostrar();
    }

    public int getSaldo() {
        return saldo;
    }
}

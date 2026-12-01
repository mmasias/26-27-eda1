public class Maquina {

    private final int[] VALORES = { 200, 100, 50, 20, 10, 5 };

    private ListaCanales canales;
    private ListaTubos tubos;
    private PilaMonedas retenidas;
    private PilaMonedas cajon;
    private ListaVentas ventas;
    private int saldo;
    private int dia;

    public Maquina(int capacidadTubo) {
        this.canales = new ListaCanales();
        this.tubos = new ListaTubos();
        this.retenidas = new PilaMonedas();
        this.cajon = new PilaMonedas();
        this.ventas = new ListaVentas();
        this.saldo = 0;
        this.dia = 1;
        for (int i = 0; i < VALORES.length; i++) {
            tubos.insertarAlFinal(new Tubo(VALORES[i], capacidadTubo));
        }
    }

    public void instalarCanal(int codigo, String producto, int precio, int capacidad) {
        canales.insertarAlFinal(new Canal(codigo, producto, precio, capacidad));
    }

    public void reponer(int codigo, int cantidad, int diaCaducidad) {
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            System.out.println("[Op] El canal " + codigo + " no existe.");
            return;
        }
        int repuestas = canal.reponer(cantidad, diaCaducidad);
        System.out.println("[Op] Canal " + codigo + ": " + repuestas + " unidades repuestas el dia " + dia
                + " (caducan el dia " + diaCaducidad + ").");
    }

    public void cargarCambio(int valor, int cantidad) {
        Tubo tubo = buscarTubo(valor);
        int metidas = 0;
        while (metidas < cantidad && tubo != null && tubo.meter(new Moneda(valor))) {
            metidas++;
        }
        System.out.println("[Op] Tubo de " + euros(valor) + ": " + metidas + " monedas cargadas.");
    }

    public void insertar(int valor) {
        if (buscarTubo(valor) == null) {
            System.out.println("Moneda de " + valor + " centimos no aceptada. Sale por la bandeja.");
            return;
        }
        retenidas.apilar(new Moneda(valor));
        saldo = saldo + valor;
        System.out.println("Inserta " + euros(valor) + " -> saldo " + euros(saldo));
    }

    public void seleccionar(int codigo) {
        System.out.println("Pulsa " + codigo);
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            System.out.println("  Codigo " + codigo + " inexistente. Se conserva el saldo: " + euros(saldo));
            return;
        }
        if (canal.estaVacio()) {
            System.out.println("  " + canal.getProducto() + " AGOTADO. No sale nada. Se conserva el saldo: " + euros(saldo));
            return;
        }
        if (saldo < canal.getPrecio()) {
            System.out.println("  Precio " + euros(canal.getPrecio()) + ", saldo " + euros(saldo) + ". Faltan "
                    + euros(canal.getPrecio() - saldo) + ". Inserte mas o cancele.");
            return;
        }
        int cambio = saldo - canal.getPrecio();
        if (!hayCambio(cambio)) {
            System.out.println("  No hay monedas para dar " + euros(cambio) + " de cambio. Venta rechazada.");
            devolverRetenidas();
            return;
        }
        Producto producto = canal.dispensar();
        System.out.println("  Sale: " + producto.getNombre() + " (caduca el dia " + producto.getDiaCaducidad() + ")");
        guardarRetenidas();
        pagar(cambio);
        ventas.insertarAlFinal(new Venta(dia, codigo, producto.getNombre(), canal.getPrecio()));
        saldo = 0;
    }

    public void cancelar() {
        System.out.println("Pulsa CANCELAR");
        if (retenidas.estaVacia()) {
            System.out.println("  No hay saldo que devolver.");
            return;
        }
        devolverRetenidas();
    }

    private void devolverRetenidas() {
        String salida = "";
        while (!retenidas.estaVacia()) {
            salida = salida + euros(retenidas.desapilar().getValor()) + " ";
        }
        System.out.println("  Devuelve las mismas monedas insertadas: " + salida);
        saldo = 0;
    }

    private void guardarRetenidas() {
        while (!retenidas.estaVacia()) {
            Moneda moneda = retenidas.desapilar();
            Tubo tubo = buscarTubo(moneda.getValor());
            if (!tubo.meter(moneda)) {
                cajon.apilar(moneda);
                System.out.println("  Tubo de " + euros(moneda.getValor()) + " lleno: la moneda cae al cajon.");
            }
        }
    }

    private boolean hayCambio(int importe) {
        int resto = importe;
        NodoTubo actual = tubos.getPrimero();
        while (actual != null && resto > 0) {
            Tubo tubo = actual.getValor();
            int necesarias = resto / tubo.getValor();
            int usadas = necesarias < tubo.cantidad() ? necesarias : tubo.cantidad();
            resto = resto - usadas * tubo.getValor();
            actual = actual.getSiguiente();
        }
        return resto == 0;
    }

    private void pagar(int importe) {
        if (importe == 0) {
            System.out.println("  Sin cambio.");
            return;
        }
        String salida = "";
        int resto = importe;
        NodoTubo actual = tubos.getPrimero();
        while (actual != null && resto > 0) {
            Tubo tubo = actual.getValor();
            while (resto >= tubo.getValor() && tubo.cantidad() > 0) {
                salida = salida + euros(tubo.soltar().getValor()) + " ";
                resto = resto - tubo.getValor();
            }
            actual = actual.getSiguiente();
        }
        System.out.println("  Cambio " + euros(importe) + ": " + salida);
    }

    private Canal buscarCanal(int codigo) {
        NodoCanal actual = canales.getPrimero();
        while (actual != null) {
            if (actual.getValor().getCodigo() == codigo) {
                return actual.getValor();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    private Tubo buscarTubo(int valor) {
        NodoTubo actual = tubos.getPrimero();
        while (actual != null) {
            if (actual.getValor().getValor() == valor) {
                return actual.getValor();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public void pasarDia() {
        dia++;
        System.out.println(" Empieza el dia " + dia + " ===");
    }

    public void retirarCaducados() {
        NodoCanal actual = canales.getPrimero();
        while (actual != null) {
            Canal canal = actual.getValor();
            int retiradas = 0;
            while (!canal.estaVacio() && canal.delante().estaCaducado(dia)) {
                canal.dispensar();
                retiradas++;
            }
            if (retiradas > 0) {
                System.out.println("[Op] Canal " + canal.getCodigo() + ": " + retiradas + " caducadas retiradas.");
            }
            actual = actual.getSiguiente();
        }
    }

    public void informeVentas() {
        System.out.println("[Op] Informe de ventas");
        int total = 0;
        NodoVenta actual = ventas.getPrimero();
        while (actual != null) {
            System.out.println("  " + actual.getValor());
            total = total + actual.getValor().getPrecio();
            actual = actual.getSiguiente();
        }
        System.out.println("  Total: " + euros(total) + " en " + ventas.cantidad() + " ventas");
    }

    public void vaciarCajon() {
        int total = 0;
        int monedas = 0;
        while (!cajon.estaVacia()) {
            total = total + cajon.desapilar().getValor();
            monedas++;
        }
        System.out.println("[Op] Cajon vaciado: " + monedas + " monedas, " + euros(total));
    }

    public void mostrar() {
        System.out.println("-".repeat(44));
        System.out.println("CANALES");
        NodoCanal canal = canales.getPrimero();
        while (canal != null) {
            Canal c = canal.getValor();
            System.out.println("  [" + c.getCodigo() + "] " + c.getProducto() + " " + euros(c.getPrecio()) + "  "
                    + "#".repeat(c.cantidad()) + ".".repeat(c.getCapacidad() - c.cantidad()));
            canal = canal.getSiguiente();
        }
        System.out.println("TUBOS DE CAMBIO");
        NodoTubo tubo = tubos.getPrimero();
        while (tubo != null) {
            Tubo t = tubo.getValor();
            System.out.println("  " + euros(t.getValor()) + " x " + t.cantidad() + (t.estaLleno() ? " (lleno)" : ""));
            tubo = tubo.getSiguiente();
        }
        System.out.println("CAJON: " + cajon.cantidad() + " monedas   SALDO: " + euros(saldo));
        System.out.println("-".repeat(44));
    }

    public static String euros(int centimos) {
        return (centimos / 100) + "," + (centimos % 100 < 10 ? "0" : "") + (centimos % 100) + "e";
    }
}

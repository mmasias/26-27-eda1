package entregas.uretaAaron;

public class MaquinaExpendedora {
    private Lista canales;
    private Lista tubos;
    private Lista monedasInsertadas;
    private Lista hucha;

    public MaquinaExpendedora(int capacidadPorTubo) {
        canales = new Lista();
        tubos = new Lista();
        monedasInsertadas = new Lista();
        hucha = new Lista();

        // Tubos de mayor a menor valor (lo usa el calculo del cambio)
        tubos.agregar(new Tubo(200, capacidadPorTubo));
        tubos.agregar(new Tubo(100, capacidadPorTubo));
        tubos.agregar(new Tubo(50, capacidadPorTubo));
        tubos.agregar(new Tubo(20, capacidadPorTubo));
        tubos.agregar(new Tubo(10, capacidadPorTubo));
        tubos.agregar(new Tubo(5, capacidadPorTubo));
    }

    // ---------- configuracion ----------

    public void agregarCanal(Canal canal) {
        canales.agregar(canal);
    }

    public Canal buscarCanal(int codigo) {
        Canal encontrado = null;
        int i = 0;
        while (encontrado == null && i < canales.tamano()) {
            Canal actual = (Canal) canales.obtener(i);
            if (actual.getCodigo() == codigo) {
                encontrado = actual;
            }
            i++;
        }
        return encontrado;
    }

    private Tubo buscarTubo(int valor) {
        Tubo encontrado = null;
        int i = 0;
        while (encontrado == null && i < tubos.tamano()) {
            Tubo actual = (Tubo) tubos.obtener(i);
            if (actual.getValor() == valor) {
                encontrado = actual;
            }
            i++;
        }
        return encontrado;
    }

    public void cargarTubo(int valor, int cantidad) {
        Tubo tubo = buscarTubo(valor);
        if (tubo != null) {
            int i = 0;
            while (i < cantidad && !tubo.estaLleno()) {
                tubo.meterMoneda();
                i++;
            }
        }
    }

    // ---------- operaciones del usuario ----------

    public void insertarMoneda(int valor) {
        if (buscarTubo(valor) == null) {
            System.out.println("Moneda no admitida: " + valor + " centimos. Devuelta.");
        } else {
            monedasInsertadas.agregar(valor);
            System.out.println("Insertada: " + formatear(valor) + ". Saldo: " + formatear(getSaldo()));
        }
    }

    public int getSaldo() {
        int total = 0;
        int i = 0;
        while (i < monedasInsertadas.tamano()) {
            total += (Integer) monedasInsertadas.obtener(i);
            i++;
        }
        return total;
    }

    public void cancelarOperacion() {
        if (monedasInsertadas.estaVacia()) {
            System.out.println("Operacion cancelada. No habia saldo insertado.");
        } else {
            System.out.print("Operacion cancelada. Devolviendo lo insertado: ");
            while (!monedasInsertadas.estaVacia()) {
                int moneda = (Integer) monedasInsertadas.obtener(0);
                monedasInsertadas.eliminar(0);
                System.out.print(formatear(moneda) + " ");
            }
            System.out.println();
        }
    }

    public void seleccionarCodigo(int codigo) {
        Canal canal = buscarCanal(codigo);
        int saldo = getSaldo();

        if (canal == null) {
            System.out.println("Codigo " + codigo + " inexistente. Se mantiene el saldo: " + formatear(saldo));
        } else if (canal.estaAgotado()) {
            System.out.println("Canal " + codigo + " (" + canal.getNombreProducto() + ") agotado. Se mantiene el saldo: " + formatear(saldo));
        } else if (saldo < canal.getPrecio()) {
            System.out.println("Saldo insuficiente. Cuesta " + formatear(canal.getPrecio())
                    + ", faltan " + formatear(canal.getPrecio() - saldo) + ". Se mantiene el saldo.");
        } else {
            comprar(canal, saldo - canal.getPrecio());
        }
    }

    // ---------- compra ----------

    private void comprar(Canal canal, int cambio) {
        if (!hayCambioDisponible(cambio)) {
            System.out.println("No hay cambio exacto (" + formatear(cambio) + "). Venta rechazada.");
            cancelarOperacion();
        } else {
            Producto producto = canal.dispensar();
            System.out.println("Producto dispensado: " + producto.getNombre());
            devolverCambio(cambio);
            guardarMonedasInsertadas();
        }
    }

    // El cambio sale SOLO de los tubos (no de las monedas recien insertadas)
    private boolean hayCambioDisponible(int cambio) {
        int restante = cambio;
        int i = 0;
        while (i < tubos.tamano() && restante > 0) {
            Tubo tubo = (Tubo) tubos.obtener(i);
            int necesarias = restante / tubo.getValor();
            int usar = necesarias;
            if (tubo.getCantidad() < necesarias) {
                usar = tubo.getCantidad();
            }
            restante -= usar * tubo.getValor();
            i++;
        }
        return restante == 0;
    }

    private void devolverCambio(int cambio) {
        if (cambio == 0) {
            System.out.println("Sin cambio que devolver.");
        } else {
            System.out.print("Cambio (" + formatear(cambio) + "): ");
            int restante = cambio;
            int i = 0;
            while (i < tubos.tamano() && restante > 0) {
                Tubo tubo = (Tubo) tubos.obtener(i);
                while (restante >= tubo.getValor() && !tubo.estaVacio()) {
                    restante -= tubo.sacarMoneda();
                    System.out.print(formatear(tubo.getValor()) + " ");
                }
                i++;
            }
            System.out.println();
        }
    }

    // Las monedas del cliente pasan a su tubo; si esta lleno, a la hucha
    private void guardarMonedasInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            int moneda = (Integer) monedasInsertadas.obtener(0);
            monedasInsertadas.eliminar(0);
            Tubo tubo = buscarTubo(moneda);
            if (tubo.estaLleno()) {
                hucha.agregar(moneda);
                System.out.println("  [Tubo de " + formatear(moneda) + " lleno: moneda a la hucha]");
            } else {
                tubo.meterMoneda();
            }
        }
    }

    // ---------- consultas y mantenimiento ----------

    public void mostrarProductos() {
        System.out.println("--- PRODUCTOS ---");
        int i = 0;
        while (i < canales.tamano()) {
            Canal c = (Canal) canales.obtener(i);
            System.out.println(c.getCodigo() + " - " + c.getNombreProducto() + " - "
                    + formatear(c.getPrecio()) + " - " + c.getExistencias() + " uds");
            i++;
        }
    }

    public void mostrarTubos() {
        System.out.println("--- TUBOS ---");
        int i = 0;
        while (i < tubos.tamano()) {
            Tubo t = (Tubo) tubos.obtener(i);
            System.out.println(formatear(t.getValor()) + ": " + t.getCantidad() + " monedas");
            i++;
        }
        System.out.println("Hucha: " + formatear(getTotalHucha()));
    }

    public int getTotalHucha() {
        int total = 0;
        int i = 0;
        while (i < hucha.tamano()) {
            total += (Integer) hucha.obtener(i);
            i++;
        }
        return total;
    }

    public void recaudar() {
        System.out.println("Recaudado de la hucha: " + formatear(getTotalHucha()));
        hucha.vaciar();
    }

    private String formatear(int centimos) {
        String texto;
        if (centimos >= 100) {
            int resto = centimos % 100;
            texto = (centimos / 100) + "," + (resto < 10 ? "0" + resto : "" + resto) + " EUR";
        } else {
            texto = centimos + " cent";
        }
        return texto;
    }
}
public final class MaquinaExpendedora {
    private final Lista<Canal> canales = new Lista<>();
    private final Monedero monedero;
    private final Pila<Moneda> pagoPendiente = new Pila<>();
    private int saldoCentimos;

    public MaquinaExpendedora(int capacidadPorTipo) {
        monedero = new Monedero(capacidadPorTipo);
    }

    public void agregarCanal(String codigo, Producto producto) {
        if (buscarCanal(codigo) != null) {
            throw new IllegalArgumentException("El código ya existe: " + codigo);
        }
        canales.agregar(new Canal(codigo, producto));
    }

    public void reponer(String codigo, int cantidad) {
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            throw new IllegalArgumentException("No existe el canal " + codigo + ".");
        }
        canal.reponer(cantidad);
    }

    public void cargarMonedas(Moneda moneda, int cantidad) {
        monedero.cargar(moneda, cantidad);
    }

    public int saldoCentimos() {
        return saldoCentimos;
    }

    public String insertarMoneda(Moneda moneda) {
        if (!monedero.puedeAceptar(moneda, pagoPendiente.contar(moneda))) {
            return "Moneda " + moneda + " rechazada: tubo lleno; saldo " + dinero(saldoCentimos) + ".";
        }
        pagoPendiente.apilar(moneda);
        saldoCentimos += moneda.valorCentimos();
        return "Moneda " + moneda + " aceptada; saldo " + dinero(saldoCentimos) + ".";
    }

    public String seleccionar(String codigo) {
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            return "Código " + codigo + " inexistente; saldo conservado: " + dinero(saldoCentimos) + ".";
        }
        if (canal.estaAgotado()) {
            return "Canal " + codigo + " agotado; saldo conservado: " + dinero(saldoCentimos) + ".";
        }

        Producto producto = canal.producto();
        if (saldoCentimos < producto.precioCentimos()) {
            return "Saldo insuficiente para " + producto.nombre() + ": " + dinero(saldoCentimos)
                    + " de " + dinero(producto.precioCentimos()) + "; inserte más dinero o cancele.";
        }

        int cambioCentimos = saldoCentimos - producto.precioCentimos();
        int[] cambio = monedero.buscarCambio(cambioCentimos);
        if (cambio == null) {
            return "Sin cambio exacto: venta rechazada; " + devolverPago();
        }

        String monedasDeCambio = extraerCambio(cambio);
        Producto vendido = canal.vender();
        while (!pagoPendiente.estaVacia()) {
            Moneda moneda = pagoPendiente.desapilar();
            if (!monedero.ingresar(moneda)) {
                throw new IllegalStateException("Se perdió la reserva de capacidad del tubo de " + moneda + ".");
            }
        }
        saldoCentimos = 0;
        return "Dispensado: " + vendido.nombre() + " del canal " + codigo + "; cambio "
                + monedasDeCambio + "; saldo 0 c.";
    }

    public String cancelar() {
        if (pagoPendiente.estaVacia()) {
            return "No hay monedas pendientes; saldo 0 c.";
        }
        return "Compra cancelada; " + devolverPago();
    }

    private String devolverPago() {
        String monedas = vaciarPago();
        saldoCentimos = 0;
        return "devuelto " + monedas + "; saldo 0 c.";
    }

    private String vaciarPago() {
        StringBuilder resultado = new StringBuilder("[");
        boolean primera = true;
        while (!pagoPendiente.estaVacia()) {
            if (!primera) {
                resultado.append(", ");
            }
            resultado.append(pagoPendiente.desapilar());
            primera = false;
        }
        resultado.append("]");
        return resultado.toString();
    }

    private String extraerCambio(int[] combinacion) {
        StringBuilder resultado = new StringBuilder("[");
        boolean primera = true;
        Moneda[] valores = Moneda.values();
        for (int i = 0; i < combinacion.length; i++) {
            for (int j = 0; j < combinacion[i]; j++) {
                Moneda extraida = monedero.sacar(valores[i]);
                if (!primera) {
                    resultado.append(", ");
                }
                resultado.append(extraida);
                primera = false;
            }
        }
        resultado.append("]");
        return resultado.toString();
    }

    private Canal buscarCanal(String codigo) {
        for (int i = 0; i < canales.cantidad(); i++) {
            Canal canal = canales.obtener(i);
            if (canal.codigo().equals(codigo)) {
                return canal;
            }
        }
        return null;
    }

    private String dinero(int centimos) {
        return centimos + " c";
    }
}

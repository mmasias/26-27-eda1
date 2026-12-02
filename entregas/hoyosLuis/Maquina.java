public class Maquina {
    private Lista<Canal> canales;
    private Lista<Tubo> tubos;
    private Pila<Integer> monedasInsertadas;
    private int saldo;
    private int hucha;

    public Maquina() {
        canales = new Lista<>();
        tubos = new Lista<>();
        monedasInsertadas = new Pila<>();
        saldo = 0;
        hucha = 0;
    }

    public void añadirCanal(Canal canal) {
        if (buscarCanal(canal.getCodigo()) != null) {
            System.out.println("  Ya existe un canal con el código " + canal.getCodigo() + ", no se añade.");
            return;
        }
        canales.insertarAlFinal(canal);
    }

    public void añadirTubo(Tubo tubo) {
        tubos.insertarAlFinal(tubo);
    }

    public void cargarMonedas(int valor, int cantidad) {
        Tubo tubo = buscarTubo(valor);
        for (int i = 0; i < cantidad && !tubo.estaLleno(); i++) {
            tubo.guardar();
        }
    }

    public void insertarMoneda(int valor) {
        if (buscarTubo(valor) == null) {
            System.out.println("  Moneda de " + euros(valor) + " no aceptada: sale por la bandeja.");
            return;
        }
        monedasInsertadas.apilar(valor);
        saldo = saldo + valor;
        System.out.println("  Inserta " + euros(valor) + " -> saldo " + euros(saldo));
    }

    public void seleccionar(int codigo) {
        System.out.println("  Pulsa " + codigo);
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            System.out.println("  Código inexistente. Se conserva el saldo de " + euros(saldo) + ".");
            return;
        }
        if (canal.estaAgotado()) {
            System.out.println("  Canal " + codigo + " (" + canal.getProducto() + ") agotado. Se conserva el saldo de " + euros(saldo) + ".");
            return;
        }
        if (saldo < canal.getPrecio()) {
            System.out.println("  Saldo insuficiente: faltan " + euros(canal.getPrecio() - saldo) + ".");
            return;
        }
        int cambio = saldo - canal.getPrecio();
        if (!hayCambio(cambio)) {
            System.out.println("  No hay monedas para dar " + euros(cambio) + " de cambio. Venta rechazada.");
            devolverInsertado();
            return;
        }
        int diaReposicion = canal.dispensar();
        System.out.println("  Dispensa " + canal.getProducto() + " (repuesto el día " + diaReposicion + ").");
        guardarInsertadas();
        entregarCambio(cambio);
        saldo = 0;
    }

    public void cancelar() {
        System.out.println("  Pulsa cancelar.");
        devolverInsertado();
    }

    public boolean hayCambio(int importe) {
        return pagarConTubos(importe, false) == 0;
    }

    public void mostrarTubos() {
        String texto = "  Tubos:";
        for (int i = 0; i < tubos.tamaño(); i++) {
            Tubo tubo = tubos.obtener(i);
            texto = texto + " [" + euros(tubo.getValor()) + ": " + tubo.cantidad() + "/" + tubo.getCapacidad() + "]";
        }
        System.out.println(texto + " Hucha: " + euros(hucha));
    }

    private void entregarCambio(int importe) {
        if (importe == 0) {
            System.out.println("  Sin cambio.");
            return;
        }
        System.out.println("  Cambio de " + euros(importe) + ":");
        pagarConTubos(importe, true);
    }

    private int pagarConTubos(int importe, boolean sacarMonedas) {
        int resto = importe;
        for (int i = 0; i < tubos.tamaño(); i++) {
            Tubo tubo = tubos.obtener(i);
            int disponibles = tubo.cantidad();
            while (resto >= tubo.getValor() && disponibles > 0) {
                if (sacarMonedas) {
                    System.out.println("    devuelve " + euros(tubo.sacar()));
                }
                resto = resto - tubo.getValor();
                disponibles--;
            }
        }
        return resto;
    }

    private void guardarInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            int valor = monedasInsertadas.desapilar();
            Tubo tubo = buscarTubo(valor);
            if (tubo.estaLleno()) {
                hucha = hucha + valor;
                System.out.println("  Tubo de " + euros(valor) + " lleno: la moneda va a la hucha.");
            } else {
                tubo.guardar();
            }
        }
    }

    private void devolverInsertado() {
        if (monedasInsertadas.estaVacia()) {
            System.out.println("  No hay nada que devolver.");
        }
        while (!monedasInsertadas.estaVacia()) {
            System.out.println("    devuelve " + euros(monedasInsertadas.desapilar()));
        }
        saldo = 0;
    }

    private Canal buscarCanal(int codigo) {
        for (int i = 0; i < canales.tamaño(); i++) {
            if (canales.obtener(i).getCodigo() == codigo) {
                return canales.obtener(i);
            }
        }
        return null;
    }

    private Tubo buscarTubo(int valor) {
        for (int i = 0; i < tubos.tamaño(); i++) {
            if (tubos.obtener(i).getValor() == valor) {
                return tubos.obtener(i);
            }
        }
        return null;
    }

    private String euros(int centimos) {
        return (centimos / 100) + "," + String.format("%02d", centimos % 100) + "€";
    }
}

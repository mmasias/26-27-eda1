public class Maquina {
    private Lista<Canal> canales;
    private Tubo[] tubos;
    private Pila<Moneda> monedasInsertadas;
    private int saldo;
    private int cajon;

    public Maquina(int capacidadTubos) {
        canales = new Lista<>();
        tubos = new Tubo[Moneda.VALORES.length];
        for (int i = 0; i < tubos.length; i++) {
            tubos[i] = new Tubo(Moneda.VALORES[i], capacidadTubos);
        }
        monedasInsertadas = new Pila<>();
        saldo = 0;
        cajon = 0;
    }

    public void instalarCanal(int codigo, String producto, int precio) {
        assert buscarCanal(codigo) == null;
        canales.insertar(new Canal(codigo, producto, precio));
    }

    public void reponer(int codigo, int cantidad, String dia) {
        Canal canal = buscarCanal(codigo);
        assert canal != null;
        canal.reponer(cantidad, dia);
    }

    public void cargarCambio(int valor, int cantidad) {
        Tubo tubo = tuboDe(valor);
        for (int i = 0; i < cantidad; i++) {
            tubo.meter(new Moneda(valor));
        }
    }

    public void insertarMoneda(Moneda moneda) {
        monedasInsertadas.apilar(moneda);
        saldo = saldo + moneda.getValor();
        mostrar("Inserta " + moneda + " -> saldo " + Moneda.importe(saldo));
    }

    public void seleccionar(int codigo) {
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            mostrar("Pulsa " + codigo + " -> codigo inexistente. " + saldoConservado());
        } else if (canal.estaAgotado()) {
            mostrar("Pulsa " + codigo + " -> canal agotado. " + saldoConservado());
        } else if (saldo < canal.getPrecio()) {
            mostrar("Pulsa " + codigo + " -> saldo insuficiente, faltan " + Moneda.importe(canal.getPrecio() - saldo));
        } else if (!hayCambio(saldo - canal.getPrecio())) {
            mostrar("Pulsa " + codigo + " -> sin cambio para " + Moneda.importe(saldo - canal.getPrecio()) + ", no se vende. " + saldoConservado());
        } else {
            vender(canal);
        }
    }

    public void cancelar() {
        if (monedasInsertadas.estaVacia()) {
            mostrar("Cancela -> nada que devolver");
        } else {
            String devueltas = devolverInsertadas();
            mostrar("Cancela -> devuelve " + Moneda.importe(saldo) + ":" + devueltas);
            saldo = 0;
        }
    }

    public void mostrarMonedero() {
        String texto = "Tubos:";
        for (int i = 0; i < tubos.length; i++) {
            texto = texto + " " + tubos[i];
        }
        mostrar(texto + " | Cajon: " + Moneda.importe(cajon));
    }

    private void vender(Canal canal) {
        int cambio = saldo - canal.getPrecio();
        Producto producto = canal.dispensar();
        mostrar("Pulsa " + canal.getCodigo() + " -> sale " + producto);
        if (cambio > 0) {
            mostrar("Cambio de " + Moneda.importe(cambio) + ":" + darCambio(cambio));
        }
        guardarInsertadas();
        saldo = 0;
    }

    private boolean hayCambio(int importe) {
        int restante = importe;
        for (int i = 0; i < tubos.length; i++) {
            restante = restante - monedasAUsar(tubos[i], restante) * tubos[i].getValor();
        }
        return restante == 0;
    }

    private String darCambio(int importe) {
        String entregadas = "";
        int restante = importe;
        for (int i = 0; i < tubos.length; i++) {
            int usar = monedasAUsar(tubos[i], restante);
            for (int j = 0; j < usar; j++) {
                entregadas = entregadas + " " + tubos[i].sacar();
            }
            restante = restante - usar * tubos[i].getValor();
        }
        return entregadas;
    }

    private int monedasAUsar(Tubo tubo, int restante) {
        return Math.min(restante / tubo.getValor(), tubo.getCantidad());
    }

    private void guardarInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            guardar(monedasInsertadas.desapilar());
        }
    }

    private void guardar(Moneda moneda) {
        Tubo tubo = tuboDe(moneda.getValor());
        if (tubo.estaLleno()) {
            cajon = cajon + moneda.getValor();
            mostrar("Tubo de " + moneda + " lleno -> la moneda va al cajon");
        } else {
            tubo.meter(moneda);
        }
    }

    private String devolverInsertadas() {
        String devueltas = "";
        while (!monedasInsertadas.estaVacia()) {
            devueltas = devueltas + " " + monedasInsertadas.desapilar();
        }
        return devueltas;
    }

    private String saldoConservado() {
        return "Saldo conservado: " + Moneda.importe(saldo);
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

    private Tubo tuboDe(int valor) {
        int i = 0;
        while (tubos[i].getValor() != valor) {
            i++;
        }
        return tubos[i];
    }

    private void mostrar(String texto) {
        System.out.println("  " + texto);
    }
}

package entregas.aguilarAdriana;


class MaquinaExpendedora {

    private static final int[] VALORES_ACEPTADOS = { 200, 100, 50, 20, 10, 5 };
    private static final int LIMITE_INTENTOS = 3;

    private Lista<Canal> canales;
    private Lista<TuboMonedas> tubos;
    private GestorMonedaCompraEnCurso compraEnCurso;
    private int almacen;
    private int intentosFallidos;

    MaquinaExpendedora(int capacidadTubos) {
        canales = new Lista<>();
        tubos = new Lista<>();
        compraEnCurso = new GestorMonedaCompraEnCurso();
        almacen = 0;
        intentosFallidos = 0;
        for (int i = 0; i < VALORES_ACEPTADOS.length; i++) {
            tubos.insertarAlFinal(new TuboMonedas(VALORES_ACEPTADOS[i], capacidadTubos));
        }
    }


    void instalarCanal(int codigo, int precio) {
        assert buscarCanal(codigo) == null : "Ya existe el canal " + codigo;
        canales.insertarAlFinal(new Canal(codigo, precio));
    }

    void reponerCanal(int codigo, int unidades) {
        Canal canal = buscarCanal(codigo);
        assert canal != null : "No existe el canal " + codigo;
        for (int i = 0; i < unidades; i++) {
            canal.reponer();
        }
    }

    void cargarTubo(int valor, int monedas) {
        TuboMonedas tubo = buscarTubo(valor);
        assert tubo != null : "No hay tubo de " + valor + " c";
        for (int i = 0; i < monedas; i++) {
            tubo.meter();
        }
    }


    void insertarMoneda(int valor) {
        if (buscarTubo(valor) == null) {
            System.out.println("  Moneda de " + valor + " c no aceptada: se devuelve");
        } else {
            compraEnCurso.insertar(valor);
            System.out.println("  Moneda de " + valor + " c. Saldo: " + saldo() + " c");
        }
    }

    void seleccionar(int codigo) {
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            registrarCodigoInexistente();
        } else {
            intentosFallidos = 0;
            atenderCanal(canal);
        }
    }

    void cancelarCompra() {
        intentosFallidos = 0;
        if (!compraEnCurso.estaVacia()) {
            System.out.println("  Compra cancelada");
            devolverDineroUsuario();
        }
    }

    private void registrarCodigoInexistente() {
        intentosFallidos++;
        if (intentosFallidos == LIMITE_INTENTOS) {
            System.out.println("  " + LIMITE_INTENTOS + " códigos inexistentes seguidos: se devuelve el dinero");
            devolverDineroUsuario();
            intentosFallidos = 0;
        } else {
            System.out.println("  Código inexistente (" + intentosFallidos + " de " + LIMITE_INTENTOS
                    + "). Saldo: " + saldo() + " c");
        }
    }

    private void atenderCanal(Canal canal) {
        int saldo = saldo();
        int precio = canal.getPrecio();
        if (!canal.estaDisponible()) {
            System.out.println("  Canal " + canal.getCodigo() + " agotado: se devuelve el dinero");
            devolverDineroUsuario();
        } else if (saldo < precio) {
            System.out.println("  Saldo insuficiente: faltan " + (precio - saldo)
                    + " c. Inserte más monedas o cancele");
        } else if (!hayCambio(saldo - precio)) {
            System.out.println("  Sin cambio para " + (saldo - precio) + " c: se devuelve el dinero");
            devolverDineroUsuario();
        } else {
            efectuarVenta(canal, saldo - precio);
        }
    }


    private void efectuarVenta(Canal canal, int cambio) {
        int unidad = canal.vender();
        System.out.println("  Sale la unidad nº " + unidad + " del canal " + canal.getCodigo());
        pagarCambio(cambio);
        guardarMonedasCompra();
    }

    private Canal buscarCanal(int codigo) {
        Canal encontrado = null;
        int i = 0;
        while (encontrado == null && i < canales.tamano()) {
            if (canales.obtener(i).getCodigo() == codigo) {
                encontrado = canales.obtener(i);
            }
            i++;
        }
        return encontrado;
    }

    private TuboMonedas buscarTubo(int valor) {
        TuboMonedas encontrado = null;
        int i = 0;
        while (encontrado == null && i < tubos.tamano()) {
            if (tubos.obtener(i).getValor() == valor) {
                encontrado = tubos.obtener(i);
            }
            i++;
        }
        return encontrado;
    }

    private boolean hayCambio(int importe) {
        int pendiente = importe;
        int i = 0;
        while (pendiente > 0 && i < tubos.tamano()) {
            TuboMonedas tubo = tubos.obtener(i);
            int quePuedoUsar = Math.min(pendiente / tubo.getValor(), tubo.getCantidad());
            pendiente -= quePuedoUsar * tubo.getValor();
            i++;
        }
        return pendiente == 0;
    }

    private void pagarCambio(int importe) {
        assert hayCambio(importe) : "Se intenta pagar un cambio que no hay";
        int pendiente = importe;
        int i = 0;
        while (pendiente > 0 && i < tubos.tamano()) {
            TuboMonedas tubo = tubos.obtener(i);
            while (pendiente >= tubo.getValor() && !tubo.estaVacio()) {
                pendiente -= tubo.sacar();
                System.out.println("  Cambio: " + tubo.getValor() + " c");
            }
            i++;
        }
    }

    private void guardarMonedasCompra() {
        while (!compraEnCurso.estaVacia()) {
            int moneda = compraEnCurso.sacarMoneda();
            TuboMonedas tubo = buscarTubo(moneda);
            if (tubo.estaLleno()) {
                almacen += moneda;
            } else {
                tubo.meter();
            }
        }
    }

    private void devolverDineroUsuario() {
        while (!compraEnCurso.estaVacia()) {
            System.out.println("  Devuelve: " + compraEnCurso.sacarMoneda() + " c");
        }
    }

    int saldo() {
        return compraEnCurso.calcularSaldo();
    }

    int getAlmacen() {
        return almacen;
    }

    int getIntentosFallidos() {
        return intentosFallidos;
    }

    int monedasEnTubo(int valor) {
        TuboMonedas tubo = buscarTubo(valor);
        assert tubo != null : "No hay tubo de " + valor + " c";
        return tubo.getCantidad();
    }

    int unidadesEnCanal(int codigo) {
        Canal canal = buscarCanal(codigo);
        assert canal != null : "No existe el canal " + codigo;
        return canal.unidadesDisponibles();
    }
}

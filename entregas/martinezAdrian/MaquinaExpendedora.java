public class MaquinaExpendedora {

    private Lista<Canal> canales;
    private Lista<Tubo> tubos;
    private Pila monedasInsertadas;
    private int saldo;
    private int cajaSobrantes;

    public MaquinaExpendedora(int capacidadPorTubo) {
        assert capacidadPorTubo > 0 : "La capacidad por tubo debe ser positiva";
        this.canales = new Lista<>();
        this.tubos = new Lista<>();
        this.tubos.insertarAlFinal(new Tubo(200, capacidadPorTubo));
        this.tubos.insertarAlFinal(new Tubo(100, capacidadPorTubo));
        this.tubos.insertarAlFinal(new Tubo(50, capacidadPorTubo));
        this.tubos.insertarAlFinal(new Tubo(20, capacidadPorTubo));
        this.tubos.insertarAlFinal(new Tubo(10, capacidadPorTubo));
        this.tubos.insertarAlFinal(new Tubo(5, capacidadPorTubo));
        this.monedasInsertadas = new Pila();
        this.saldo = 0;
        this.cajaSobrantes = 0;
    }

    public void agregarCanal(Canal canal) {
        if (buscarCanal(canal.getCodigo()) == null) {
            canales.insertarAlFinal(canal);
        }
    }

    public void reponerCanal(int codigo, int diaReposicion, int cantidad) {
        Canal canal = buscarCanal(codigo);
        if (canal != null) {
            canal.reponer(diaReposicion, cantidad);
        }
    }

    public int reponerTubo(int valorMoneda, int cantidad) {
        assert cantidad > 0 : "La cantidad a reponer debe ser positiva";
        Tubo tubo = buscarTubo(valorMoneda);
        if (tubo == null) {
            return cantidad;
        }
        int noCaben = 0;
        for (int i = 0; i < cantidad; i++) {
            if (!tubo.estaLleno()) {
                tubo.meterMoneda();
            } else {
                noCaben++;
            }
        }
        return noCaben;
    }

    public void insertarMoneda(int valorMoneda) {
        if (buscarTubo(valorMoneda) == null) {
            System.out.println("Inserta " + valorMoneda + " cts -> moneda no aceptada, devuelta");
            return;
        }
        monedasInsertadas.apilar(valorMoneda);
        saldo += valorMoneda;
        System.out.println("Inserta " + valorMoneda + " cts. Saldo: " + saldo + " cts");
    }

    public void seleccionarCanal(int codigo) {
        System.out.println("Selecciona canal " + codigo);
        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println("  Codigo inexistente. Saldo conservado: " + saldo + " cts");
        } else if (!canal.quedanUnidades()) {
            System.out.println("  Canal agotado (" + canal.getProducto() + "). Saldo conservado: " + saldo + " cts");
        } else if (saldo < canal.getPrecio()) {
            int falta = canal.getPrecio() - saldo;
            System.out.println("  Saldo insuficiente, faltan " + falta + " cts. Saldo: " + saldo + " cts");
        } else {
            int cambio = saldo - canal.getPrecio();
            int[] monedasCambio = calcularCambio(cambio);
            if (monedasCambio == null) {
                System.out.println("  No hay cambio disponible para " + cambio + " cts, venta cancelada");
                cancelar();
            } else {
                completarVenta(canal, cambio, monedasCambio);
            }
        }
    }

    public void cancelar() {
        if (monedasInsertadas.estaVacia()) {
            System.out.println("  Sin saldo que devolver");
            return;
        }
        System.out.print("  Devuelve:");
        while (!monedasInsertadas.estaVacia()) {
            System.out.print(" " + monedasInsertadas.desapilar());
        }
        System.out.println();
        saldo = 0;
    }

    public int getSaldo() {
        return saldo;
    }

    public int getCajaSobrantes() {
        return cajaSobrantes;
    }

    private void completarVenta(Canal canal, int cambio, int[] monedasCambio) {
        int dia = canal.dispensar();
        System.out.println("  Dispensa: " + canal.getProducto() + " (repuesto dia " + dia + ")");
        if (cambio > 0) {
            entregarCambio(monedasCambio);
        }
        guardarMonedasInsertadas();
        saldo = 0;
    }

    private int[] calcularCambio(int cambio) {
        int[] seleccion = new int[tubos.tamanio()];
        int restante = cambio;
        for (int i = 0; i < tubos.tamanio(); i++) {
            Tubo tubo = tubos.obtener(i);
            int usadas = Math.min(tubo.getCantidad(), restante / tubo.getValorMoneda());
            seleccion[i] = usadas;
            restante -= usadas * tubo.getValorMoneda();
        }
        return restante == 0 ? seleccion : null;
    }

    private void entregarCambio(int[] monedasCambio) {
        System.out.print("  Cambio:");
        for (int i = 0; i < tubos.tamanio(); i++) {
            Tubo tubo = tubos.obtener(i);
            for (int j = 0; j < monedasCambio[i]; j++) {
                System.out.print(" " + tubo.sacarMoneda());
            }
        }
        System.out.println();
    }

    private void guardarMonedasInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            Tubo tubo = buscarTubo(moneda);
            if (tubo.estaLleno()) {
                cajaSobrantes += moneda;
                System.out.println("  Tubo de " + moneda + " cts lleno -> a caja de sobrantes (total: "
                        + cajaSobrantes + " cts)");
            } else {
                tubo.meterMoneda();
            }
        }
    }

    private Canal buscarCanal(int codigo) {
        for (int i = 0; i < canales.tamanio(); i++) {
            Canal canal = canales.obtener(i);
            if (canal.getCodigo() == codigo) {
                return canal;
            }
        }
        return null;
    }

    private Tubo buscarTubo(int valorMoneda) {
        for (int i = 0; i < tubos.tamanio(); i++) {
            Tubo tubo = tubos.obtener(i);
            if (tubo.getValorMoneda() == valorMoneda) {
                return tubo;
            }
        }
        return null;
    }
}

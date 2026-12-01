public class MaquinaExpendedora {
    private static final int[] VALORES = {200, 100, 50, 20, 10, 5};

    private ListaCanales canales;
    private PilaMonedas[] tubosCambio;
    private PilaMonedas monedasEnCurso;
    private PilaMonedas cajaSobrante;
    private int saldoActual;

    public MaquinaExpendedora(int capacidadPorTubo) {
        this.canales = new ListaCanales();
        this.tubosCambio = new PilaMonedas[VALORES.length];
        for (int i = 0; i < VALORES.length; i++) {
            this.tubosCambio[i] = new PilaMonedas(capacidadPorTubo);
        }
        this.monedasEnCurso = new PilaMonedas(-1);
        this.cajaSobrante = new PilaMonedas(-1);
        this.saldoActual = 0;
    }

    public void agregarCanal(Canal canal) {
        this.canales.agregar(canal);
    }

    public void cargarTubo(int valorMoneda, int cantidad) {
        int indice = this.indiceValor(valorMoneda);
        if (indice == -1) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (!this.tubosCambio[indice].apilar(valorMoneda)) {
                break;
            }
        }
    }

    public void insertarMoneda(int valorMoneda) {
        if (this.indiceValor(valorMoneda) == -1) {
            System.out.println("Moneda no válida: " + valorMoneda + "c");
            return;
        }
        this.monedasEnCurso.apilar(valorMoneda);
        this.saldoActual += valorMoneda;
        System.out.println("Insertada moneda de " + this.formatear(valorMoneda)
                + " | Saldo actual: " + this.formatear(this.saldoActual));
    }

    public void seleccionarCanal(int codigo) {
        Canal canal = this.canales.buscarPorCodigo(codigo);

        if (canal == null) {
            System.out.println("Error: el código " + codigo + " no existe. Saldo mantenido: "
                    + this.formatear(this.saldoActual));
            return;
        }
        if (!canal.tieneUnidades()) {
            System.out.println("Error: canal " + codigo + " agotado. Saldo mantenido: "
                    + this.formatear(this.saldoActual));
            return;
        }
        if (this.saldoActual < canal.getPrecio()) {
            int faltante = canal.getPrecio() - this.saldoActual;
            System.out.println("Saldo insuficiente. Faltan " + this.formatear(faltante)
                    + ". Saldo mantenido: " + this.formatear(this.saldoActual));
            return;
        }

        int cambioNecesario = this.saldoActual - canal.getPrecio();
        int[] planCambio = this.calcularCambio(cambioNecesario);

        if (planCambio == null) {
            System.out.println("Error: sin monedas suficientes para devolver "
                    + this.formatear(cambioNecesario) + ". Se cancela la compra.");
            this.cancelar();
            return;
        }

        this.guardarMonedasEnCurso();
        Producto entregado = canal.dispensar();
        System.out.println("Dispensado canal " + codigo + ": " + entregado);
        this.entregarCambio(planCambio);
        this.saldoActual = 0;
    }

    public void cancelar() {
        if (this.monedasEnCurso.estaVacia()) {
            System.out.println("Operación cancelada. No había monedas insertadas.");
            return;
        }
        System.out.print("Operación cancelada. Devueltas las monedas insertadas:");
        while (!this.monedasEnCurso.estaVacia()) {
            int moneda = this.monedasEnCurso.desapilar();
            System.out.print(" [" + this.formatear(moneda) + "]");
        }
        System.out.println();
        this.saldoActual = 0;
    }

    public void mostrarEstadoMonedero() {
        System.out.print("Tubos de cambio -> ");
        for (int i = 0; i < VALORES.length; i++) {
            System.out.print(this.formatear(VALORES[i]) + ":"
                    + this.tubosCambio[i].getCantidad() + "/"
                    + this.tubosCambio[i].getCapacidadMaxima() + "  ");
        }
        System.out.println("| Caja sobrante: " + this.cajaSobrante.getCantidad() + " monedas");
    }

    private int[] calcularCambio(int cambio) {
        int[] aSacar = new int[VALORES.length];
        int restante = cambio;

        for (int i = 0; i < VALORES.length; i++) {
            int disponibles = this.tubosCambio[i].getCantidad();
            while (restante >= VALORES[i] && aSacar[i] < disponibles) {
                restante -= VALORES[i];
                aSacar[i]++;
            }
        }
        if (restante > 0) {
            return null;
        }
        return aSacar;
    }

    private void guardarMonedasEnCurso() {
        while (!this.monedasEnCurso.estaVacia()) {
            int moneda = this.monedasEnCurso.desapilar();
            int indice = this.indiceValor(moneda);
            if (!this.tubosCambio[indice].apilar(moneda)) {
                this.cajaSobrante.apilar(moneda);
                System.out.println("Tubo de " + this.formatear(moneda)
                        + " lleno -> moneda desviada a caja sobrante.");
            }
        }
    }

    private void entregarCambio(int[] planCambio) {
        boolean hayCambio = false;
        System.out.print("Cambio entregado:");
        for (int i = 0; i < VALORES.length; i++) {
            for (int j = 0; j < planCambio[i]; j++) {
                int moneda = this.tubosCambio[i].desapilar();
                System.out.print(" [" + this.formatear(moneda) + "]");
                hayCambio = true;
            }
        }
        if (!hayCambio) {
            System.out.print(" 0,00€ (importe exacto)");
        }
        System.out.println();
    }

    private int indiceValor(int valorMoneda) {
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == valorMoneda) {
                return i;
            }
        }
        return -1;
    }

    private String formatear(int centimos) {
        int euros = centimos / 100;
        int resto = centimos % 100;
        return euros + "," + (resto < 10 ? "0" : "") + resto + "€";
    }
}
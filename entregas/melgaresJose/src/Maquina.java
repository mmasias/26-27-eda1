import estructuras.Cola;
import estructuras.Lista;
import estructuras.Pila;

public class Maquina {
    private final int cantidadProductos = 8;
    private final int capacidadCinta = 10;
    private final int cantidadDenominaciones = 7;
    private final int[] denominaciones = { 200, 100, 50, 20, 10, 5, 1 };
    private final int capacidadTubo;
    private int[][] tubosMonedas;
    private int[] cantidadEnTubo;
    private int[] monedasInsertadas;
    private int saldoActual;
    private int cajaRecaudacion;
    private Lista catalogo;
    private Pila[] cintas;
    private Cola bandejaSalida;

    public Maquina() {
        this(15, 5);
    }

    public Maquina(int capacidadTubo, int stockInicial) {
        if (capacidadTubo <= 0) {
            this.capacidadTubo = 15;
        } else {
            this.capacidadTubo = capacidadTubo;
        }
        int stockValido = stockInicial;
        if (stockValido < 0) {
            stockValido = 0;
        } else if (stockValido > capacidadCinta) {
            stockValido = capacidadCinta;
        }
        tubosMonedas = new int[cantidadDenominaciones][this.capacidadTubo];
        cantidadEnTubo = new int[cantidadDenominaciones];
        monedasInsertadas = new int[cantidadDenominaciones];
        saldoActual = 0;
        cajaRecaudacion = 0;
        catalogo = new Lista();
        cintas = new Pila[cantidadProductos];
        bandejaSalida = new Cola();
        cargarCatalogoInicial();
        cargarCintasIniciales(stockValido);
        cargarMonedasIniciales();
    }

    private void cargarCatalogoInicial() {
        catalogo.agregarAlFinal("A1|Agua mineral|100");
        catalogo.agregarAlFinal("A2|Refresco cola|150");
        catalogo.agregarAlFinal("A3|Zumo naranja|140");
        catalogo.agregarAlFinal("B1|Patatas fritas|120");
        catalogo.agregarAlFinal("B2|Galletas chocolate|135");
        catalogo.agregarAlFinal("B3|Barrita energetica|160");
        catalogo.agregarAlFinal("C1|Cafe con leche|110");
        catalogo.agregarAlFinal("C2|Chicles menta|85");
    }

    private void cargarCintasIniciales(int stockInicial) {
        for (int i = 0; i < cantidadProductos; i++) {
            cintas[i] = new Pila();
            String registro = catalogo.elementoEn(i);
            String nombre = Auxiliar.extraerCampo(registro, 1);
            for (int j = 0; j < stockInicial; j++) {
                cintas[i].apilar(nombre);
            }
        }
    }

    private void cargarMonedasIniciales() {
        int monedasPorTubo = capacidadTubo / 2;
        if (monedasPorTubo == 0) {
            monedasPorTubo = 1;
        }
        for (int i = 0; i < cantidadDenominaciones; i++) {
            for (int j = 0; j < monedasPorTubo; j++) {
                entrarMonedaPorArriba(i);
            }
        }
    }

    private boolean entrarMonedaPorArriba(int indiceDenominacion) {
        if (indiceDenominacion < 0 || indiceDenominacion >= cantidadDenominaciones) {
            return false;
        }
        if (cantidadEnTubo[indiceDenominacion] >= capacidadTubo) {
            return false;
        }
        tubosMonedas[indiceDenominacion][cantidadEnTubo[indiceDenominacion]] = denominaciones[indiceDenominacion];
        cantidadEnTubo[indiceDenominacion]++;
        return true;
    }

    private int salirMonedaPorDebajo(int indiceDenominacion) {
        if (indiceDenominacion < 0 || indiceDenominacion >= cantidadDenominaciones) {
            return 0;
        }
        if (cantidadEnTubo[indiceDenominacion] <= 0) {
            return 0;
        }
        int moneda = tubosMonedas[indiceDenominacion][0];
        int limite = cantidadEnTubo[indiceDenominacion] - 1;
        for (int i = 0; i < limite; i++) {
            tubosMonedas[indiceDenominacion][i] = tubosMonedas[indiceDenominacion][i + 1];
        }
        tubosMonedas[indiceDenominacion][limite] = 0;
        cantidadEnTubo[indiceDenominacion]--;
        return moneda;
    }

    private int contarStock(Pila cinta) {
        Pila auxiliar = new Pila();
        int contador = 0;
        while (!cinta.estaVacia()) {
            auxiliar.apilar(cinta.desapilar());
            contador++;
        }
        while (!auxiliar.estaVacia()) {
            cinta.apilar(auxiliar.desapilar());
        }
        return contador;
    }

    private boolean calcularCambio(int restante, int indice, int[] disponibles, int[] resultado) {
        if (restante == 0) {
            return true;
        }
        if (indice >= cantidadDenominaciones) {
            return false;
        }
        int maximoPosibleRestante = 0;
        for (int j = indice; j < cantidadDenominaciones; j++) {
            maximoPosibleRestante += disponibles[j] * denominaciones[j];
        }
        if (restante > maximoPosibleRestante) {
            return false;
        }
        int valor = denominaciones[indice];
        int maximoMonedas = restante / valor;
        if (maximoMonedas > disponibles[indice]) {
            maximoMonedas = disponibles[indice];
        }
        for (int cantidad = maximoMonedas; cantidad >= 0; cantidad--) {
            resultado[indice] = cantidad;
            if (calcularCambio(restante - cantidad * valor, indice + 1, disponibles, resultado)) {
                return true;
            }
        }
        resultado[indice] = 0;
        return false;
    }

    private void devolverMonedasInsertadas() {
        System.out.println("Devolviendo " + Auxiliar.formatearImporte(saldoActual) + ":");
        for (int i = 0; i < cantidadDenominaciones; i++) {
            if (monedasInsertadas[i] > 0) {
                System.out.println("  -> " + monedasInsertadas[i] + " moneda(s) de " + Auxiliar.nombreMoneda(denominaciones[i]));
                monedasInsertadas[i] = 0;
            }
        }
        saldoActual = 0;
    }

    public void insertarMoneda(int valorCentimos) {
        int indice = Auxiliar.buscarIndice(denominaciones, valorCentimos);
        if (indice == -1) {
            System.out.println("Moneda no aceptada: " + valorCentimos + " centimos.");
            return;
        }
        monedasInsertadas[indice]++;
        saldoActual += denominaciones[indice];
        System.out.println("Moneda insertada: " + Auxiliar.nombreMoneda(denominaciones[indice]) + " | Saldo actual: " + Auxiliar.formatearImporte(saldoActual));
    }

    public boolean comprarProducto(String codigo) {
        String codigoNormalizado = codigo == null ? "" : codigo.trim().toUpperCase();
        if (codigoNormalizado.isEmpty()) {
            System.out.println("Codigo inexistente. El saldo actual (" + Auxiliar.formatearImporte(saldoActual) + ") se conserva.");
            return false;
        }
        int indiceProducto = catalogo.buscarIndicePorPrefijo(codigoNormalizado + "|");
        if (indiceProducto == -1) {
            System.out.println("Codigo inexistente: " + codigoNormalizado + ". El saldo actual (" + Auxiliar.formatearImporte(saldoActual) + ") se conserva.");
            return false;
        }
        String registro = catalogo.elementoEn(indiceProducto);
        String nombre = Auxiliar.extraerCampo(registro, 1);
        int precio = Auxiliar.textoAEntero(Auxiliar.extraerCampo(registro, 2));
        if (cintas[indiceProducto].estaVacia()) {
            System.out.println("Canal agotado: " + nombre + " (" + codigoNormalizado + "). No se dispensa producto y el saldo (" + Auxiliar.formatearImporte(saldoActual) + ") se conserva.");
            return false;
        }
        if (saldoActual < precio) {
            int faltante = precio - saldoActual;
            System.out.println("Saldo insuficiente para " + nombre + " (" + Auxiliar.formatearImporte(precio) + "). Compra rechazada; faltan " + Auxiliar.formatearImporte(faltante) + ". Saldo conservado: " + Auxiliar.formatearImporte(saldoActual) + ".");
            return false;
        }
        int cambioRequerido = saldoActual - precio;
        int[] disponibles = new int[cantidadDenominaciones];
        for (int i = 0; i < cantidadDenominaciones; i++) {
            int total = cantidadEnTubo[i] + monedasInsertadas[i];
            if (total > capacidadTubo) {
                total = capacidadTubo;
            }
            disponibles[i] = total;
        }
        int[] monedasCambio = new int[cantidadDenominaciones];
        if (!calcularCambio(cambioRequerido, 0, disponibles, monedasCambio)) {
            System.out.println("Sin monedas suficientes para devolver el cambio (" + Auxiliar.formatearImporte(cambioRequerido) + "). Venta rechazada.");
            devolverMonedasInsertadas();
            return false;
        }
        for (int i = 0; i < cantidadDenominaciones; i++) {
            for (int k = 0; k < monedasInsertadas[i]; k++) {
                if (!entrarMonedaPorArriba(i)) {
                    cajaRecaudacion += denominaciones[i];
                    System.out.println("Tubo de " + Auxiliar.nombreMoneda(denominaciones[i]) + " lleno: moneda derivada a caja de recaudacion.");
                }
            }
            monedasInsertadas[i] = 0;
        }
        String productoEntregado = cintas[indiceProducto].desapilar();
        bandejaSalida.encolar(productoEntregado);
        saldoActual = 0;
        System.out.println("Producto dispensado a la bandeja: " + productoEntregado);
        if (cambioRequerido > 0) {
            System.out.println("Cambio devuelto (" + Auxiliar.formatearImporte(cambioRequerido) + "):");
            for (int i = 0; i < cantidadDenominaciones; i++) {
                for (int k = 0; k < monedasCambio[i]; k++) {
                    int monedaDevuelta = salirMonedaPorDebajo(i);
                    System.out.println("  -> " + Auxiliar.nombreMoneda(monedaDevuelta));
                }
            }
        }
        return true;
    }

    public void cancelarOperacion() {
        if (saldoActual == 0) {
            System.out.println("No hay saldo para devolver.");
            return;
        }
        System.out.println("Operacion cancelada a mitad de compra.");
        devolverMonedasInsertadas();
    }

    public void recogerBandeja() {
        if (bandejaSalida.estaVacia()) {
            System.out.println("La bandeja de salida esta vacia.");
            return;
        }
        System.out.println("Recogiendo productos de la bandeja:");
        while (!bandejaSalida.estaVacia()) {
            System.out.println("  -> " + bandejaSalida.desencolar());
        }
    }

    public void reponerCanal(String codigo, int cantidad) {
        String codigoNormalizado = codigo == null ? "" : codigo.trim().toUpperCase();
        int indice = catalogo.buscarIndicePorPrefijo(codigoNormalizado + "|");
        if (indice == -1) {
            System.out.println("Codigo no encontrado: " + codigoNormalizado);
            return;
        }
        if (cantidad <= 0) {
            System.out.println("Cantidad de reposicion no valida.");
            return;
        }
        int stockActual = contarStock(cintas[indice]);
        int espacioDisponible = capacidadCinta - stockActual;
        int aReponer = cantidad > espacioDisponible ? espacioDisponible : cantidad;
        String nombre = Auxiliar.extraerCampo(catalogo.elementoEn(indice), 1);
        for (int i = 0; i < aReponer; i++) {
            cintas[indice].apilar(nombre);
        }
        System.out.println("Repuestas " + aReponer + " unidades de " + nombre + " en el canal " + codigoNormalizado + ".");
    }

    public void cargarMonedasTubo(int valorCentimos, int cantidad) {
        int indice = Auxiliar.buscarIndice(denominaciones, valorCentimos);
        if (indice == -1) {
            System.out.println("Denominacion no valida.");
            return;
        }
        if (cantidad <= 0) {
            System.out.println("Cantidad no valida.");
            return;
        }
        int insertadasTubo = 0;
        int enviadasCaja = 0;
        for (int i = 0; i < cantidad; i++) {
            if (entrarMonedaPorArriba(indice)) {
                insertadasTubo++;
            } else {
                cajaRecaudacion += denominaciones[indice];
                enviadasCaja++;
            }
        }
        System.out.println("Carga de " + Auxiliar.nombreMoneda(valorCentimos) + ": " + insertadasTubo + " al tubo, " + enviadasCaja + " a caja de recaudacion.");
    }

    public void vaciarTubosCambio() {
        for (int i = 0; i < cantidadDenominaciones; i++) {
            while (cantidadEnTubo[i] > 0) {
                salirMonedaPorDebajo(i);
            }
        }
        System.out.println("Tubos de cambio vaciados.");
    }

    public void mostrarCatalogo() {
        System.out.println("--- CATALOGO ---");
        for (int i = 0; i < catalogo.contarElementos(); i++) {
            String registro = catalogo.elementoEn(i);
            String codigo = Auxiliar.extraerCampo(registro, 0);
            String nombre = Auxiliar.extraerCampo(registro, 1);
            int precio = Auxiliar.textoAEntero(Auxiliar.extraerCampo(registro, 2));
            int stock = contarStock(cintas[i]);
            String estadoStock = stock > 0 ? stock + " uds" : "AGOTADO";
            System.out.println(codigo + " | " + nombre + " | " + Auxiliar.formatearImporte(precio) + " | " + estadoStock);
        }
    }

    public void mostrarEstadoInterno() {
        int totalTubos = 0;
        System.out.println("--- ESTADO INTERNO ---");
        System.out.println("Saldo en espera: " + Auxiliar.formatearImporte(saldoActual));
        for (int i = 0; i < cantidadDenominaciones; i++) {
            int subtotal = cantidadEnTubo[i] * denominaciones[i];
            totalTubos += subtotal;
            System.out.println(Auxiliar.nombreMoneda(denominaciones[i]) + ": " + cantidadEnTubo[i] + "/" + capacidadTubo + " (" + Auxiliar.formatearImporte(subtotal) + ")");
        }
        System.out.println("Total en tubos: " + Auxiliar.formatearImporte(totalTubos));
        System.out.println("Total en caja de recaudacion: " + Auxiliar.formatearImporte(cajaRecaudacion));
    }
}

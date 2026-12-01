public class Expendedora {

    private Lista<Canal> canales;
    private Lista<Tubo> tubosDeCambio;
    private Pila monedasDelCliente;
    private int saldo;
    private int cajaDeSobrantes;

    public Expendedora(int capacidadDeCadaTubo) {
        canales = new Lista<>();
        tubosDeCambio = new Lista<>();
        tubosDeCambio.insertarAlFinal(new Tubo(200, capacidadDeCadaTubo));
        tubosDeCambio.insertarAlFinal(new Tubo(100, capacidadDeCadaTubo));
        tubosDeCambio.insertarAlFinal(new Tubo(50, capacidadDeCadaTubo));
        tubosDeCambio.insertarAlFinal(new Tubo(20, capacidadDeCadaTubo));
        tubosDeCambio.insertarAlFinal(new Tubo(10, capacidadDeCadaTubo));
        tubosDeCambio.insertarAlFinal(new Tubo(5, capacidadDeCadaTubo));
        monedasDelCliente = new Pila();
        saldo = 0;
        cajaDeSobrantes = 0;
    }

    public void montarCanal(Canal canal) {
        canales.insertarAlFinal(canal);
    }

    public void rellenarTubo(int moneda, int cantidad) {
        Tubo tubo = tuboDe(moneda);
        for (int i = 0; i < cantidad; i++) {
            tubo.guardarMoneda();
        }
    }

    public void meterMoneda(int moneda) {
        if (tuboDe(moneda) == null) {
            System.out.println("Mete " + moneda + " -> moneda no aceptada");
            return;
        }
        monedasDelCliente.apilar(moneda);
        saldo = saldo + moneda;
        System.out.println("Mete " + moneda + ". Saldo: " + saldo);
    }

    public void pulsarCodigo(int codigo) {
        System.out.println("Pulsa " + codigo);
        Canal canal = canalConCodigo(codigo);

        if (canal == null) {
            System.out.println("  Ese codigo no existe. Saldo: " + saldo);
        } else if (!canal.quedanUnidades()) {
            System.out.println("  No quedan unidades. Saldo: " + saldo);
        } else if (saldo < canal.getPrecio()) {
            System.out.println("  Faltan " + (canal.getPrecio() - saldo) + ". Saldo: " + saldo);
        } else if (!hayCambioPara(saldo - canal.getPrecio())) {
            System.out.println("  No hay cambio, no se vende");
            pulsarCancelar();
        } else {
            entregarProducto(canal);
        }
    }

    public void pulsarCancelar() {
        System.out.print("  Devuelve:");
        while (!monedasDelCliente.estaVacia()) {
            System.out.print(" " + monedasDelCliente.desapilar());
        }
        System.out.println();
        saldo = 0;
    }

    private void entregarProducto(Canal canal) {
        System.out.println("  Sale " + canal.getProducto() + " del dia " + canal.sacarUnidad());
        int cambio = saldo - canal.getPrecio();
        if (cambio > 0) {
            soltarCambio(cambio);
        }
        pasarMonedasATubos();
        saldo = 0;
    }

    private boolean hayCambioPara(int cambio) {
        int falta = cambio;
        for (int i = 0; i < tubosDeCambio.tamanio(); i++) {
            Tubo tubo = tubosDeCambio.obtener(i);
            int monedasQueQuedan = tubo.getCantidad();
            while (falta >= tubo.getMoneda() && monedasQueQuedan > 0) {
                falta = falta - tubo.getMoneda();
                monedasQueQuedan--;
            }
        }
        return falta == 0;
    }

    private void soltarCambio(int cambio) {
        System.out.print("  Cambio:");
        int falta = cambio;
        for (int i = 0; i < tubosDeCambio.tamanio(); i++) {
            Tubo tubo = tubosDeCambio.obtener(i);
            while (falta >= tubo.getMoneda() && !tubo.estaVacio()) {
                falta = falta - tubo.sacarMoneda();
                System.out.print(" " + tubo.getMoneda());
            }
        }
        System.out.println();
    }

    private void pasarMonedasATubos() {
        while (!monedasDelCliente.estaVacia()) {
            int moneda = monedasDelCliente.desapilar();
            Tubo tubo = tuboDe(moneda);
            if (tubo.estaLleno()) {
                cajaDeSobrantes = cajaDeSobrantes + moneda;
                System.out.println("  Tubo de " + moneda + " lleno: va a la caja de sobrantes");
            } else {
                tubo.guardarMoneda();
            }
        }
    }

    private Canal canalConCodigo(int codigo) {
        for (int i = 0; i < canales.tamanio(); i++) {
            Canal canal = canales.obtener(i);
            if (canal.getCodigo() == codigo) {
                return canal;
            }
        }
        return null;
    }

    private Tubo tuboDe(int moneda) {
        for (int i = 0; i < tubosDeCambio.tamanio(); i++) {
            Tubo tubo = tubosDeCambio.obtener(i);
            if (tubo.getMoneda() == moneda) {
                return tubo;
            }
        }
        return null;
    }
}

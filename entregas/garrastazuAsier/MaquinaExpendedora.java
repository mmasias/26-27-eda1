package entregas.garrastazuAsier;

public class MaquinaExpendedora {

    private Lista canales;
    private Saldo saldo;

    private TuboMonedas tubo10;
    private TuboMonedas tubo20;
    private TuboMonedas tubo50;
    private TuboMonedas tubo100;
    private TuboMonedas tubo200;

    public MaquinaExpendedora() {

        canales = new Lista();
        saldo = new Saldo();

        tubo10 = new TuboMonedas(0.10, 10);
        tubo20 = new TuboMonedas(0.20, 10);
        tubo50 = new TuboMonedas(0.50, 10);
        tubo100 = new TuboMonedas(1.00, 10);
        tubo200 = new TuboMonedas(2.00, 10);

        for (int i = 0; i < 5; i++) {
            tubo10.guardarMoneda(new Moneda(0.10));
            tubo20.guardarMoneda(new Moneda(0.20));
            tubo50.guardarMoneda(new Moneda(0.50));
            tubo100.guardarMoneda(new Moneda(1.00));
            tubo200.guardarMoneda(new Moneda(2.00));
        }
    }

    public void agregarCanal(Canal canal) {
        canales.insertar(canal);
    }

    public Canal buscarCanal(String codigo) {

        for (int i = 0; i < canales.getCantidad(); i++) {
            Canal canal = (Canal) canales.obtener(i);

            if (canal.getCodigo().equals(codigo)) {
                return canal;
            }
        }

        return null;
    }

    public void mostrarCanales() {

        System.out.println("----- CANALES -----");

        for (int i = 0; i < canales.getCantidad(); i++) {
            Canal canal = (Canal) canales.obtener(i);
            System.out.println(canal);
        }
    }

    public void reponerProducto(String codigo, int cantidad) {

        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println("El canal no existe.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            canal.reponer(canal.getProducto());
        }

        System.out.println("Reposicion realizada en el canal " + codigo);
    }

    private boolean monedaValida(Moneda moneda) {

        int valor = (int) Math.round(moneda.getValor() * 100);

        return valor == 10 || valor == 20 || valor == 50
                || valor == 100 || valor == 200;
    }

    public void insertarMoneda(Moneda moneda) {

        if (!monedaValida(moneda)) {
            System.out.println("Moneda no valida.");
            return;
        }

        if (saldo.insertarMoneda(moneda)) {
            System.out.println("Moneda introducida: " + moneda);
        } else {
            System.out.println("No se puede introducir mas saldo.");
        }
    }

    private TuboMonedas buscarTubo(int valor) {

        if (valor == 10) return tubo10;
        if (valor == 20) return tubo20;
        if (valor == 50) return tubo50;
        if (valor == 100) return tubo100;
        if (valor == 200) return tubo200;

        return null;
    }

    private boolean guardarEnTubo(Moneda moneda) {

        int valor = (int) Math.round(moneda.getValor() * 100);
        TuboMonedas tubo = buscarTubo(valor);

        if (tubo == null) {
            return false;
        }

        return tubo.guardarMoneda(moneda);
    }

    private boolean calcularCambio(int cambio) {

        int[] valores = {200, 100, 50, 20, 10};

        int[] cantidades = {
            tubo200.getCantidad(),
            tubo100.getCantidad(),
            tubo50.getCantidad(),
            tubo20.getCantidad(),
            tubo10.getCantidad()
        };

        int totalMonedas = 0;

        for (int i = 0; i < cantidades.length; i++) {
            totalMonedas += cantidades[i];
        }

        int[] monedasDisponibles = new int[totalMonedas];
        int posicion = 0;

        for (int i = 0; i < valores.length; i++) {
            for (int j = 0; j < cantidades[i]; j++) {
                monedasDisponibles[posicion] = valores[i];
                posicion++;
            }
        }

        boolean[][] posible = new boolean[totalMonedas + 1][cambio + 1];
        posible[0][0] = true;

        for (int i = 1; i <= totalMonedas; i++) {

            int valorMoneda = monedasDisponibles[i - 1];

            for (int j = 0; j <= cambio; j++) {

                posible[i][j] = posible[i - 1][j];

                if (j >= valorMoneda && posible[i - 1][j - valorMoneda]) {
                    posible[i][j] = true;
                }
            }
        }

        if (!posible[totalMonedas][cambio]) {
            return false;
        }

        int[] usadas = new int[5];
        int restante = cambio;

        for (int i = totalMonedas; i > 0 && restante > 0; i--) {

            if (!posible[i - 1][restante]) {

                int valor = monedasDisponibles[i - 1];

                for (int j = 0; j < valores.length; j++) {
                    if (valores[j] == valor) {
                        usadas[j]++;
                        break;
                    }
                }

                restante -= valor;
            }
        }

        for (int i = 0; i < usadas[0]; i++) tubo200.sacarMoneda();
        for (int i = 0; i < usadas[1]; i++) tubo100.sacarMoneda();
        for (int i = 0; i < usadas[2]; i++) tubo50.sacarMoneda();
        for (int i = 0; i < usadas[3]; i++) tubo20.sacarMoneda();
        for (int i = 0; i < usadas[4]; i++) tubo10.sacarMoneda();

        System.out.println("Cambio devuelto: " + cambio / 100.0 + " euros");

        return true;
    }

    private void guardarSaldoEnTubos() {

        while (!saldo.estaVacio()) {

            Moneda moneda = saldo.sacarMoneda();

            if (!guardarEnTubo(moneda)) {
                System.out.println("Moneda devuelta al usuario: " + moneda);
            }
        }
    }

    public void comprar(String codigo) {

        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println("El codigo de canal no existe.");
            return;
        }

        if (canal.estaVacio()) {
            System.out.println("El canal esta vacio.");
            return;
        }

        Producto producto = canal.getProducto();

        int precio = (int) Math.round(producto.getPrecio() * 100);
        int dineroIntroducido =
                (int) Math.round(saldo.calcularTotal() * 100);

        if (dineroIntroducido < precio) {
            System.out.println("Saldo insuficiente.");
            System.out.println("Precio: " + producto.getPrecio());
            System.out.println("Saldo: " + dineroIntroducido / 100.0);
            return;
        }

        int cambio = dineroIntroducido - precio;

        if (cambio > 0 && !calcularCambio(cambio)) {
            System.out.println("No hay cambio disponible.");
            System.out.println("Puedes cancelar y recuperar tu saldo.");
            return;
        }

        canal.vender();

        System.out.println("Compra realizada correctamente.");
        System.out.println("Producto: " + producto.getNombre());

        guardarSaldoEnTubos();
    }

    public void cancelar() {
        System.out.println("Compra cancelada.");
        saldo.devolverSaldo();
    }

    public void mostrarEstadoTubos() {

        System.out.println("----- ESTADO DE LOS TUBOS -----");

        System.out.println("Monedas de 0.10 euros: " + tubo10.getCantidad());
        System.out.println("Monedas de 0.20 euros: " + tubo20.getCantidad());
        System.out.println("Monedas de 0.50 euros: " + tubo50.getCantidad());
        System.out.println("Monedas de 1.00 euro: " + tubo100.getCantidad());
        System.out.println("Monedas de 2.00 euros: " + tubo200.getCantidad());
    }

}
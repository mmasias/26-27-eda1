package entregas;

public class Maquina {
    private Expositor expositor;
    private Monedero monedero;
    private Historial historial;

    public Maquina() {
        expositor = new Expositor();
        monedero = new Monedero();
        historial = new Historial();
    }

    public void instalarCanal(int codigo, String producto, int precio, int capacidad) {
        expositor.instalarCanal(new Canal(codigo, producto, precio, capacidad));
    }

    public void instalarTubo(int valor, int capacidad) {
        monedero.instalarTubo(valor, capacidad);
    }

    public void cargarTubo(int valor, int cantidad) {
        monedero.cargarTubo(valor, cantidad);
    }

    public void reponer(int codigo, int cantidad, int dia) {
        Canal canal = expositor.buscar(codigo);
        assert canal != null;
        int repuestas = canal.reponer(cantidad, dia);
        Pantalla.interno("reponedor", "canal " + codigo + ": +" + repuestas + " unidades del día " + dia);
    }

    public void insertarMoneda(int valor) {
        if (!monedero.acepta(valor)) {
            Pantalla.mensaje("Moneda de " + valor + "c no aceptada: cae a la cazoleta");
            return;
        }
        monedero.insertar(new Moneda(valor));
        Pantalla.mensaje("Saldo: " + Euros.formatear(monedero.getSaldo()));
    }

    public void seleccionar(int codigo) {
        Canal canal = canalVendible(codigo);
        if (canal == null) {
            return;
        }
        int saldo = monedero.getSaldo();
        if (saldo < canal.getPrecio()) {
            Pantalla.mensaje("Saldo insuficiente para [" + codigo + "]: faltan " + Euros.formatear(canal.getPrecio() - saldo) + ". Saldo conservado");
            return;
        }
        int[] plan = monedero.planificarCambio(saldo - canal.getPrecio());
        if (plan == null) {
            Pantalla.mensaje("No hay cambio para " + Euros.formatear(saldo - canal.getPrecio()) + ". Venta rechazada; saldo conservado (importe exacto o cancelar)");
            return;
        }
        String cambio = monedero.cobrar(plan);
        if (!cambio.isEmpty()) {
            Pantalla.mensaje("Recoja su cambio: " + cambio);
        }
        dispensar(canal, "efectivo");
    }

    public void cancelar() {
        if (!monedero.hayMonedasInsertadas()) {
            Pantalla.mensaje("Nada que devolver");
            return;
        }
        Pantalla.mensaje("Cancelado. Devueltas las mismas monedas insertadas: " + monedero.devolverDeposito());
    }

    public void pagarConTarjeta(int codigo, Datafono datafono) {
        if (monedero.hayMonedasInsertadas()) {
            Pantalla.mensaje("Hay " + Euros.formatear(monedero.getSaldo()) + " en monedas: termine en efectivo o cancele antes de usar tarjeta");
            return;
        }
        Canal canal = canalVendible(codigo);
        if (canal == null) {
            return;
        }
        EstadoPago estado = datafono.cobrar(canal.getPrecio());
        if (estado == EstadoPago.APROBADO) {
            dispensar(canal, "tarjeta");
        } else if (estado == EstadoPago.RECHAZADO) {
            Pantalla.mensaje("Tarjeta rechazada. No se dispensa nada");
        } else {
            Pantalla.mensaje("Tiempo agotado en el datáfono. Operación anulada, no se cobra ni se dispensa");
        }
    }

    private Canal canalVendible(int codigo) {
        Canal canal = expositor.buscar(codigo);
        if (canal == null) {
            Pantalla.mensaje("Código " + codigo + " no existe. Saldo conservado: " + Euros.formatear(monedero.getSaldo()));
            return null;
        }
        if (canal.estaAgotado()) {
            Pantalla.mensaje("[" + codigo + "] " + canal.getProducto() + " AGOTADO. Saldo conservado: " + Euros.formatear(monedero.getSaldo()));
            return null;
        }
        return canal;
    }

    private void dispensar(Canal canal, String medioDePago) {
        Unidad unidad = canal.dispensar();
        historial.registrar(canal, unidad, medioDePago);
        Pantalla.mensaje("Dispensado: " + unidad);
    }

    public void imprimirTubos() {
        monedero.imprimir();
    }

    public void imprimirCanales() {
        expositor.imprimir();
    }

    public void imprimirHistorial() {
        historial.imprimir();
    }
}
package expendedora;

import expendedora.estructuras.Lista;
import expendedora.estructuras.Pila;

public class MaquinaExpendedora {
    private final Lista<Canal> canales;
    private final Monedero monedero;

    public MaquinaExpendedora(int capacidadPorTubo) {
        canales = new Lista<>();
        monedero = new Monedero(capacidadPorTubo);
    }

    public void agregarCanal(Canal canal) {
        if (buscarCanal(canal.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe el canal " + canal.getCodigo());
        }
        canales.agregar(canal);
    }

    public boolean insertarMoneda(int valorCentimos) {
        return monedero.insertarMoneda(new Moneda(valorCentimos));
    }

    public String comprar(int codigo) {
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            return "Código inexistente. El saldo se mantiene: " + dinero(monedero.getSaldoInsertado());
        }
        if (!canal.tieneProductos()) {
            return "Canal agotado. El saldo se mantiene: " + dinero(monedero.getSaldoInsertado());
        }

        int saldo = monedero.getSaldoInsertado();
        if (saldo < canal.getPrecioCentimos()) {
            return "Saldo insuficiente. Faltan "
                    + dinero(canal.getPrecioCentimos() - saldo)
                    + ". Introduce más dinero o cancela.";
        }

        int cambioNecesario = saldo - canal.getPrecioCentimos();
        Pila<Moneda> cambio = monedero.retirarCambio(cambioNecesario);
        if (cambio == null) {
            Pila<Moneda> devueltas = monedero.cancelarPago();
            return "No hay cambio exacto. Venta rechazada. Se devuelven "
                    + describirMonedas(devueltas) + ".";
        }

        Producto producto = canal.dispensar();
        monedero.confirmarPago();

        return "Compra realizada: " + producto.getNombre()
                + ". Cambio: " + dinero(cambioNecesario)
                + (cambioNecesario == 0 ? "." : " (" + describirMonedas(cambio) + ").");
    }

    public String cancelar() {
        int saldo = monedero.getSaldoInsertado();
        Pila<Moneda> devueltas = monedero.cancelarPago();
        if (saldo == 0) {
            return "No había dinero que devolver.";
        }
        return "Operación cancelada. Se devuelven " + dinero(saldo)
                + ": " + describirMonedas(devueltas) + ".";
    }

    public int getSaldoInsertado() {
        return monedero.getSaldoInsertado();
    }

    public int getCantidadEnTubo(int valorCentimos) {
        return monedero.getCantidadEnTubo(valorCentimos);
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

    private String describirMonedas(Pila<Moneda> monedas) {
        if (monedas.estaVacia()) {
            return "ninguna moneda";
        }
        StringBuilder texto = new StringBuilder();
        while (!monedas.estaVacia()) {
            if (texto.length() > 0) {
                texto.append(", ");
            }
            texto.append(monedas.desapilar());
        }
        return texto.toString();
    }

    private String dinero(int centimos) {
        return String.format("%.2f €", centimos / 100.0);
    }
}

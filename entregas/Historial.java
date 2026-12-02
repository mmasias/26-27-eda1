package entregas;

public class Historial {
    private Lista<Venta> historial;

    public Historial() {
        historial = new Lista<>();
    }

    public void registrar(Canal canal, Unidad unidad, String medioDePago) {
        historial.insertarAlFinal(new Venta(historial.tamano() + 1, canal.getCodigo(), unidad, canal.getPrecio(), medioDePago));
    }

    public void imprimir() {
        int efectivo = 0;
        int tarjeta = 0;
        for (int i = 0; i < historial.tamano(); i++) {
            Venta venta = historial.obtener(i);
            System.out.println("   " + venta);
            if (venta.getMedioDePago().equals("efectivo")) {
                efectivo += venta.getPrecio();
            } else {
                tarjeta += venta.getPrecio();
            }
        }
        System.out.println("   Total efectivo: " + Euros.formatear(efectivo) + " | Total tarjeta: " + Euros.formatear(tarjeta));
    }
}
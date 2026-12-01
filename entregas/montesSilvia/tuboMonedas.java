public class TuboMonedas {
    private final int valor, capacidad;
    private final Pila<Integer> monedas = new Pila<>();
    public TuboMonedas(int valor, int capacidad) {
        if (capacidad < 0) throw new IllegalArgumentException("Capacidad negativa");
        this.valor=valor; this.capacidad=capacidad;
    }
    public boolean guardar() { if (cantidad() == capacidad) return false; monedas.apilar(valor); return true; }
    public int extraer() { return monedas.desapilar(); }
    public int valor() { return valor; }
    public int cantidad() { return monedas.tamano(); }
    public int capacidad() { return capacidad; }
}

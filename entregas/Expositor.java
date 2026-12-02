package entregas;

public class Expositor {
    private Lista<Canal> canales;

    public Expositor() {
        canales = new Lista<>();
    }

    public void instalarCanal(Canal canal) {
        assert buscar(canal.getCodigo()) == null;
        canales.insertarAlFinal(canal);
    }

    public Canal buscar(int codigo) {
        for (int i = 0; i < canales.tamano(); i++) {
            if (canales.obtener(i).getCodigo() == codigo) {
                return canales.obtener(i);
            }
        }
        return null;
    }

    public void imprimir() {
        for (int i = 0; i < canales.tamano(); i++) {
            System.out.println("   " + canales.obtener(i));
        }
    }
}
class Maquina {
    private static final int[] VALIDAS = {5, 10, 20, 50, 100, 200};

    private final Lista canales = new Lista();
    private final Lista tubos = new Lista();
    private final Lista bandeja = new Lista();
    private final Lista recaudacion = new Lista();
    private int saldo;


      void anadirCanal(Canal c) {
        canales.anadir(c);
    }

 
    void anadirTubo(TuboMonedas t) {
        tubos.anadir(t);
    }

    void insertarMoneda(int valor) {
        if (!esValida(valor)) {
            System.out.println("  Moneda no válida (" + euros(valor) + "), devuelta.");
            return;
        

    }
    bandeja.anadir(new Moneda(valor));
        saldo += valor;
        System.out.println("  Insertada " + euros(valor) + " | saldo: " + euros(saldo));
    }

}
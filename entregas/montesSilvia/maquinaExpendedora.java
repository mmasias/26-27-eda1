public class MaquinaExpendedora {
    private final Lista<Canal> canales = new Lista<>();
    private final Lista<TuboMonedas> tubos = new Lista<>();
    private final Pila<Integer> pendientes = new Pila<>(), recaudacion = new Pila<>();
    private final Lista<Venta> historial = new Lista<>();
    private final Arbol menu = new Arbol();
    private int saldo;
    public MaquinaExpendedora(int capacidad) {
        for(int valor : new int[]{200,100,50,20,10,5}) tubos.agregar(new TuboMonedas(valor,capacidad));
    }
    private int indice(int valor) {
        for(int i=0;i<tubos.tamano();i++) if(tubos.obtener(i).valor()==valor) return i;
        return -1;
    }
    public Canal buscar(int codigo) {
        for(int i=0;i<canales.tamano();i++) if(canales.obtener(i).getCodigo()==codigo) return canales.obtener(i);
        return null;
    }
    public void agregarCanal(Canal c,String categoria) {
        if(buscar(c.getCodigo())!=null) throw new IllegalArgumentException("Código duplicado");
        canales.agregar(c); menu.agregar(categoria,c);
    }
    public boolean cargarMoneda(int valor) { int i=indice(valor); return i>=0 && tubos.obtener(i).guardar(); }
    public int saldo() { return saldo; }
    public int monedasEnTubo(int valor) { return tubos.obtener(indice(valor)).cantidad(); }
    public int monedasRecaudadas() { return recaudacion.tamano(); }
    public int ventas() { return historial.tamano(); }
    public boolean insertarMoneda(int valor) {
        if(indice(valor)<0) { System.out.println("Moneda no aceptada: "+valor+" c"); return false; }
        pendientes.apilar(valor); saldo+=valor;
        System.out.println("Insertada: "+valor+" c. Saldo: "+saldo+" c"); return true;
    }
    public void cancelar() {
        System.out.print("Devolución de "+saldo+" c:");
        while(!pendientes.estaVacia()) System.out.print(" "+pendientes.desapilar()+" c");
        saldo=0; System.out.println();
    }
     
    private int[] disponibilidad() {
        int[] disponibles=new int[tubos.tamano()];
        for(int i=0;i<disponibles.length;i++) disponibles[i]=tubos.obtener(i).cantidad();
        Pila<Integer> copia=pendientes.copia();
        while(!copia.estaVacia()) {
            int i=indice(copia.desapilar());
            if(disponibles[i]<tubos.obtener(i).capacidad()) disponibles[i]++;
        }
        return disponibles;
    }
    
    private int[] calcularCambio(int importe, int[] disponibles) {
        int objetivo=importe/5, n=disponibles.length;
        int[][] eleccion=new int[n+1][objetivo+1];
        int[][] coste=new int[n+1][objetivo+1];
        for(int i=0;i<=n;i++) for(int s=0;s<=objetivo;s++) coste[i][s]=-1;
        coste[0][0]=0;
        for(int i=1;i<=n;i++) {
            int valor=tubos.obtener(i-1).valor()/5;
            for(int s=0;s<=objetivo;s++) {
                for(int k=0;k<=disponibles[i-1] && k<=s/valor;k++) {
                    int anterior=coste[i-1][s-k*valor];
                    if(anterior>=0 && (coste[i][s]<0 || anterior+k<coste[i][s])) {
                        coste[i][s]=anterior+k; eleccion[i][s]=k;
                        }
                }
            }
        }
        if(coste[n][objetivo]<0) return null;
        int[] cambio=new int[n];
        for(int i=n;i>0;i--) { cambio[i-1]=eleccion[i][objetivo]; objetivo-=cambio[i-1]*(tubos.obtener(i-1).valor()/5); }
        return cambio;
    }
    private void confirmarMonedas() {
        while(!pendientes.estaVacia()) {
            int valor=pendientes.desapilar();
            if(!tubos.obtener(indice(valor)).guardar()) {
                recaudacion.apilar(valor); System.out.println("Tubo lleno: "+valor+" c a recaudación");
            }
        }
    }
    public boolean comprar(int codigo) {
        Canal c=buscar(codigo);
        if(c==null) { System.out.println("Código inexistente. Saldo conservado."); return false; }
        if(c.stock()==0) { System.out.println("Canal agotado. Se devuelve el saldo."); cancelar(); return false; }
        if(saldo<c.getPrecio()) { System.out.println("Saldo insuficiente. Faltan "+(c.getPrecio()-saldo)+" c"); return false; }
        int importe=saldo-c.getPrecio();
        int[] cambio=calcularCambio(importe,disponibilidad());
        if(cambio==null) { System.out.println("Sin cambio exacto. Compra rechazada."); cancelar(); return false; }
        confirmarMonedas();
        Producto p=c.dispensar();
        System.out.println("Dispensado: "+p);
        System.out.print("Cambio: "+importe+" c:");
        for(int i=0;i<cambio.length;i++) for(int j=0;j<cambio[i];j++) System.out.print(" "+tubos.obtener(i).extraer()+" c");
        System.out.println(); saldo=0; historial.agregar(new Venta(c,"Efectivo")); return true;
    }
    public boolean comprarConTarjeta(int codigo, EstadoTarjeta estado) {
        if(saldo!=0) { System.out.println("Cancela primero el pago en efectivo."); return false; }
        Canal c=buscar(codigo);
        if(c==null || c.stock()==0) { System.out.println("Producto no disponible."); return false; }
        System.out.println("Tarjeta: "+estado);
        if(estado!=EstadoTarjeta.APROBADO) return false;
        System.out.println("Dispensado: "+c.dispensar()); historial.agregar(new Venta(c,"Tarjeta")); return true;
    }
    public void mostrarCanales() {
        for(int i=0;i<canales.tamano();i++) { Canal c=canales.obtener(i); System.out.println(c.getCodigo()+" - "+c.getNombre()+" - "+c.getPrecio()+" c - stock: "+c.stock()); }
    }
    public void mostrarHistorial() { for(int i=0;i<historial.tamano();i++) System.out.println(historial.obtener(i)); }
    public void mostrarMenu() { menu.mostrar(); }
}

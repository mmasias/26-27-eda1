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
            System.out.println("  Moneda no valida (" + euros(valor) + "), devuelta.");
            return;
        

    }
    bandeja.anadir(new Moneda(valor));
        saldo += valor;
        System.out.println("  Insertada " + euros(valor) + " | saldo: " + euros(saldo));
    }

      
boolean seleccionar(int codigo) {
        System.out.println("  Selecciona " + codigo + " con saldo " + euros(saldo));

        
        Canal canal = buscarCanal(codigo);
        if (canal == null) {
            System.out.println("  RECHAZADO: el codigo no existe. se mantiene el saldo");
            return false;
        

    }
    
      
if (canal.cantidad() == 0) {
            System.out.println("  RECHAZADO: " + canal.producto() + " agotado. Saldo conservado.");
            return false;
        }
        if (saldo < canal.precio()) {
            System.out.println("  RECHAZADO: faltan " + euros(canal.precio() - saldo) + ". Saldo se mantiene");
            return false;
        }
        int[] plan = planificarCambio(saldo - canal.precio());

if (plan == null) {
            System.out.println("  RECHAZADO: no hay monedas para dar " + euros(saldo - canal.precio())
                    + " de cambio. Saldo mantenido.");
            return false;
        }
        


    String unidad = canal.dispensar();
    Lista cambio = sacarCambio(plan);

    guardarBandeja();

System.out.println("  VENDIDO: " + canal.producto() + " (" + unidad + ")");
        System.out.println("  Cambio: " + texto(cambio));
        saldo = 0;
        return true;
    }

    Lista cancelar() {
        Lista devueltas = new Lista();
        for (int i = 0; i < bandeja.tamano(); i++) devueltas.anadir(bandeja.obtener(i));
        bandeja.vaciar();
        saldo = 0;
        System.out.println("  CANCELADO: devuelve " + texto(devueltas));
        return devueltas;
    }
    

      private int[] planificarCambio(int importe) {
        int[] plan = new int[tubos.tamano()];
        for (int i = 0; i < tubos.tamano(); i++) {
            TuboMonedas t = (TuboMonedas) tubos.obtener(i);
            int n = importe / t.valor();
            if (n > t.cantidad()) {
                n = t.cantidad();
            }
            plan[i] = n;
            importe -= n * t.valor();
        }
        return importe == 0 ? plan : null;
    
}


      private Lista sacarCambio(int[] plan) {
        Lista cambio = new Lista();
        for (int i = 0; i < plan.length; i++) {
            TuboMonedas t = (TuboMonedas) tubos.obtener(i);
            for (int k = 0; k < plan[i]; k++) {
                cambio.anadir(t.desapilar());
            }
        }
        return cambio;
    
}

      
private void guardarBandeja() {
        for (int i = 0; i < bandeja.tamano(); i++) {
            Moneda moneda = (Moneda) bandeja.obtener(i);
            TuboMonedas t = buscarTubo(moneda.valor());
            if (t != null && t.apilar(moneda)) {
                continue;
            }
            recaudacion.anadir(moneda);
            System.out.println("  (tubo de " + euros(moneda.valor()) + " lleno: la moneda va a recaudacion)");
        }
        bandeja.vaciar();
    
}

      
private Canal buscarCanal(int codigo) {
        for (int i = 0; i < canales.tamano(); i++) {
            Canal c = (Canal) canales.obtener(i);
            if (c.codigo() == codigo) {
                return c;
            }
        }
        return null;
    }

    private TuboMonedas buscarTubo(int valor) {
        for (int i = 0; i < tubos.tamano(); i++) {
            TuboMonedas t = (TuboMonedas) tubos.obtener(i);
            if (t.valor() == valor) {
                return t;
            }
        }
        return null;
    
}


      private boolean esValida(int valor) {
        for (int v : VALIDAS) {
            if (v == valor) {
                return true;
            }
        }
        return false;
    }

    static String euros(int centimos) {
        return (centimos / 100) + "," + (centimos % 100 < 10 ? "0" : "") + (centimos % 100) + "€";
    }

    private static String texto(Lista monedas) {
        if (monedas.estaVacia()) {
            return "(nada)";
        }
        String resultado = "";
        for (int i = 0; i < monedas.tamano(); i++) {
            if (i > 0) {
                resultado += " + ";
            }
            resultado += euros(((Moneda) monedas.obtener(i)).valor());
        }
        return resultado;
    }
}






}
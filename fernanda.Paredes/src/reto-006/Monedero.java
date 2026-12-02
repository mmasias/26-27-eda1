public final class Monedero {
    private final Lista<TuboMonedas> tubos = new Lista<>();

    public Monedero(int capacidadPorTipo) {
        if (capacidadPorTipo < 0) {
            throw new IllegalArgumentException("La capacidad no puede ser negativa.");
        }
        for (Moneda moneda : Moneda.values()) {
            tubos.agregar(new TuboMonedas(moneda, capacidadPorTipo));
        }
    }

    public int cantidad(Moneda moneda) {
        return tubo(moneda).cantidad();
    }

    public boolean puedeAceptar(Moneda moneda, int pendientesDelMismoTipo) {
        TuboMonedas tubo = tubo(moneda);
        return tubo.cantidad() + pendientesDelMismoTipo < capacidad(moneda);
    }

    public boolean ingresar(Moneda moneda) {
        return tubo(moneda).ingresar(moneda);
    }

    public Moneda sacar(Moneda moneda) {
        return tubo(moneda).sacar();
    }

    public void cargar(Moneda moneda, int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La carga no puede ser negativa.");
        }
        if (cantidad > capacidad(moneda) - cantidad(moneda)) {
            throw new IllegalArgumentException("La carga supera la capacidad del tubo de " + moneda + ".");
        }
        for (int i = 0; i < cantidad; i++) {
            ingresar(moneda);
        }
    }

    public int[] buscarCambio(int objetivoCentimos) {
        if (objetivoCentimos < 0 || objetivoCentimos % 5 != 0) {
            return null;
        }

        Moneda[] valores = Moneda.values();
        int[] elegidas = new int[valores.length];
        int[] siguienteCantidad = new int[valores.length];
        int[] disponibles = new int[valores.length];
        for (int i = 0; i < valores.length; i++) {
            disponibles[i] = cantidad(valores[i]);
        }
        if (objetivoCentimos == 0) {
            return elegidas;
        }

        int nivel = 0;
        int restante = objetivoCentimos;
        siguienteCantidad[0] = Math.min(disponibles[0],
                restante / valores[0].valorCentimos());

        while (nivel >= 0) {
            if (restante == 0) {
                return elegidas;
            }
            if (nivel == valores.length) {
                nivel--;
                restante += elegidas[nivel] * valores[nivel].valorCentimos();
                elegidas[nivel] = 0;
                continue;
            }
            if (siguienteCantidad[nivel] >= 0) {
                elegidas[nivel] = siguienteCantidad[nivel]--;
                restante -= elegidas[nivel] * valores[nivel].valorCentimos();
                if (restante > 0) {
                    nivel++;
                    if (nivel < valores.length) {
                        siguienteCantidad[nivel] = Math.min(disponibles[nivel],
                                restante / valores[nivel].valorCentimos());
                    }
                }
            } else {
                siguienteCantidad[nivel] = 0;
                if (nivel == 0) {
                    return null;
                }
                nivel--;
                restante += elegidas[nivel] * valores[nivel].valorCentimos();
                elegidas[nivel] = 0;
            }
        }
        return null;
    }

    private int capacidad(Moneda moneda) {
        return tubo(moneda).capacidad();
    }

    private TuboMonedas tubo(Moneda moneda) {
        for (int i = 0; i < tubos.cantidad(); i++) {
            TuboMonedas actual = tubos.obtener(i);
            if (actual.moneda() == moneda) {
                return actual;
            }
        }
        throw new IllegalArgumentException("Tipo de moneda no configurado: " + moneda);
    }
}

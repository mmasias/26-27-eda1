public class TecladoCodigo {
    private Pila digitos;

    public TecladoCodigo() {
        this.digitos = new Pila();
    }

    public boolean pulsarDigito(int digito) {
        if (digito < 0 || digito > 9 || digitos.obtenerCantidad() >= 2) {
            return false;
        }
        digitos.apilar(Integer.valueOf(digito));
        return true;
    }

    public boolean borrarUltimoDigito() {
        if (digitos.estaVacia()) {
            return false;
        }
        digitos.desapilar();
        return true;
    }

    public void limpiar() {
        while (!digitos.estaVacia()) {
            digitos.desapilar();
        }
    }

    public boolean estaCompleto() {
        return digitos.obtenerCantidad() == 2;
    }

    public int obtenerCodigoCompleto() {
        if (!estaCompleto()) {
            return -1;
        }
        int segundoDigito = ((Integer) digitos.desapilar()).intValue();
        int primerDigito = ((Integer) digitos.desapilar()).intValue();
        digitos.apilar(Integer.valueOf(primerDigito));
        digitos.apilar(Integer.valueOf(segundoDigito));
        return (primerDigito * 10) + segundoDigito;
    }
}
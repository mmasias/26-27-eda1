public class Semestre {

    private final int numero;
    private final Lista<Asignatura> asignaturas = new Lista<>();

    public Semestre(int numero) {
        this.numero = numero;
    }

    public void agregarAsignatura(Asignatura asignatura) {
        asignaturas.insertar(asignatura);
    }

    public int calcularCreditos() {
        int creditos = 0;
        for (int posicion = 0; posicion < asignaturas.contarElementos(); posicion++) {
            creditos = creditos + asignaturas.getElemento(posicion).getCreditos();
        }
        return creditos;
    }

    public int getNumero() {
        return numero;
    }

    public Lista<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String toString() {
        return "Semestre " + numero;
    }
}

public class Matricula {

    private final String cursoAcademico;
    private final Lista<Asignatura> asignaturas = new Lista<>();

    public Matricula(String cursoAcademico) {
        this.cursoAcademico = cursoAcademico;
    }

    public void agregar(Asignatura asignatura) {
        asignaturas.insertar(asignatura);
    }

    public boolean quitar(Asignatura asignatura) {
        return asignaturas.eliminar(asignatura);
    }

    public boolean contiene(Asignatura asignatura) {
        return asignaturas.contiene(asignatura);
    }

    public int contarCreditos() {
        int creditos = 0;
        for (int posicion = 0; posicion < asignaturas.contarElementos(); posicion++) {
            creditos = creditos + asignaturas.getElemento(posicion).getCreditos();
        }
        return creditos;
    }

    public String getCursoAcademico() {
        return cursoAcademico;
    }

    public Lista<Asignatura> getAsignaturas() {
        return asignaturas;
    }
}

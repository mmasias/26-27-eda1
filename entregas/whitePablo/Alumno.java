public class Alumno {
    private String nombre;
    private Lista<Calificacion> expediente;
    private Lista<Asignatura> matricula;
    private Lista<Asignatura> esperas;

    public Alumno(String nombre) {
        this.nombre = nombre;
        this.expediente = new Lista<>();
        this.matricula = new Lista<>();
        this.esperas = new Lista<>();
    }

    // El expediente solo crece, por el final y en orden cronológico.
    public void registrarSuperada(Asignatura asignatura, double nota) {
        assert !haSuperado(asignatura) : nombre + " ya había superado " + asignatura;
        expediente.insertarAlFinal(new Calificacion(asignatura, nota));
    }

    public boolean haSuperado(Asignatura asignatura) {
        Recorrido<Calificacion> recorrido = expediente.recorrido();
        while (recorrido.haySiguiente()) {
            if (recorrido.siguiente().getAsignatura() == asignatura) {
                return true;
            }
        }
        return false;
    }

    public int creditosSuperados() {
        int total = 0;
        Recorrido<Calificacion> recorrido = expediente.recorrido();
        while (recorrido.haySiguiente()) {
            total = total + recorrido.siguiente().getAsignatura().getCreditos();
        }
        return total;
    }

    // Media ponderada por créditos.
    public double notaMedia() {
        double suma = 0;
        int creditos = 0;
        Recorrido<Calificacion> recorrido = expediente.recorrido();
        while (recorrido.haySiguiente()) {
            Calificacion calificacion = recorrido.siguiente();
            suma = suma + calificacion.getNota() * calificacion.getAsignatura().getCreditos();
            creditos = creditos + calificacion.getAsignatura().getCreditos();
        }
        return creditos == 0 ? 0 : suma / creditos;
    }

    public boolean estaMatriculado(Asignatura asignatura) {
        return matricula.contiene(asignatura);
    }

    public int creditosMatriculados() {
        int total = 0;
        Recorrido<Asignatura> recorrido = matricula.recorrido();
        while (recorrido.haySiguiente()) {
            total = total + recorrido.siguiente().getCreditos();
        }
        return total;
    }

    public boolean tieneOptativaDelBloque(int bloque) {
        Recorrido<Asignatura> enMatricula = matricula.recorrido();
        while (enMatricula.haySiguiente()) {
            if (enMatricula.siguiente().getBloqueOptativo() == bloque) {
                return true;
            }
        }
        Recorrido<Calificacion> enExpediente = expediente.recorrido();
        while (enExpediente.haySiguiente()) {
            if (enExpediente.siguiente().getAsignatura().getBloqueOptativo() == bloque) {
                return true;
            }
        }
        return false;
    }

    public boolean estaEsperando(Asignatura asignatura) {
        return esperas.contiene(asignatura);
    }

    void matricular(Asignatura asignatura) {
        matricula.insertarAlFinal(asignatura);
    }

    boolean anular(Asignatura asignatura) {
        return matricula.eliminar(asignatura);
    }

    void esperar(Asignatura asignatura) {
        esperas.insertarAlFinal(asignatura);
    }

    boolean dejarDeEsperar(Asignatura asignatura) {
        return esperas.eliminar(asignatura);
    }

    public void imprimirMatricula() {
        System.out.println("  Matrícula de " + nombre + " (" + creditosMatriculados() + " ECTS):");
        Recorrido<Asignatura> recorrido = matricula.recorrido();
        while (recorrido.haySiguiente()) {
            System.out.println("    - " + recorrido.siguiente());
        }
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

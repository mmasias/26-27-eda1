public class Semestre {
    private int curso;
    private int numero;
    private Lista<Asignatura> asignaturas;

    public Semestre(int curso, int numero) {
        this.curso = curso;
        this.numero = numero;
        this.asignaturas = new Lista<>();
    }

    void agregar(Asignatura asignatura) {
        assert asignatura.getCurso() == curso && asignatura.getSemestre() == numero : asignatura + " no es de este semestre";
        asignaturas.insertarAlFinal(asignatura);
    }

    // Las optativas de un mismo bloque son alternativas: el bloque cuenta una sola vez.
    public int creditos() {
        int total = 0;
        boolean[] bloqueContado = new boolean[5];
        Recorrido<Asignatura> recorrido = asignaturas.recorrido();
        while (recorrido.haySiguiente()) {
            Asignatura asignatura = recorrido.siguiente();
            if (!asignatura.esOptativa()) {
                total = total + asignatura.getCreditos();
            } else if (!bloqueContado[asignatura.getBloqueOptativo()]) {
                bloqueContado[asignatura.getBloqueOptativo()] = true;
                total = total + asignatura.getCreditos();
            }
        }
        return total;
    }

    public void imprimir() {
        System.out.println("  " + curso + "º curso, semestre " + numero + " (" + creditos() + " ECTS)");
        String bloqueAbierto = "";
        Recorrido<Asignatura> recorrido = asignaturas.recorrido();
        while (recorrido.haySiguiente()) {
            Asignatura asignatura = recorrido.siguiente();
            if (!asignatura.esOptativa()) {
                System.out.println("    " + asignatura.getCodigo() + "  " + asignatura.getNombre() + " (" + asignatura.getCreditos() + ")");
            } else {
                if (!bloqueAbierto.equals(asignatura.getNombreBloque())) {
                    bloqueAbierto = asignatura.getNombreBloque();
                    System.out.println("    " + bloqueAbierto + " (" + asignatura.getCreditos() + "), elegir una:");
                }
                System.out.println("      " + asignatura.getCodigo() + "  " + asignatura.getNombre());
            }
        }
    }
}

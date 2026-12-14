public class Pantalla {

    private Carrera carrera;
    private Expediente expediente;

    public Pantalla(Carrera carrera, Expediente expediente) {
        this.carrera = carrera;
        this.expediente = expediente;
    }

    public static void titulo(String texto) {
        System.out.println();
        System.out.println("== " + texto + " ==");
    }

    public void imprimirPlan() {
        System.out.println(carrera.getNombre());
        System.out.println("(✓ aprobada · ✗ suspendida · ● cursando · ○ pendiente)");
        for (int semestre = 1; semestre <= carrera.ultimoSemestre(); semestre++) {
            if (semestre % 2 == 1) {
                System.out.println("  " + ((semestre + 1) / 2) + "º curso");
            }
            String marca = semestre == expediente.getSemestreActual() ? "   ◀ semestre actual" : "";
            System.out.println("    Semestre " + semestre + marca);
            System.out.println("      → " + imprimirSemestre(semestre) + " ECTS");
        }
    }

    private int imprimirSemestre(int semestre) {
        int ectsSemestre = 0;
        String grupoAnterior = null;
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            NodoAsignatura actual = carrera.getAsignatura(i);
            if (actual.getSemestre() != semestre) {
                continue;
            }
            if (actual.esOptativa()) {
                if (!actual.getGrupoOptativa().equals(grupoAnterior)) {
                    System.out.println("      " + actual.getGrupoOptativa() + " (6 ECTS, elegir una):");
                    grupoAnterior = actual.getGrupoOptativa();
                    ectsSemestre = ectsSemestre + actual.getEcts();
                }
                System.out.println("          " + actual + actual.getDetalleIntento());
            } else {
                System.out.println("      " + actual + " · " + actual.getEcts() + " ECTS · " + actual.getTipo()
                        + actual.getDetalleIntento());
                ectsSemestre = ectsSemestre + actual.getEcts();
            }
        }
        return ectsSemestre;
    }

    public void imprimirRepeticiones() {
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            NodoAsignatura actual = carrera.getAsignatura(i);
            if (actual.estaSuspendida() && !actual.esRepeticion()) {
                String recorrido = actual.getCodigo() + ": sem " + actual.getSemestre() + " ✗";
                NodoAsignatura intento = actual.getIntentoSiguiente();
                while (intento != null) {
                    recorrido = recorrido + " → sem " + intento.getSemestre() + " " + intento.getEstado().getSimbolo();
                    intento = intento.getIntentoSiguiente();
                }
                System.out.println(recorrido);
            }
        }
    }

    public void imprimirConexiones(String codigo) {
        NodoAsignatura nodo = carrera.buscarOAvisar(codigo);
        if (nodo == null) {
            return;
        }
        String texto = nodo.getEtiqueta() + " ← necesita:";
        for (int i = 0; i < nodo.getNumPrevias(); i++) {
            texto = texto + " " + nodo.getPrevia(i).getEtiqueta();
        }
        texto = texto + "   |   abre:";
        for (int i = 0; i < nodo.getNumSiguientes(); i++) {
            texto = texto + " " + nodo.getSiguiente(i).getEtiqueta();
        }
        System.out.println(texto);
    }

    public void imprimirResumen() {
        System.out.println("Nodos (asignaturas + intentos): " + carrera.getNumAsignaturas());
        System.out.println("Conexiones (incluye " + carrera.getNumRepeticiones() + " de repetición): " + carrera.getNumConexiones());
        System.out.println("ECTS del grado: " + carrera.ectsTotales());
    }
}
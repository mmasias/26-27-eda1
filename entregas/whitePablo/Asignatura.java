public class Asignatura {
    private static final String[] ROMANOS = { "", "I", "II", "III", "IV" };

    private int codigo;
    private String nombre;
    private int creditos;
    private int curso;
    private int semestre;
    private int bloqueOptativo;
    private int indice;
    private Lista<Asignatura> requisitos;
    private Lista<Asignatura> habilita;
    private Cupo cupo;

    public Asignatura(int codigo, String nombre, int creditos) {
        assert codigo >= 1110 && codigo <= 4259 : "Código fuera del esquema CSPO: " + codigo;
        assert creditos > 0 : "Una asignatura tiene créditos";
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.curso = codigo / 1000;
        this.semestre = (codigo / 100) % 10;
        assert semestre == 1 || semestre == 2 : "Semestre no válido en " + codigo;
        int opcion = codigo % 10;
        if (opcion == 0) {
            this.bloqueOptativo = 0;
        } else {
            assert curso >= 3 : "Solo hay optativas en 3º y 4º: " + codigo;
            this.bloqueOptativo = (curso - 3) * 2 + semestre;
        }
        this.indice = -1;
        this.requisitos = new Lista<>();
        this.habilita = new Lista<>();
        this.cupo = null;
    }

    void fijarIndice(int indice) {
        assert this.indice == -1 : "El índice ya estaba fijado";
        this.indice = indice;
    }

    void agregarRequisito(Asignatura previa) {
        assert previa != this : "Una asignatura no puede ser requisito de sí misma";
        assert !requisitos.contiene(previa) : previa + " ya era requisito de " + this;
        requisitos.insertarAlFinal(previa);
        previa.habilita.insertarAlFinal(this);
    }

    public void limitarPlazas(int plazas) {
        assert cupo == null : "La asignatura ya tenía cupo";
        cupo = new Cupo(plazas);
    }

    public Recorrido<Asignatura> recorrerRequisitos() {
        return requisitos.recorrido();
    }

    public Recorrido<Asignatura> recorrerHabilita() {
        return habilita.recorrido();
    }

    public int numeroDeRequisitos() {
        return requisitos.tamano();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getCurso() {
        return curso;
    }

    public int getSemestre() {
        return semestre;
    }

    // 1..8: posición del semestre en el plan (1º S1 = 1, ..., 4º S2 = 8)
    public int getSemestreDelPlan() {
        return (curso - 1) * 2 + semestre;
    }

    public int getIndice() {
        return indice;
    }

    public boolean esOptativa() {
        return bloqueOptativo > 0;
    }

    public int getBloqueOptativo() {
        return bloqueOptativo;
    }

    public String getNombreBloque() {
        return "Optativa " + ROMANOS[bloqueOptativo];
    }

    public boolean tieneCupo() {
        return cupo != null;
    }

    public Cupo getCupo() {
        return cupo;
    }

    @Override
    public String toString() {
        return nombre + " [" + codigo + "]";
    }
}

public class Curso {

    private final int numero;
    private final Lista<Semestre> semestres = new Lista<>();

    public Curso(int numero) {
        this.numero = numero;
    }

    public Semestre agregarSemestre(int numeroSemestre) {
        Semestre semestre = new Semestre(numeroSemestre);
        semestres.insertar(semestre);
        return semestre;
    }

    public int calcularCreditos() {
        int creditos = 0;
        for (int posicion = 0; posicion < semestres.contarElementos(); posicion++) {
            creditos = creditos + semestres.getElemento(posicion).calcularCreditos();
        }
        return creditos;
    }

    public int getNumero() {
        return numero;
    }

    public Lista<Semestre> getSemestres() {
        return semestres;
    }

    @Override
    public String toString() {
        return "Curso " + numero;
    }
}

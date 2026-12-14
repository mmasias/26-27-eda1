public class Cupo {
    private int plazas;
    private Lista<Alumno> admitidos;
    private Cola<Alumno> espera;
    private Lista<Alumno> renuncias;

    public Cupo(int plazas) {
        assert plazas > 0 : "Un cupo tiene al menos una plaza";
        this.plazas = plazas;
        this.admitidos = new Lista<>();
        this.espera = new Cola<>();
        this.renuncias = new Lista<>();
    }

    public boolean hayPlaza() {
        return admitidos.tamano() < plazas;
    }

    void admitir(Alumno alumno) {
        assert hayPlaza() : "No quedan plazas";
        assert !admitidos.contiene(alumno) : alumno + " ya estaba admitido";
        admitidos.insertarAlFinal(alumno);
    }

    boolean liberar(Alumno alumno) {
        return admitidos.eliminar(alumno);
    }

    int ponerEnEspera(Alumno alumno) {
        assert !renuncio(alumno) : alumno + " ya renunció a esta lista de espera";
        espera.encolar(alumno);
        return espera.tamano();
    }

    boolean hayEspera() {
        return !espera.estaVacia();
    }

    Alumno siguienteEnEspera() {
        return espera.desencolar();
    }

    void anotarRenuncia(Alumno alumno) {
        renuncias.insertarAlFinal(alumno);
    }

    boolean renuncio(Alumno alumno) {
        return renuncias.contiene(alumno);
    }

    public int getPlazas() {
        return plazas;
    }

    public int getOcupadas() {
        return admitidos.tamano();
    }

    public int getEnEspera() {
        return espera.tamano();
    }
}

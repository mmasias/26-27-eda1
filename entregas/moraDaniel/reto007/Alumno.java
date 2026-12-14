public class Alumno {

    private final String nombre;
    private final Expediente expediente;

    public Alumno(String nombre, Grado grado) {
        this.nombre = nombre;
        this.expediente = new Expediente(grado);
    }

    public String getNombre() {
        return nombre;
    }

    public Expediente getExpediente() {
        return expediente;
    }
}

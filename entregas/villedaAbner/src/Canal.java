public class Canal {
    private Cola canal;
    private int precio;
    private int numeroCanal;

    public Canal(int precio, int numeroCanal){
        canal = new Cola();
        this.precio = precio;
        this.numeroCanal = numeroCanal; 
    }

    public int obtenerNumeroCanal(){
        return numeroCanal;
    }
}

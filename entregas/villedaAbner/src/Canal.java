public class Canal {
    private Cola canal;
    private int precio;
    private int numeroCanal;

    public Canal(int precio, int numeroCanal){
        canal = new Cola();
        this.precio = precio;
        this.numeroCanal = numeroCanal; 
    }
    
    public void reponerUnidad(int lote){
        canal.encolar(lote);
    }

    public int sacarUnidad(){
       return canal.desencolar();
    }

    public boolean  estaVacio(){
        return canal.estaVacia();
    }

    public int obtenerNumeroCanal(){
        return numeroCanal;
    }

    public int obtenerPrecio() {
       return precio;
    }
}

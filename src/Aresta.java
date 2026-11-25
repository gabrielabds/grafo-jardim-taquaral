public class Aresta<TIPO> {
    private double peso;
    private Vertice<TIPO> inicio;
    private Vertice<TIPO> fim;
    private boolean interditada;

    public Aresta(double peso, Vertice<TIPO> inicio, Vertice<TIPO> fim) {
        this.peso = peso;
        this.inicio = inicio;
        this.fim = fim;
        this.interditada = false;
    }

    public double getPeso() {
        return peso;
    }

    public Vertice<TIPO> getInicio() {
        return inicio;
    }

    public Vertice<TIPO> getFim() {
        return fim;
    }

    public boolean isInterditada() {
        return interditada;
    }

    public void setInterditada(boolean interditada) {
        this.interditada = interditada;
    }
}

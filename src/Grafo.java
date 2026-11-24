import java.util.ArrayList;

public class Grafo<TIPO> {
    private ArrayList<Vertice<TIPO>> vertices;
    private ArrayList<Aresta<TIPO>> arestas;


    public Grafo() {
        this.vertices = new ArrayList<Vertice<TIPO>>();
        this.arestas = new ArrayList<Aresta<TIPO>>();
    }

    public void adicionaVertice(TIPO dado) {
        Vertice<TIPO> novoVertice = new Vertice<TIPO>(dado);
        this.vertices.add(novoVertice);
    }

    public void adicionaAresta(double peso, TIPO dadoInicio, TIPO dadoFim) throws Exception {
        Vertice<TIPO> inicio = this.getVertice(dadoInicio);
        Vertice<TIPO> fim = this.getVertice(dadoFim);

        Aresta<TIPO> novaAresta = new Aresta<TIPO>(peso, inicio, fim);
        inicio.adicionarArestaSaida(novaAresta);
        this.arestas.add(novaAresta);
    }

    public Vertice<TIPO> getVertice(TIPO dado) throws Exception {
        for (int i = 0; i < this.vertices.size(); i++) {
            if (vertices.get(i).getDado().equals(dado)) {
                return vertices.get(i);
            }
        }
        throw new Exception("Dado não encontrado");
    }

    public void adicionaRua(double peso, TIPO a, TIPO b) throws Exception {
        adicionaAresta(peso, a, b);
        adicionaAresta(peso, b, a);
    }

    public void imprimir() {
        for (Vertice<TIPO> v : vertices) {
            System.out.print(v.getDado() + " -> ");

            // percorre as arestas de saída do vértice v e imprime, a letra do vértice de destino e a distância
            for (Aresta<TIPO> a : v.getArestasSaida()) {
                System.out.print(a.getFim().getDado() + " (" + a.getPeso() + ") | ");
            }

            System.out.println();
        }
    }
}

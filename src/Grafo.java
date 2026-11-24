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

}

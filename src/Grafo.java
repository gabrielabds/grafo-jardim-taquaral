import java.util.ArrayList;
import java.util.Collections;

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
        throw new Exception("Ponto " + dado + " não encontrado no mapa.");
    }

    public void adicionaRua(double peso, TIPO a, TIPO b) throws Exception {
        adicionaAresta(peso, a, b);
        adicionaAresta(peso, b, a);
    }

    public void imprimir() {
        for (Vertice<TIPO> v : vertices) {
            System.out.print(v.getDado() + " -> ");

            // percorre as arestas de saída do vértice v e imprime, a letra do vértice de destino e a distância.
            for (Aresta<TIPO> a : v.getArestasSaida()) {
                System.out.print(a.getFim().getDado() + " (" + a.getPeso() + ") | ");
            }

            System.out.println();
        }
    }

    public ArrayList<Vertice<TIPO>> dijkstra(TIPO dadoPartida, TIPO dadoChegada) throws Exception {
        Vertice<TIPO> partida = getVertice(dadoPartida);
        Vertice<TIPO> chegada = getVertice(dadoChegada);

        //inicialmente, considero que a distância até todos os vértices é infinita.
        for (Vertice<TIPO> v : vertices) {
            v.setDistancia(Double.MAX_VALUE);
            v.setAnterior(null);
            v.setVisitado(false);
        }

        //A distância de um vértice até ele mesmo é 0.
        partida.setDistancia(0);
        while (!chegada.isVisitado()) {
            Vertice<TIPO> atualEsquina = menorNaoVisitado();
            atualEsquina.setVisitado(true);

            for (Aresta<TIPO> a : atualEsquina.getArestasSaida()) {
                Vertice<TIPO> vizinho = a.getFim();

                if (!vizinho.isVisitado() && !a.isInterditada()) {
                    double novaDistancia = atualEsquina.getDistancia() + a.getPeso();
                    if (novaDistancia < vizinho.getDistancia()) {
                        vizinho.setDistancia(novaDistancia);
                        vizinho.setAnterior(atualEsquina);
                    }
                }
            }
        }
        // se a distância da chegada continua infinita, não existe caminho
        if (chegada.getDistancia() == Double.MAX_VALUE) {
            return new ArrayList<>();   // devolve uma lista vazia = "sem caminho"
        }

        return montarCaminho(chegada);
    }

    private Vertice<TIPO> menorNaoVisitado() {
        Vertice<TIPO> menor = null;
        for (Vertice<TIPO> v : vertices) {
            if (!v.isVisitado()) {
                if (menor == null || v.getDistancia() < menor.getDistancia()) {
                    menor = v;
                }
            }
        }
        return menor;
    }

    private ArrayList<Vertice<TIPO>> montarCaminho(Vertice<TIPO> chegada) {
        ArrayList<Vertice<TIPO>> caminho = new ArrayList<>();
        Vertice<TIPO> atual = chegada;

        while (atual != null) {
            caminho.add(atual);
            atual = atual.getAnterior();
        }
        Collections.reverse(caminho);

        return caminho;
    }

    private Aresta<TIPO> buscarAresta(Vertice<TIPO> inicio, Vertice<TIPO> fim) {
        for (Aresta<TIPO> a : inicio.getArestasSaida()) {
            if (a.getFim() == fim) {
                return a;
            }
        }
        return null;
    }

    public double calcularDistancia(ArrayList<Vertice<TIPO>> caminho) {
        double total = 0;

        for (int i = 0; i < caminho.size() - 1; i++) {
            Vertice<TIPO> atual = caminho.get(i);
            Vertice<TIPO> proximo = caminho.get(i + 1);
            Aresta<TIPO> rua = buscarAresta(atual, proximo);
            total += rua.getPeso();
        }

        return total;
    }

    public ArrayList<Vertice<TIPO>> segundoCaminho(TIPO dadoPartida, TIPO dadoChegada, ArrayList<Vertice<TIPO>> primeiro) throws Exception {
        ArrayList<Vertice<TIPO>> melhor = new ArrayList<>();   // começa vazio = "ainda não achei"
        double melhorDistancia = Double.MAX_VALUE;              // começa infinito

        for (int i = 0; i < primeiro.size() - 1; i++) {
            Vertice<TIPO> atual = primeiro.get(i);
            Vertice<TIPO> proximo = primeiro.get(i + 1);
            Aresta<TIPO> rua = buscarAresta(atual, proximo);

            // 1. fechar a rua para calcular outras rotas
            rua.setInterditada(true);

            // roda o Dijkstra de novo e guardar o resultado numa variável
            ArrayList<Vertice<TIPO>> segundaOpcao = dijkstra(dadoPartida, dadoChegada);

            rua.setInterditada(false);

            if (!segundaOpcao.isEmpty()) {
                double alternativa = calcularDistancia(segundaOpcao);
                if (alternativa < melhorDistancia) {
                    melhorDistancia = alternativa;
                    melhor = segundaOpcao;
                }

            }
        }

        return melhor;
    }
}

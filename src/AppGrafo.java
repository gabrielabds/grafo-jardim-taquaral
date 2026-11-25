import java.util.ArrayList;
import java.util.Scanner;

public class AppGrafo {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Grafo<String> grafo = new Grafo<String>();

        // cadastra os pontos do mapa do Jardim Taquaral
        String[] vertices = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "X"};
        for (int i = 0; i < vertices.length; i++) {
            grafo.adicionaVertice(vertices[i]);
        }

        // cadastra as ruas (cada uma nos dois sentidos) com a distância em metros
        grafo.adicionaRua(300, "A", "B");
        grafo.adicionaRua(47, "B", "C");
        grafo.adicionaRua(62, "C", "D");
        grafo.adicionaRua(8, "D", "E");
        grafo.adicionaRua(13, "E", "F");
        grafo.adicionaRua(230, "E", "G");
        grafo.adicionaRua(141, "C", "H");
        grafo.adicionaRua(138, "H", "I");
        grafo.adicionaRua(153, "I", "J");
        grafo.adicionaRua(512, "J", "K");
        grafo.adicionaRua(135, "K", "L");
        grafo.adicionaRua(50, "L", "M");
        grafo.adicionaRua(187, "L", "N");
        grafo.adicionaRua(108, "N", "O");
        grafo.adicionaRua(82, "O", "P");
        grafo.adicionaRua(215, "P", "Q");
        grafo.adicionaRua(97, "Q", "R");
        grafo.adicionaRua(33, "R", "S");
        grafo.adicionaRua(38, "S", "V");
        grafo.adicionaRua(370, "V", "A");
        grafo.adicionaRua(243, "R", "T");
        grafo.adicionaRua(207, "S", "T");
        grafo.adicionaRua(210, "V", "U");
        grafo.adicionaRua(22, "T", "U");
        grafo.adicionaRua(107, "U", "X");
        grafo.adicionaRua(317, "X", "A");

        // grafo.imprimir();

        System.out.print("Ponto de partida: ");
        String partida = sc.nextLine().trim().toUpperCase();

        System.out.print("Ponto de chegada: ");
        String chegada = sc.nextLine().trim().toUpperCase();

        try {
            ArrayList<Vertice<String>> caminho1 = grafo.dijkstra(partida, chegada);

            if (caminho1.isEmpty()) {
                System.out.println("Não existe caminho entre " + partida + " e " + chegada + ".");
            } else {
                // calcula a distância ANTES de rodar o segundo caminho
                double distancia1 = grafo.calcularDistancia(caminho1);
                ArrayList<Vertice<String>> caminho2 = grafo.segundoCaminho(partida, chegada, caminho1);

                System.out.println("\nOpção 1 (menor caminho):");
                imprimirCaminho(caminho1, distancia1);

                if (!caminho2.isEmpty()) {
                    System.out.println("\nOpção 2:");
                    imprimirCaminho(caminho2, grafo.calcularDistancia(caminho2));
                } else {
                    System.out.println("\nNão existe um segundo caminho.");
                }
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }

    // imprime o trajeto ponto a ponto e a distância total
    public static void imprimirCaminho(ArrayList<Vertice<String>> caminho, double distancia) {
        for (int i = 0; i < caminho.size(); i++) {
            System.out.print(caminho.get(i).getDado());
            if (i < caminho.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("Distância total: " + distancia + " metros");
    }
}
public class AppGrafo {
    public static void main(String[] args) throws Exception {

        Grafo<String> grafo = new Grafo<String>();

        String[] vertices = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "X"};
        for (int i = 0; i < vertices.length; i++) {
            grafo.adicionaVertice(vertices[i]);
        }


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

        grafo.imprimir();
        grafo.dijkstra("Q", "V");
        grafo.dijkstra("A", "P");
    }
}

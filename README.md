# 🗺️ Grafo Jardim Taquaral

Programa em Java (console) que representa ruas do bairro **Jardim Taquaral** (Santo Amaro, São Paulo) como um **grafo ponderado** e calcula o **menor caminho** entre dois pontos usando o **algoritmo de Dijkstra**. Além da rota mais curta, o programa também sugere uma **segunda opção de caminho**.

Projeto individual desenvolvido como trabalho da faculdade (Análise e Desenvolvimento de Sistemas – SENAC).

---

## 📌 Como funciona

- Cada **ponto do mapa** (esquina/cruzamento) é um **vértice**, identificado por uma letra (`A` a `X`).
- Cada **rua** é uma **aresta** com **peso = distância em metros**.
- As ruas são cadastradas nos **dois sentidos** (ida e volta).
- O usuário informa o ponto de **partida** e o de **chegada**, e o programa mostra:
  1. **Opção 1** – o menor caminho (Dijkstra) e a distância total;
  2. **Opção 2** – um caminho alternativo, encontrado "interditando" cada rua da primeira rota, uma de cada vez, e rodando o Dijkstra de novo. Fica a melhor alternativa encontrada.

<!-- Se quiser, coloque aqui uma imagem do mapa com os pontos marcados:
![Mapa do Jardim Taquaral](docs/mapa.png)
-->

---

## 🧱 Estrutura do projeto

```
grafo-jardim-taquaral/
└── src/
    ├── AppGrafo.java   # classe principal: monta o mapa e lê partida/chegada
    ├── Grafo.java      # vértices, arestas, Dijkstra e segundo caminho
    ├── Vertice.java    # ponto do mapa + dados usados pelo Dijkstra
    └── Aresta.java     # rua entre dois pontos (peso e interdição)
```

| Classe | Responsabilidade |
|---|---|
| `Grafo<TIPO>` | Guarda vértices e arestas; `adicionaRua`, `dijkstra`, `calcularDistancia`, `segundoCaminho`, `imprimir` |
| `Vertice<TIPO>` | Guarda o dado (letra do ponto), as arestas de saída e os atributos do Dijkstra (`distancia`, `anterior`, `visitado`) |
| `Aresta<TIPO>` | Liga um vértice de início a um de fim, com `peso` (metros) e flag `interditada` |
| `AppGrafo` | Cadastra os 23 pontos e as ruas do bairro e conversa com o usuário pelo console |

---

## ⚙️ Algoritmo de Dijkstra (resumo)

1. Todas as distâncias começam como "infinito" e a partida começa com distância **0**.
2. A cada passo, escolhe o vértice **não visitado** com a **menor distância**.
3. Para cada vizinho, verifica se passar pelo vértice atual deixa o caminho mais curto; se sim, atualiza a distância e guarda de onde veio (`anterior`).
4. Repete até visitar o ponto de chegada.
5. O caminho é montado de trás pra frente seguindo o `anterior` e depois invertido.

---

## ▶️ Como executar

Pré-requisito: **Java (JDK 8 ou superior)** instalado.

```bash
# clonar o repositório
git clone https://github.com/gabrielabds/grafo-jardim-taquaral.git
cd grafo-jardim-taquaral

# compilar
javac -d bin src/*.java

# executar
java -cp bin AppGrafo
```

Também dá pra abrir a pasta no VS Code (com o Extension Pack for Java) ou em outra IDE e rodar a classe `AppGrafo`.

---

## 💻 Exemplo de uso

```
Ponto de partida: a
Ponto de chegada: u

Opção 1 (menor caminho):
A -> X -> U
Distância total: 424.0 metros

Opção 2:
A -> V -> U
Distância total: 580.0 metros
```

> A entrada não diferencia maiúsculas de minúsculas. Se o ponto digitado não existir, o programa avisa: `Erro: Ponto Z não encontrado no mapa.`

---

## 🛠️ Tecnologias

- Java
- Generics (`Grafo<TIPO>`, `Vertice<TIPO>`, `Aresta<TIPO>`)
- `ArrayList`, `Collections`, `Scanner`

---

## 📚 O que aprendi

- Representar um problema real (ruas de um bairro) como grafo ponderado;
- Implementar o algoritmo de Dijkstra do zero e entender cada etapa dele;
- Usar generics em Java para deixar as classes reutilizáveis;
- Pensar em rotas alternativas a partir da rota principal.

---

## 👩‍💻 Autora

**Gabriela Barbosa de Souza**
[GitHub](https://github.com/gabrielabds) · [LinkedIn](https://www.linkedin.com/in/gabriela-barbosa-de-souzagbs)

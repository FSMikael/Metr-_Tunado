<div align="center">

# 🚇 Metro Tunado

**Calculadora interativa de rotas para a rede metroferroviária de São Paulo, construída em Java com Teoria dos Grafos e Algoritmo de Dijkstra.**

[![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Maven-Project-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Swing](https://img.shields.io/badge/GUI-Java%20Swing%20%2F%20Java2D-007396?style=for-the-badge)](#tecnologias-utilizadas)
[![Algoritmo](https://img.shields.io/badge/Algoritmo-Dijkstra-2EA44F?style=for-the-badge)](#algoritmo-e-modelagem-em-grafo)
[![Rede](https://img.shields.io/badge/Rede-13%20Linhas%20%C2%B7%20175%20Esta%C3%A7%C3%B5es-0053A0?style=for-the-badge)](#rede-coberta)

<p>
  <a href="#sobre-o-projeto">Sobre</a> •
  <a href="#funcionalidades">Funcionalidades</a> •
  <a href="#rede-coberta">Rede Coberta</a> •
  <a href="#arquitetura-e-funcionamento">Arquitetura</a> •
  <a href="#como-executar">Como Executar</a> •
  <a href="#visão-de-futuro">Roadmap</a> •
  <a href="#equipe">Equipe</a>
</p>

</div>

---

## Sobre o Projeto

### De "Trabalho de Faculdade" a Solução Real

O **Metro Tunado** nasceu como um projeto de tema livre na disciplina de **Estrutura de Dados** do curso de **Análise e Desenvolvimento de Sistemas (ADS)** (Senac), ministrada pelo professor **Cláudio Benossi**, e evoluiu para uma aplicação visual e interativa capaz de calcular o menor trajeto entre estações do transporte sobre trilhos da Região Metropolitana de São Paulo.

Nosso objetivo sempre foi **transformar teoria em prática**: tirar conceitos de **Teoria dos Grafos** e do **Algoritmo de Dijkstra** do papel e aplicá-los em uma ferramenta rápida, didática, acessível e útil no dia a dia.

<p align="center">
  <img src="src/mTunado.jpg" alt="Mapa do Transporte Metropolitano utilizado no Metro Tunado" width="820" />
  <br />
  <em>Mapa interativo utilizado na aplicação — clique diretamente nas estações para traçar o menor percurso.</em>
</p>

---

## Funcionalidades

- **Mapa interativo clicável:** selecione a estação de origem (destacada com um marcador circular verde) e a estação de destino diretamente sobre o mapa da rede metropolitana.
- **Destaque visual da rota:** o trajeto encontrado é desenhado sobre o mapa com efeito luminoso (*glow* radial) em cada parada e uma linha contínua ligando todas as estações do percurso, preservando automaticamente a proporção do mapa ao redimensionar a janela.
- **Busca por texto tolerante a acentos e maiúsculas:** informe origem e destino nos campos superiores; a normalização Unicode (`NFD`) reconhece estações mesmo digitadas sem acentuação ou em letras minúsculas (por exemplo, `se`, `paraiso`, `tucuruvi`).
- **Listagem passo a passo do trajeto:** exibe a sequência completa de estações da origem ao destino e o total de estações percorridas no painel inferior.
- **Integração entre linhas:** considera automaticamente as estações de transferência entre Metrô, CPTM, ViaQuatro e ViaMobilidade.

---

## Rede Coberta

O grafo modela **13 linhas**, **175 estações** únicas e **186 conexões bidirecionais** distintas da malha metroferroviária de São Paulo:

| Linha | Cor | Trecho Modelado |
| :--- | :--- | :--- |
| **Linha 1** | Azul | Tucuruvi ↔ Jabaquara |
| **Linha 2** | Verde | Vila Madalena ↔ Vila Prudente |
| **Linha 3** | Vermelha | Palmeiras-Barra Funda ↔ Corinthians-Itaquera |
| **Linha 4** | Amarela | Luz ↔ Vila Sônia-Talita de Castro |
| **Linha 5** | Lilás | Capão Redondo ↔ Chácara Klabin |
| **Linha 7** | Rubi | Jundiaí ↔ Brás |
| **Linha 8** | Diamante | Amador Bueno ↔ Júlio Prestes |
| **Linha 9** | Esmeralda | Osasco ↔ Varginha |
| **Linha 10** | Turquesa | Brás ↔ Rio Grande da Serra |
| **Linha 11** | Coral | Luz ↔ Estudantes |
| **Linha 12** | Safira | Brás ↔ Calmon Viana |
| **Linha 13** | Jade | Engenheiro Goulart ↔ Aeroporto-Guarulhos |
| **Linha 15** | Prata | Vila Prudente ↔ Jardim Colonial |

---

## Arquitetura e Funcionamento

O código foi organizado separando a **camada de modelo** (estrutura de grafos, dados da rede e cálculo de rotas) da **camada visual** (interface gráfica e interação com o usuário), facilitando manutenção, testes e futuras evoluções.

### Estrutura do Projeto

```text
Metro-Tunado/
├── pom.xml                                        # Configuração do projeto Maven (Java 11)
└── src/
    ├── mTunado.jpg                                # Imagem do mapa metropolitano renderizado na GUI
    ├── Consideracoes Finais.docx                  # Documento acadêmico de considerações finais
    └── main/java/org/example/
        ├── MapaTunado.java                        # Ponto de entrada (inicializa Model e View na EDT)
        ├── model/
        │   ├── Vertice.java                       # Vértice genérico com listas de arestas de entrada/saída
        │   ├── Aresta.java                        # Aresta ponderada direcionada entre dois vértices
        │   ├── Grafo.java                         # Grafo genérico + implementação do Algoritmo de Dijkstra
        │   └── MapaMetro.java                     # Cadastro das 175 estações, conexões e normalização de busca
        └── view/
            ├── ViewCalculadoraRota.java           # Janela principal (JFrame) com busca por texto e resultados
            ├── PainelMapaClicavel.java            # JPanel customizado: cliques, coordenadas e desenho da rota
            └── ExplicacoesDeItens                 # Notas de estudo sobre EDT, cliques e HashMap/HashSet
```

### Algoritmo e Modelagem em Grafo

- **Grafo genérico (`Grafo<TIPO>`):** implementado do zero com vértices e arestas direcionadas ponderadas. Em `MapaMetro`, cada trecho entre estações adjacentes é registrado em ambos os sentidos com peso uniforme `1.0`, o que garante que o menor caminho encontrado corresponda ao **menor número de paradas**.
- **Algoritmo de Dijkstra:** utiliza fila de prioridade (`PriorityQueue`) com *lazy deletion* (conjunto `HashSet` de visitados) para calcular as distâncias mínimas e reconstruir o trajeto via mapa de predecessores, com complexidade `O((V + E) log V)`.
- **Mapeamento de cliques e renderização (`PainelMapaClicavel`):** traduz dinamicamente as coordenadas entre a janela redimensionável e a imagem original (`src/mTunado.jpg`), identifica a estação mais próxima por distância euclidiana dentro de uma tolerância de `15 px` e desenha a rota com `Graphics2D` e `RadialGradientPaint`.
- **Segurança de threads na GUI:** a inicialização da interface é enfileirada via `SwingUtilities.invokeLater`, seguindo a regra da *Event Dispatch Thread (EDT)* do Swing.

---

## Tecnologias Utilizadas

- **Java 11+** (100% biblioteca padrão Java SE, sem dependências externas)
- **Java Swing & AWT / Java2D** (`JFrame`, `JPanel`, `Graphics2D`, `RadialGradientPaint`)
- **Apache Maven** (`pom.xml`)
- **Teoria dos Grafos & Algoritmo de Dijkstra** (implementação própria orientada a objetos)
- **Git & GitHub**

---

## Como Executar

### Pré-requisitos

- **JDK 11 ou superior** instalado e configurado no `PATH`.
- Opcionalmente, **Apache Maven** ou uma IDE Java (**IntelliJ IDEA**, **Eclipse** ou **VS Code**).

> [!IMPORTANT]
> Execute a aplicação sempre a partir da **raiz do projeto**, pois o mapa visual é carregado pelo caminho relativo `src/mTunado.jpg`.

### Opção 1 — Pela IDE (recomendado)

1. Clone ou baixe este repositório e abra a pasta do projeto na sua IDE (importando o `pom.xml` como projeto Maven).
2. Abra a classe `src/main/java/org/example/MapaTunado.java`.
3. Execute o método `main`.

### Opção 2 — Pelo terminal (somente com JDK, sem Maven)

**Windows (PowerShell):**

```powershell
New-Item -ItemType Directory -Force -Path target/classes | Out-Null
javac --release 11 -encoding UTF-8 -d target/classes (Get-ChildItem -Path src/main/java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp target/classes org.example.MapaTunado
```

**Linux / macOS:**

```bash
mkdir -p target/classes
javac --release 11 -encoding UTF-8 -d target/classes $(find src/main/java -name "*.java")
java -cp target/classes org.example.MapaTunado
```

### Opção 3 — Com Apache Maven

```bash
mvn compile
java -cp target/classes org.example.MapaTunado
```

### Como Usar

- **Pelo mapa:** clique em uma estação para definir a **origem** (um círculo verde aparecerá no ponto) e clique em outra estação para definir o **destino**. A rota será destacada no mapa e listada na parte inferior.
- **Por texto:** preencha os campos **Digite a Origem** e **Digite o Destino** no topo da janela e clique em **Calcular Rota** (acentos e maiúsculas são opcionais).

---

## Visão de Futuro

O **Metro Tunado** ainda está em evolução e tem grande potencial para crescer. Próximos passos planejados:

- [ ] Aprimorar o design visual e a usabilidade da interface gráfica.
- [ ] Destacar visualmente no mapa também as rotas pesquisadas pelos campos de texto.
- [ ] Adicionar animações de rotas e transições dinâmicas no percurso.
- [ ] Ponderar as arestas com tempo médio real de deslocamento e penalidade de baldeação entre linhas.
- [ ] Permitir salvar preferências e trajetos favoritos dos usuários.
- [ ] Integrar dados em tempo real (horários, status das estações e operação das linhas).
- [ ] Adaptar o sistema para totens interativos e painéis em estações reais.

---

## Contribuição

Estamos abertos a críticas construtivas, ideias e colaborações de engenheiros de software, professores, pesquisadores e entusiastas de mobilidade urbana!

1. Faça um **Fork** do projeto.
2. Crie uma branch para sua melhoria (`git checkout -b feat/minha-melhoria`).
3. Faça o commit das alterações (`git commit -m "feat: descreva sua melhoria"`).
4. Envie para o seu fork (`git push origin feat/minha-melhoria`) e abra um **Pull Request** — ou abra uma **Issue** com sua sugestão.

---

## Equipe

| Integrante | Função |
| :--- | :--- |
| **Eduardo Bonfim** | Desenvolvimento & Lógica |
| **Kaique Felipe** | Interface & Documentação |
| **Leonardo Dantas Albano** | Estrutura de Dados & Testes |
| **Antonio Mikael** | Suporte & Integração |

---

## Agradecimentos

> *"A melhor forma de aprender algoritmos é vê-los ganharem vida."*
> — **Equipe Metro Tunado**

- Ao professor **Cláudio Benossi**, pela orientação, inspiração e incentivo a pensar além do código durante a disciplina de Estrutura de Dados (ADS — Senac).
- Aos sistemas reais que serviram de inspiração para o projeto: **Metrô de São Paulo**, **CPTM (Companhia Paulista de Trens Metropolitanos)**, **ViaQuatro**, **ViaMobilidade**, **SPTrans** e **Prefeitura de São Paulo**.

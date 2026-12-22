package org.example.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.List;
import java.util.LinkedList;
import java.util.Collections;

public class Grafo<TIPO> {
    private ArrayList<Vertice<TIPO>> vertices;
    private ArrayList<Aresta<TIPO>> arestas;

    public Grafo() {
        this.vertices = new ArrayList<Vertice<TIPO>>();
        this.arestas = new ArrayList<Aresta<TIPO>>();
    }

    public ArrayList<Vertice<TIPO>> getVertices() {
        return vertices;
    }

    public void adicionarVertice(TIPO dado) {
        Vertice<TIPO> novoVertice = new Vertice<TIPO>(dado);
        this.vertices.add(novoVertice);
    }

    public void adicionarAresta(Double peso, TIPO dadoInicio, TIPO dadoFim) {
        Vertice<TIPO> inicio = this.getVertice(dadoInicio);
        Vertice<TIPO> fim = this.getVertice(dadoFim);

        if (inicio == null) {
            throw new IllegalArgumentException(" Início não Encontrado no grafo: " + dadoInicio);
        }
        if (fim == null) {
            throw new IllegalArgumentException(" Fim não encontrado no grafo: " + dadoFim);
        }

        Aresta<TIPO> aresta = new Aresta<TIPO>(peso, inicio, fim);
        inicio.adicionarArestaSaida(aresta);
        fim.adicionarArestaEntrada(aresta);
        this.arestas.add(aresta);
    }

    public Vertice<TIPO> getVertice(TIPO dado) {
        Vertice<TIPO> vertice = null;
        for (int i = 0; i < this.vertices.size(); i++) {
            if (this.vertices.get(i).getDado().equals(dado)) {
                vertice = this.vertices.get(i);
                break;
            }
        }
        return vertice;
    }

    public static class DijkstraResultado<TIPO> {
        private final Map<TIPO, Double> distancias;
        private final Map<TIPO, TIPO> predecessores;

        public DijkstraResultado(Map<TIPO, Double> distancias, Map<TIPO, TIPO> predecessores) {
            this.distancias = distancias;
            this.predecessores = predecessores;
        }
    }

    public DijkstraResultado<TIPO> dijkstra(TIPO dadoOrigem) {
        Vertice<TIPO> origem = this.getVertice(dadoOrigem);
        if (origem == null) {
            throw new IllegalArgumentException("Origem não Encontrado: " + dadoOrigem);
        }

        Map<Vertice<TIPO>, Double> distVert = new HashMap<>();
        Map<Vertice<TIPO>, Vertice<TIPO>> prevVert = new HashMap<>();
        HashSet<Vertice<TIPO>> visitados = new HashSet<>();

        for (Vertice<TIPO> v : this.vertices) {
            distVert.put(v, Double.POSITIVE_INFINITY);
            prevVert.put(v, null);
        }
        distVert.put(origem, 0.0);

        class Node {
            Vertice<TIPO> vert;
            Double dist;
            Node(Vertice<TIPO> vert, Double dist) { this.vert = vert; this.dist = dist; }
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Double.compare(a.dist, b.dist));
        pq.add(new Node(origem, 0.0));

        while (!pq.isEmpty()) {
            Node node = pq.poll();
            Vertice<TIPO> u = node.vert;

            if (visitados.contains(u)) continue;
            visitados.add(u);

            Double distU = distVert.get(u);
            if (distU.isInfinite()) continue;

            for (Aresta<TIPO> aresta : u.getArestasSaida()) {
                Vertice<TIPO> v = aresta.getFim();
                double peso = (aresta.getPeso() != null) ? aresta.getPeso() : 0.0;
                double alt = distU + peso;
                if (alt < distVert.get(v)) {
                    distVert.put(v, alt);
                    prevVert.put(v, u);
                    pq.add(new Node(v, alt));
                }
            }
        }

        Map<TIPO, Double> distancias = new HashMap<>();
        Map<TIPO, TIPO> predecessores = new HashMap<>();
        for (Vertice<TIPO> v : this.vertices) {
            distancias.put(v.getDado(), distVert.getOrDefault(v, Double.POSITIVE_INFINITY));
            Vertice<TIPO> p = prevVert.get(v);
            predecessores.put(v.getDado(), (p == null) ? null : p.getDado());
        }

        return new DijkstraResultado<TIPO>(distancias, predecessores);
    }

    public List<TIPO> caminhoMaisCurto(TIPO origem, TIPO destino) {
        if (this.getVertice(origem) == null) {
            throw new IllegalArgumentException(" Origem não Encontrado: " + origem);
        }
        if (this.getVertice(destino) == null) {
            throw new IllegalArgumentException(" Destino não Encontrado: " + destino);
        }

        DijkstraResultado<TIPO> res = dijkstra(origem);
        Map<TIPO, Double> dist = res.distancias;
        Map<TIPO, TIPO> prev = res.predecessores;

        Double d = dist.get(destino);
        if (d == null || d.isInfinite()) {
            return Collections.emptyList();
        }

        LinkedList<TIPO> caminho = new LinkedList<>();
        TIPO at = destino;
        while (at != null) {
            caminho.addFirst(at);
            if (at.equals(origem)) break;
            at = prev.get(at);
        }
        if (caminho.isEmpty() || !caminho.getFirst().equals(origem)) return Collections.emptyList();
        return caminho;
    }
}

package graph2.service;

import graph2.composite.Graph;
import graph2.strategy.AdjacencyMatrixStrategy;
import graph2.strategy.IncidenceMatrixStrategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GraphPrinter {

    private AdjacencyMatrixStrategy adj;
    private IncidenceMatrixStrategy inc;

    @Autowired
    public GraphPrinter(AdjacencyMatrixStrategy adj, IncidenceMatrixStrategy inc) {
        this.adj = adj;
        this.inc = inc;
    }
    public void printAdjacency(Graph graph) {
        adj.print(graph);
    }

    public void printIncidence(Graph graph) {
        inc.print(graph);
    }
}
package graph2.command;

import graph2.composite.Graph;
import graph2.strategy.PrintStrategy;

public class PrintAdjacencyCommand implements Command {

    private final Graph graph;
    private final PrintStrategy strategy;

    public PrintAdjacencyCommand(Graph graph, PrintStrategy strategy) {
        this.graph = graph;
        this.strategy = strategy;
    }

    @Override
    public void execute() {
        strategy.print(graph);
    }
}

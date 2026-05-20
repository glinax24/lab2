package graph2.command;

import graph2.composite.Graph;

public class PrintGraphCommand implements Command {

    private final Graph graph;

    public PrintGraphCommand(Graph graph) {
        this.graph = graph;
    }

    @Override
    public void execute() {
        graph.printInfo();
    }
}
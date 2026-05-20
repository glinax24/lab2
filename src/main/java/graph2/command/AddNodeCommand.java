package graph2.command;

import graph2.composite.Node;
import graph2.builder.NodeBuilder;
import graph2.composite.Graph;

public class AddNodeCommand implements Command {
    private final Graph graph;
    private final NodeBuilder builder;
    private final String name;
    private final String description;

    public AddNodeCommand(Graph graph, NodeBuilder builder, String name, String description) {
        this.graph = graph;
        this.builder = builder;
        this.name = name;
        this.description = description;
    }

    @Override
    public void execute() {
        Node node = builder
                .setName(name)
                .setDescription(description)
                .build();
        graph.addNode(node);
        System.out.println("Узел добавлен.");
    }
}

package graph2.command;

import graph2.builder.EdgeBuilder;
import graph2.composite.Edge;
import graph2.composite.Graph;
import graph2.composite.Node;

public class AddEdgeCommand implements Command {

    private final Graph graph;
    private final EdgeBuilder builder;
    private final String sourceName;
    private final String targetName;
    private final String relation;

    public AddEdgeCommand(Graph graph, EdgeBuilder builder, String sourceName, String targetName, String relation) {
        this.graph = graph;
        this.builder = builder;
        this.sourceName = sourceName;
        this.targetName = targetName;
        this.relation = relation;
    }

    @Override
    public void execute() {

        Node source = graph.findNode(sourceName);
        Node target = graph.findNode(targetName);

        if (source == null || target == null) {
            System.out.println("Начальный или конечный узел не найдены.");
            return;
        }

        Edge edge = builder
                .setSource(source)
                .setTarget(target)
                .setRelation(relation)
                .build();

        graph.addEdge(edge);

        System.out.println("Связь добавлена.");
    }
}

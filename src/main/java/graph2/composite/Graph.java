package graph2.composite;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class Graph implements GraphComponent {

    private final List<Node> nodes = new ArrayList<>();
    private final List<Edge> edges = new ArrayList<>();

    public void addNode(Node node) {
        nodes.add(node);
    }

    public void addEdge(Edge edge) {
        edges.add(edge);
    }

    public List<Node> getNodes() {
        return nodes;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public Node findNode(String name) {

        for (Node node : nodes) {

            if (node.getName().equals(name)) {
                return node;
            }
        }

        return null;
    }

    @Override
    public void printInfo() {

        System.out.println("=== Граф ===");

        System.out.println("Узлы:");

        for (Node node : nodes) {
            node.printInfo();
        }

        System.out.println();

        System.out.println("Связи:");

        for (Edge edge : edges) {
            edge.printInfo();
        }
    }

    @Override
    public String toString() {
        return "Graph{nodes='" + nodes +
                "', edges='" + edges + "'}";
    }
}
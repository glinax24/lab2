package graph2.strategy;

import graph2.composite.Edge;
import graph2.composite.Graph;
import graph2.composite.Node;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class AdjacencyMatrixStrategy
        implements PrintStrategy {

    @Override
    public void print(Graph graph) {

        List<Node> nodes = graph.getNodes();

        int size = nodes.size();

        int[][] matrix = new int[size][size];

        for (Edge edge : graph.getEdges()) {

            int from =
                    nodes.indexOf(edge.getSource());

            int to =
                    nodes.indexOf(edge.getTarget());

            matrix[from][to] = 1;
        }

        System.out.println();
        System.out.println("Матрица смежности:");

        System.out.print("   ");

        for (Node node : nodes) {
            System.out.print(node.getName() + " ");
        }

        System.out.println();

        for (int i = 0; i < size; i++) {

            System.out.print(
                    nodes.get(i).getName() + " "
            );

            for (int j = 0; j < size; j++) {

                System.out.print(
                        matrix[i][j] + " "
                );
            }

            System.out.println();
        }
    }
}
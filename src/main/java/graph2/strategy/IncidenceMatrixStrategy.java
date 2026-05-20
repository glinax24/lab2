package graph2.strategy;

import graph2.composite.Edge;
import graph2.composite.Graph;
import graph2.composite.Node;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class IncidenceMatrixStrategy
        implements PrintStrategy {

    @Override
    public void print(Graph graph) {

        List<Node> nodes = graph.getNodes();
        List<Edge> edges = graph.getEdges();

        int[][] matrix =
                new int[nodes.size()][edges.size()];

        for (int i = 0; i < edges.size(); i++) {

            Edge edge = edges.get(i);

            int from =
                    nodes.indexOf(edge.getSource());

            int to =
                    nodes.indexOf(edge.getTarget());

            matrix[from][i] = -1;
            matrix[to][i] = 1;
        }

        System.out.println();
        System.out.println("Матрица инцидентности:");

        System.out.print("    ");

        for (int i = 0; i < edges.size(); i++) {
            System.out.print("E" + i + " ");
        }

        System.out.println();

        for (int i = 0; i < nodes.size(); i++) {

            System.out.print(
                    nodes.get(i).getName() + " "
            );

            for (int j = 0; j < edges.size(); j++) {

                System.out.print(
                        matrix[i][j] + "  "
                );
            }

            System.out.println();
        }
    }
}

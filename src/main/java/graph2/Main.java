package graph2;

import graph2.command.*;
import graph2.config.AppConfig;
import graph2.composite.Graph;
import graph2.builder.NodeBuilder;
import graph2.builder.EdgeBuilder;
import graph2.strategy.AdjacencyMatrixStrategy;
import graph2.strategy.IncidenceMatrixStrategy;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Graph graph = context.getBean(Graph.class);
        AdjacencyMatrixStrategy adjStrategy = context.getBean(AdjacencyMatrixStrategy.class);
        IncidenceMatrixStrategy incStrategy = context.getBean(IncidenceMatrixStrategy.class);

        Scanner scanner = new Scanner(System.in, java.nio.charset.StandardCharsets.UTF_8);

        try {
            while (true) {
                System.out.println();
                System.out.println("1 - Добавить узел");
                System.out.println("2 - Добавить связь");
                System.out.println("3 - Напечатать граф");
                System.out.println("4 - Напечатать матрицу смежности");
                System.out.println("5 - Напечатать матрицу инцидентности");
                System.out.println("0 - Выход");


                int choice = scanner.nextInt();
                scanner.nextLine();

                Command command = null;

                switch (choice) {
                    case 1:
                        System.out.print("Имя узла: ");
                        String nodeName = scanner.nextLine();
                        System.out.print("Описание: ");
                        String description = scanner.nextLine();

                        NodeBuilder nodeBuilder = context.getBean(NodeBuilder.class);
                        command = new AddNodeCommand(graph, nodeBuilder, nodeName, description);
                        break;

                    case 2:
                        System.out.print("Начальный узел: ");
                        String source =
                                scanner.nextLine();

                        System.out.print("Конечный узел: ");
                        String target =
                                scanner.nextLine();

                        System.out.print("Описание: ");
                        String relation =
                                scanner.nextLine();
                        EdgeBuilder edgeBuilder = context.getBean(EdgeBuilder.class);
                        command = new AddEdgeCommand(graph, edgeBuilder, source, target, relation);
                        break;

                    case 3:
                        command = new PrintGraphCommand(graph);
                        break;

                    case 4:
                        command = new PrintAdjacencyCommand(graph, adjStrategy);
                        break;

                    case 5:
                        command = new PrintIncidenceCommand(graph, incStrategy);
                        break;

                    case 0:
                        return;
                }

                if (command != null) {
                    command.execute();
                }
            }
        } finally {
            context.close();
            scanner.close();
        }
    }
}
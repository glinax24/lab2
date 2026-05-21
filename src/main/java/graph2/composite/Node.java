package graph2.composite;

public class Node implements GraphComponent {

    private final String name;
    private final String description;

    public Node(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    @Override
    public void printInfo() {
        System.out.println(
                "Узел: " + name +
                        " | Описание: " + description
        );
    }

    @Override
    public String toString() {
        return "Node{name='" + name +
                "', description='" + description + "'}";
    }
}

package graph2.composite;

public class Edge implements GraphComponent {

    private final Node source;
    private final Node target;
    private final String relation;

    public Edge(Node source, Node target, String relation) {
        this.source = source;
        this.target = target;
        this.relation = relation;
    }

    public Node getSource() {
        return source;
    }

    public Node getTarget() {
        return target;
    }

    @Override
    public void printInfo() {

        System.out.println(
                source.getName() +
                        " -> " +
                        target.getName() +
                        " | " +
                        relation
        );
    }
    @Override
    public String toString() {
        return "Edge{source='" + source + ", target=" + target +
                "', description='" + relation + "'}";
    }

}

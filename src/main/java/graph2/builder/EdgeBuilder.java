package graph2.builder;

import graph2.composite.Edge;
import graph2.composite.Node;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

@Component
@Scope("prototype")
public class EdgeBuilder {

    private Node source;
    private Node target;
    private String relation;

    public EdgeBuilder setSource(Node source) {
        this.source = source;
        return this;
    }

    public EdgeBuilder setTarget(Node target) {
        this.target = target;
        return this;
    }

    public EdgeBuilder setRelation(String relation) {
        this.relation = relation;
        return this;
    }

    public Edge build() {
        return new Edge(source, target, relation);
    }
}

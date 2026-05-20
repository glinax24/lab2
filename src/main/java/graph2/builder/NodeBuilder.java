package graph2.builder;

import graph2.composite.Node;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

@Component
@Scope("prototype")
public class NodeBuilder {

    private String name;
    private String description;

    public NodeBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public NodeBuilder setDescription(String description) {
        this.description = description;
        return this;
    }

    public Node build() {
        return new Node(name, description);
    }
}
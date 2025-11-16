package frontend.ast;

import frontend.parser.NodeType;

public class Exp extends ASTNode {
    public Exp() {
        super(NodeType.Exp);
    }

    public void parse() {
        System.out.println("parse exp");
        this.addNode(new AddExp());
    }

}

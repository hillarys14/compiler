package frontend.ast;

import frontend.parser.NodeType;

public class Cond extends ASTNode {
    public Cond() {
        super(NodeType.Cond);
    }

    public void parse() {
        System.out.println("parse cond");
        this.addNode(new LOrExp());
    }

}

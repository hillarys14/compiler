package frontend.ast;

import frontend.parser.NodeType;

public class ConstExp extends ASTNode {
    public ConstExp() {
        super(NodeType.ConstExp);
    }

    public void parse() {
        System.out.println("parse constexp");
        this.addNode(new AddExp());
    }
}
package frontend.ast;

import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class UnaryOp extends ASTNode {
    public UnaryOp() {
        super(NodeType.UnaryOp);
    }

    public void parse() {
        System.out.println("parse unaryop");
        this.addNode(new TokenNode());
    }
}

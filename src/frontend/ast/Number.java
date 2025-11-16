package frontend.ast;

import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class Number extends ASTNode {

    public Number() {
        super(NodeType.Number);
    }

    public void parse() {
        this.addNode(new TokenNode());
    }
}

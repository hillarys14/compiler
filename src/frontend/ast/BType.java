package frontend.ast;

import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class BType extends ASTNode {
    public BType() {
        super(NodeType.BType);
    }

    public void parse() {
        this.addNode(new TokenNode());
    }
}

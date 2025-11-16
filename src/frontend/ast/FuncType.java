package frontend.ast;

import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class FuncType extends ASTNode {

    public FuncType() {
        super(NodeType.FuncType);
    }

    public void parse() {
        System.out.println("parse functype");
        this.addNode(new TokenNode());
    }
}

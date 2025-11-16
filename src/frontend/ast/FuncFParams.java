package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class FuncFParams extends ASTNode {

    public FuncFParams() {
        super(NodeType.FuncFParams);
    }

    public void parse() {
        this.addNode(new FuncFParam());
        while (match(TokenType.COMMA)) {
            this.addNode(new TokenNode());
            this.addNode(new FuncFParam());
        }
    }

    public void visit() {
        for (ASTNode child: nodeList) {
            if (child instanceof FuncFParam) {
                child.visit();
            }
        }
    }

}

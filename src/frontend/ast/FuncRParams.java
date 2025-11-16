package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class FuncRParams extends ASTNode {

    public FuncRParams() {
        super(NodeType.FuncRParams);
    }

    public void parse() {
        System.out.println("parse funcrparams");
        this.addNode(new Exp());
        while (match(TokenType.COMMA)) {
            this.addNode(new TokenNode());
            this.addNode(new Exp());
        }
    }
}

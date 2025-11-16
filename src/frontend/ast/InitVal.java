package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class InitVal extends ASTNode{

    public InitVal() {
        super(NodeType.InitVal);
    }

    public void parse() {
        System.out.println("parse initval");
        if (!match(TokenType.LBRACE)) {
            this.addNode(new Exp());
        }
        else {
            this.addNode(new TokenNode());              // {
            if (!match(TokenType.RBRACE)) {
                this.addNode(new Exp());                // exp
                while (match(TokenType.COMMA)) {
                    this.addNode(new TokenNode());      // ,
                    this.addNode(new Exp());            // exp
                }
            }
            this.addNode(new TokenNode());              // }
        }
    }

}

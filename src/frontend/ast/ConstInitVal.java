package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class ConstInitVal extends ASTNode{

    public ConstInitVal() {
        super(NodeType.ConstInitVal);
    }

    public void parse() {
        System.out.println("parse constinitval");
        if (match(TokenType.LBRACE)) {
            this.addNode(new TokenNode());              // {
            if (!match(TokenType.RBRACE)) {
                this.addNode(new ConstExp());           // constexp
                while (match(TokenType.COMMA)) {
                    this.addNode(new TokenNode());      // ,
                    this.addNode(new ConstExp());       // constexp
                }
            }
            this.addNode(new TokenNode());          // }
        }
        else {
            this.addNode(new ConstExp());           // 单constexp
        }
    }

}

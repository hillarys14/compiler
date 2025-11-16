package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class LVal extends ASTNode {

    public LVal() {
        super(NodeType.LVal);
    }

    public void parse() {
        System.out.println("parse lval");
        this.addNode(new TokenNode());
        if (match(TokenType.LBRACK)) {
            this.addNode(new TokenNode());
            this.addNode(new Exp());
            if (match(TokenType.RBRACK)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'k');
            }
        }
    }

}

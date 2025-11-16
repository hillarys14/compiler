package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class PrimaryExp extends ASTNode {

    public PrimaryExp() {
        super(NodeType.PrimaryExp);
    }

    public void parse() {
        System.out.println("parse primaryexp");
        if (match(TokenType.LPARENT)) {
            this.addNode(new TokenNode());          // (
            this.addNode(new Exp());                // exp
            if (match(TokenType.RPARENT)) {
                this.addNode(new TokenNode());      //  )
            }
            else {
                this.addError(read(-1).getLineNum(), 'j');
            }
        }
        else if (match(TokenType.IDENFR)) {
            this.addNode(new LVal());
        }
        else {
            this.addNode(new Number());
        }
    }

}

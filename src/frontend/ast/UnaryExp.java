package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class UnaryExp extends ASTNode {

    public UnaryExp() {
        super(NodeType.UnaryExp);
    }

    public void parse() {
        System.out.println("parse unaryexp");
        if (match(TokenType.PLUS) || match(TokenType.MINU) || match(TokenType.NOT)) {
            this.addNode(new UnaryOp());
            this.addNode(new UnaryExp());
        }
        else if (match(TokenType.IDENFR) && read(1).getType() == TokenType.LPARENT) {
            this.addNode(new TokenNode());      // ident
            this.addNode(new TokenNode());      // (
            if (match(TokenType.IDENFR) || match(TokenType.LPARENT) || match(TokenType.INTCON)
            || match(TokenType.PLUS) || match(TokenType.MINU) || match(TokenType.NOT)) {
                this.addNode(new FuncRParams());
            }
            if (match(TokenType.RPARENT)) {
                this.addNode(new TokenNode());      // )
            }
            else {
                this.addError(read(-1).getLineNum(), 'j');
            }
        }
        else {
            this.addNode(new PrimaryExp());
        }
    }
}

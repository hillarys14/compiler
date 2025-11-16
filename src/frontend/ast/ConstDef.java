package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;
import frontend.visitor.Visitor;

public class ConstDef extends ASTNode{

    public ConstDef() {
        super(NodeType.ConstDef);
    }

    public void parse() {
        System.out.println("parse constdef");
        this.addNode(new TokenNode());          // ident
        if (match(TokenType.LBRACK)) {
            this.addNode(new TokenNode());      // [
            this.addNode(new ConstExp());       // constexp
            if (match(TokenType.RBRACK)) {
                this.addNode(new TokenNode());      // ]
            }
            else {
                this.addError(read(-1).getLineNum(), 'k');
            }

        }
        this.addNode(new TokenNode());          // =
        this.addNode(new ConstInitVal());       // constinitval
    }

    public void visit() {
        String identifier = ((TokenNode)nodeList.get(0)).getTokenValue();
        int type = ((TokenNode)nodeList.get(1)).getTokenType() == TokenType.LBRACK ? 1 : 0;

        Visitor.addSymbol(identifier, type, 1, 0);
    }
    
}

package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;
import frontend.visitor.Visitor;

public class VarDef extends ASTNode{

    public VarDef() {
        super(NodeType.VarDef);
    }

    public void parse() {
        System.out.println("parse vardef");
        this.addNode(new TokenNode());      // ident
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
        if (match(TokenType.ASSIGN)) {
            this.addNode(new TokenNode());  // =
            this.addNode(new InitVal());    // initval
        }
    }

    public void visit(int isStatic) {
        int type;
        if (nodeList.size() < 2) {
            type = 0;
        } else {
            type = ((TokenNode)nodeList.get(1)).getTokenType() == TokenType.LBRACK ? 1 : 0;
        }
        String identifier = ((TokenNode)nodeList.get(0)).getTokenValue();
        Visitor.addSymbol(identifier, type, 0, isStatic);
    }
    
}

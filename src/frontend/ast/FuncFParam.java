package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;
import frontend.visitor.Visitor;;

public class FuncFParam extends ASTNode{

    public FuncFParam() {
        super(NodeType.FuncFParam);
    }

    public void parse() {
        this.addNode(new BType());
        this.addNode(new TokenNode());
        if (match(TokenType.LBRACK)) {
            this.addNode(new TokenNode());
            if (match(TokenType.RBRACK)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'k');
            }
        }
    }

    public void visit() {
        int type = nodeList.size() > 2 ? 1 : 0;
        String identifier = ((TokenNode)nodeList.get(1)).getTokenValue();
        Visitor.addSymbol(identifier, type, 0, 0);
    }

}
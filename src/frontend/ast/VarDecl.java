package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class VarDecl extends ASTNode {

    public VarDecl() {
        super(NodeType.VarDecl);
    }

    public void parse() {
        System.out.println("parse vardecl");
        if (match(TokenType.STATICTK)) {
            this.addNode(new TokenNode());
        }
        this.addNode(new BType());
        this.addNode(new VarDef());
        while (match(TokenType.COMMA)) {
            this.addNode(new TokenNode());
            this.addNode(new VarDef());
        }
        if (!match(TokenType.SEMICN)) {
            this.addError(read(-1).getLineNum(), 'i');
        }
        else {
            this.addNode(new TokenNode());
        }
    }

    public void visit() {
        int isStatic = nodeList.get(0) instanceof TokenNode ? 1 : 0;

        for (ASTNode child: nodeList) {
            if (child instanceof VarDef) {
                ((VarDef)child).visit(isStatic);
            }
        }
    }
    
}

package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class ConstDecl extends ASTNode {

    public ConstDecl() {
        super(NodeType.ConstDecl);
    }

    public void parse() {
        System.out.println("parse constdecl");
        this.addNode(new TokenNode());          // const
        this.addNode(new BType());              // btype
        this.addNode(new ConstDef());           // constdef

        while (match(TokenType.COMMA)) {
            this.addNode(new TokenNode());      // ,
            this.addNode(new ConstDef());       // constdef
        }
        if (!match(TokenType.SEMICN)) {
            this.addError(read(-1).getLineNum(), 'i');
        }
        else {
            this.addNode(new TokenNode());          // ;
        }
    }

    public void visit() {
        for (int i = 2; i < nodeList.size(); i++) {
            ASTNode child = nodeList.get(i);
            if (child.nodeType == NodeType.ConstDef) {
                child.visit();
            }
        }
    }
    
}

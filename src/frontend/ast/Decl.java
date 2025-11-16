package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;

public class Decl extends ASTNode {

    public Decl() {
        super(NodeType.Decl);
    }

    public void parse() {
        System.out.println("parse decl");
        if (match(TokenType.CONSTTK)) {
            this.addNode(new ConstDecl());
        }
        else {
            this.addNode(new VarDecl());
        }
    }

    public void visit() {

        for (ASTNode child : this.getChildren()) {
            child.visit();
        }
    }

}

package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class ForStmt extends ASTNode {
    public ForStmt() {
        super(NodeType.ForStmt);
    }

    public void parse() {
        System.out.println("parse forstmt");
        this.addNode(new LVal());
        this.addNode(new TokenNode());
        this.addNode(new Exp());
        while (match(TokenType.COMMA)) {
            this.addNode(new TokenNode());
            this.addNode(new LVal());
            this.addNode(new TokenNode());
            this.addNode(new Exp());
        }
    }
}

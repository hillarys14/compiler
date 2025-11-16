package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;
import frontend.visitor.Visitor;

public class Block extends ASTNode {

    public Block() {
        super(NodeType.Block);
    }

    public void parse() {
        System.out.println("parse block");
        this.addNode(new TokenNode());
        while (!match(TokenType.RBRACE)) {
            this.addNode(new BlockItem());
        }
        this.addNode(new TokenNode());
    }

    public void visit() {
        Visitor.enterScope();

        for (ASTNode child: nodeList) {
            child.visit();
        }

        Visitor.exitScope();
    }
}

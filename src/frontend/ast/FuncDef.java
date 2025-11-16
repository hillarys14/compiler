package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;
import frontend.visitor.Visitor;

public class FuncDef extends ASTNode{

    public FuncDef() {
        super(NodeType.FuncDef);
    }

    public void parse() {
        System.out.println("parse funcdef");
        this.addNode(new FuncType());
        this.addNode(new TokenNode());
        this.addNode(new TokenNode());
        if (match(TokenType.INTTK)) {
            this.addNode(new FuncFParams());
        }
        if (match(TokenType.RPARENT)) {
            this.addNode(new TokenNode());
        }
        else {
            this.addError(read(-1).getLineNum(), 'j');
        }
        this.addNode(new Block());
    }

    public void visit() {

        int retype = ((TokenNode)(nodeList.get(0).getChildren().get(0))).getTokenType() == TokenType.VOIDTK ? 0 : 1;
        String identifier = ((TokenNode)nodeList.get(1)).getTokenValue();

        Visitor.enterScope();

        for (ASTNode child: this.getChildren()) {
            if (child.nodeType == NodeType.FuncFParams) {
                child.visit();
            }
            if (child.nodeType == NodeType.Block) {
                (child.nodeList.get(1)).visit();       // visit BlockItem to prevent double increment of scope level
            }
        }

        Visitor.exitScope();
        Visitor.addSymbol(identifier, retype, 0, null);       // edit needed
    }
}
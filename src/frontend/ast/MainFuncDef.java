package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class MainFuncDef extends ASTNode {

    public MainFuncDef() {
        super(NodeType.MainFuncDef);
    }

    public void parse() {

        this.addNode(new TokenNode());      // int
        this.addNode(new TokenNode());      // main
        this.addNode(new TokenNode());      // (
        if (match(TokenType.RPARENT)) {     // )
            this.addNode(new TokenNode());
        }
        else {
            this.addError(read(-1).getLineNum(), 'j');
        }
        this.addNode(new Block());
    }

    public void visit() {

        for (ASTNode child: nodeList) {
            if (child instanceof Block) {
                child.visit();
            }
        }
    }

}

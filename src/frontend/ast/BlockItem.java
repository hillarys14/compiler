package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;

public class BlockItem extends ASTNode {

    public BlockItem() {
        super(NodeType.BlockItem);
    }

    public void parse() {
        System.out.println("parse blockitem");
        if (match(TokenType.CONSTTK) || match(TokenType.INTTK) || match(TokenType.STATICTK)) {
            this.addNode(new Decl());
        }
        else {
            this.addNode(new Stmt());
        }

    }

    public void visit() {
        for (ASTNode child: nodeList) {
            child.visit();
        }
    }
}

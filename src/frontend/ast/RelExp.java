package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class RelExp extends ASTNode {
    public RelExp() {
        super(NodeType.RelExp);
    }

    public void parse() {
        System.out.println("parse relexp");
        this.addNode(new AddExp());
        while (match(TokenType.LSS) || match(TokenType.GRE) || match(TokenType.LEQ) || match(TokenType.GEQ)) {
            RelExp leftRelExp = new RelExp();
            leftRelExp.nodeList.addAll(this.nodeList);
            this.nodeList.clear();
            this.nodeList.add(leftRelExp);
            this.addNode(new TokenNode());
            this.addNode(new AddExp());
        }
    }
}

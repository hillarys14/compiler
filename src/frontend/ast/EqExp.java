package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class EqExp extends ASTNode {
    public EqExp() {
        super(NodeType.EqExp);
    }

    public void parse() {
        System.out.println("parse eqexp");
        this.addNode(new RelExp());
        while (match(TokenType.EQL) || match(TokenType.NEQ)) {
            EqExp leftEqExp = new EqExp();
            leftEqExp.nodeList.addAll(this.nodeList);
            this.nodeList.clear();
            this.nodeList.add(leftEqExp);
            this.addNode(new TokenNode());
            this.addNode(new RelExp());
        }
    }
}

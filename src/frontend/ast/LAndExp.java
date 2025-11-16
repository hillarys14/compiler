package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class LAndExp extends ASTNode {
    public LAndExp() {
        super(NodeType.LAndExp);
    }

    public void parse() {
        System.out.println("parse landexp");
        this.addNode(new EqExp());
        while (match(TokenType.AND)) {
            LAndExp leftLAndExp = new LAndExp();
            leftLAndExp.nodeList.addAll(this.nodeList);
            this.nodeList.clear();
            this.nodeList.add(leftLAndExp);
            this.addNode(new TokenNode());
            this.addNode(new EqExp());
        }
    }
}

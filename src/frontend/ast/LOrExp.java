package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class LOrExp extends ASTNode {
    public LOrExp() {
        super(NodeType.LOrExp);
    }

    public void parse() {
        System.out.println("parse lorexp");
        this.addNode(new LAndExp());
        while (match(TokenType.OR)) {
            LOrExp leftLOrExp = new LOrExp();
            leftLOrExp.nodeList.addAll(this.nodeList);
            this.nodeList.clear();
            this.nodeList.add(leftLOrExp);
            this.addNode(new TokenNode());
            this.addNode(new LAndExp());
        }
    }
}

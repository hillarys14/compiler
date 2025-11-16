package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class AddExp extends ASTNode {
    public AddExp() {
        super(NodeType.AddExp);
    }

    public void parse() {
        System.out.println("parse addexp");
        this.addNode(new MulExp());
        while (match(TokenType.PLUS) || match(TokenType.MINU)) {
            AddExp leftAddExp = new AddExp();
            leftAddExp.nodeList.addAll(this.nodeList);
            this.nodeList.clear();
            this.nodeList.add(leftAddExp);
            this.addNode(new TokenNode());
            this.addNode(new MulExp());
        }
    }
}

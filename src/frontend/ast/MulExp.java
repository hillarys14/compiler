package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class MulExp extends ASTNode {
    public MulExp() {
        super(NodeType.MulExp);
    }
    public void parse() {
        System.out.println("parse mulexp");
        this.addNode(new UnaryExp());
        while (match(TokenType.MULT) || match(TokenType.DIV) || match(TokenType.MOD)) {
            MulExp leftMulExp = new MulExp();
            leftMulExp.nodeList.addAll(this.nodeList);
            this.nodeList.clear();
            this.nodeList.add(leftMulExp);
            this.addNode(new TokenNode());
            this.addNode(new UnaryExp());
        }
    }
}

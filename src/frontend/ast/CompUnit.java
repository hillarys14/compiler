package frontend.ast;

import frontend.lexer.Token;
import frontend.lexer.TokenType;
import frontend.parser.NodeType;

public class CompUnit extends ASTNode{

    public CompUnit() {
        super(NodeType.CompUnit);
    }

    public void parse() {
        System.out.println("parse compunit");
        while (match(TokenType.CONSTTK) || match(TokenType.STATICTK) ||
                (match(TokenType.INTTK) && preRead().getType() == TokenType.IDENFR && prePreRead().getType() != TokenType.LPARENT)) {
            this.addNode(new Decl());
        }
        while (match(TokenType.VOIDTK) ||
                (match(TokenType.INTTK) && preRead().getType() == TokenType.IDENFR)) {
                this.addNode(new FuncDef());
        }
        if (match(TokenType.INTTK)) {
            Token preRead = preRead();
            if (preRead.getType() == TokenType.MAINTK) {
                this.addNode(new MainFuncDef());
            }
        }
    }

    public Token preRead() {
        System.out.println(read(1).getType());
        return read(1);

    }

    public Token prePreRead() {
        System.out.println(read(2).getType());
        return read(2);
    }

    public void visit() {
        for (ASTNode child : this.getChildren()) {
            child.visit();
        }
    }
}

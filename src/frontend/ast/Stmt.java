package frontend.ast;

import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.TokenNode;

public class Stmt extends ASTNode {
    public Stmt() {
        super(NodeType.Stmt);
    }
    public void parse() {
        System.out.println("parse stmt");

        if (match(TokenType.LBRACE)) {
            this.addNode(new Block());
        }
        else if (match(TokenType.IFTK)) {
            this.addNode(new TokenNode());
            this.addNode(new TokenNode());
            this.addNode(new Cond());
            if (match(TokenType.RPARENT)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'j');
            }
            this.addNode(new Stmt());
            if (match(TokenType.ELSETK)) {
                this.addNode(new TokenNode());
                this.addNode(new Stmt());
            }
        }
        else if (match(TokenType.FORTK)) {
            this.addNode(new TokenNode());
            this.addNode(new TokenNode());
            if (!match(TokenType.SEMICN)) {
                this.addNode(new ForStmt());
            }
            this.addNode(new TokenNode());
            if (!match(TokenType.SEMICN)) {
                this.addNode(new Cond());
            }
            this.addNode(new TokenNode());
            if (!match(TokenType.RPARENT)) {
                this.addNode(new ForStmt());
            }
            this.addNode(new TokenNode());
            this.addNode(new Stmt());
        }
        else if (match(TokenType.BREAKTK) || match(TokenType.CONTINUETK)) {
            this.addNode(new TokenNode());
            if (match(TokenType.SEMICN)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'i');
            }
        }
        else if (match(TokenType.RETURNTK)) {
            this.addNode(new TokenNode());
            if (match(TokenType.LPARENT) || match(TokenType.INTCON) || match(TokenType.IDENFR)
                    || match(TokenType.PLUS) || match(TokenType.MINU) || match(TokenType.NOT)) {
                this.addNode(new Exp());
            }
            if (match(TokenType.SEMICN)) {
                this.addNode(new TokenNode());
            } else {
                this.addError(read(-1).getLineNum(), 'i');
            }
        }
        else if (match(TokenType.PRINTFTK)) {
            this.addNode(new TokenNode());
            this.addNode(new TokenNode());
            this.addNode(new TokenNode());
            while (match(TokenType.COMMA)) {
                this.addNode(new TokenNode());
                this.addNode(new Exp());
            }
            if (match(TokenType.RPARENT)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'j');
            }
            if (match(TokenType.SEMICN)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'i');
            }
        }
        else if (match(TokenType.IDENFR) && ((read(1).getType() == TokenType.ASSIGN) || read(1).getType() == TokenType.LBRACK)) {
            this.addNode(new LVal());
            this.addNode(new TokenNode());
            this.addNode(new Exp());
            if (match(TokenType.SEMICN)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'i');
            }
        }
        else {
            if (match(TokenType.IDENFR) || match(TokenType.LPARENT) || match(TokenType.INTCON)
            || match(TokenType.PLUS) || match(TokenType.MINU) || match(TokenType.NOT)) {
                this.addNode(new Exp());
            }
            if (match(TokenType.SEMICN)) {
                this.addNode(new TokenNode());
            }
            else {
                this.addError(read(-1).getLineNum(), 'i');
            }
        }
    }

    public void visit() {
        for (ASTNode child: nodeList) {
            if (child instanceof Block) {
                child.visit();
            }
        }
    }
}

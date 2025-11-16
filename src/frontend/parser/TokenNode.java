package frontend.parser;

import frontend.ast.ASTNode;
import frontend.lexer.Token;
import frontend.lexer.TokenType;

public class TokenNode extends ASTNode {

    private Token token;

    public TokenNode() {
        super(NodeType.Token);
        this.token = getCurrentToken();
    }

    public String getTokenValue() {
        return token != null ? token.getValue() : null;
    }

    public TokenType getTokenType() {
        return token != null ? token.getType() : null;
    }

    public void parse() {
        next();
    }
}

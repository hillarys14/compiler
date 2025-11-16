package frontend.lexer;

public class Token {
    private TokenType type;
    private String value;
    private Integer number;
    private int lineNum;

    public Token(TokenType type, String value, Integer number, int lineNum) {
        this.type = type;
        this.value = value;
        this.number = number;
        this.lineNum = lineNum;
    }

    public TokenType getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    public Integer getNumber() {
        return number;
    }

    public int getLineNum() {
        return lineNum;
    }
}

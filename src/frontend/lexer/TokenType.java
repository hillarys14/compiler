package frontend.lexer;

public enum TokenType {
    IDENFR,
    INTCON,
    STRCON,
    CONSTTK,
    INTTK,
    STATICTK,
    BREAKTK,
    CONTINUETK,
    IFTK,
    MAINTK,
    ELSETK,
    NOT,
    AND,
    OR,
    FORTK,
    RETURNTK,
    VOIDTK,
    PLUS,
    MINU,
    PRINTFTK,
    MULT,
    DIV,
    MOD,
    LSS,
    LEQ,
    GRE,
    GEQ,
    EQL,
    NEQ,
    SEMICN,
    COMMA,
    LPARENT,
    RPARENT,
    LBRACK,
    RBRACK,
    LBRACE,
    RBRACE,
    ASSIGN,
    NOTE;

    public static TokenType getTokenType(String token) {
        if (token.length() > 1) {
            switch (token) {
                case "const":
                    return CONSTTK;
                case "int":
                    return INTTK;
                case "static":
                    return STATICTK;
                case "break":
                    return BREAKTK;
                case "continue":
                    return CONTINUETK;
                case "if":
                    return IFTK;
                case "main":
                    return MAINTK;
                case "else":
                    return ELSETK;
                case "for":
                    return FORTK;
                case "return":
                    return RETURNTK;
                case "void":
                    return VOIDTK;
                case "printf":
                    return PRINTFTK;
                case "&&":
                    return AND;
                case "||":
                    return OR;
                case "<=":
                    return LEQ;
                case ">=":
                    return GEQ;
                case "==":
                    return EQL;
                case "!=":
                    return NEQ;
                default:
                    return IDENFR;
            }
        } else {
            switch (token) {
                case "!":
                    return NOT;
                case "+":
                    return PLUS;
                case "-":
                    return MINU;
                case "*":
                    return MULT;
                case "/":
                    return DIV;
                case "%":
                    return MOD;
                case "<":
                    return LSS;
                case ">":
                    return GRE;
                case ";":
                    return SEMICN;
                case ",":
                    return COMMA;
                case "(":
                    return LPARENT;
                case ")":
                    return RPARENT;
                case "[":
                    return LBRACK;
                case "]":
                    return RBRACK;
                case "{":
                    return LBRACE;
                case "}":
                    return RBRACE;
                case "=":
                    return ASSIGN;
                default:
                    return IDENFR;
            }
        }
    }
}

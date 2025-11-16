package frontend.visitor;

public class Symbol {
    public int id;
    public String token;

    public Symbol(int id, String token) {
        this.id = id;
        this.token = token;
    }

    public String getToken() {
            return token;
    }

    public SymbolType getSymbolType() {
        return SymbolType.getSymbolType(this);
    }

}
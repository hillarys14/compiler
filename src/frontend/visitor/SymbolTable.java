package frontend.visitor;

import java.util.HashMap;

public class SymbolTable {
    public int tableId;
    public int fatherId;
    public HashMap<String, Symbol> directory = new HashMap<>();	

    public SymbolTable(int tableId, int fatherId) {
        this.tableId = tableId;
        this.fatherId = fatherId;
    }

    public void insertTable(String name, Symbol symbol) {
        directory.put(name, symbol);
    }

    public Symbol lookupTable(String name) {
        return directory.get(name);
    }
}

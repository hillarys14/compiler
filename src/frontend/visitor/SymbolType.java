package frontend.visitor;

public enum SymbolType {
    ConstInt,
    ConstIntArray,
    StaticInt,
    StaticIntArray,
    Int,
    IntArray,
    VoidFunc,
    IntFunc;

    public static SymbolType getSymbolType(Symbol symbol) {
        if (symbol instanceof VarSymbol) {
            VarSymbol varSymbol = (VarSymbol)symbol;
            if (varSymbol.getType() == 0) {
                if (varSymbol.getIsCon() == 1) {
                    return SymbolType.ConstInt;
                } else if (varSymbol.getIsStatic() == 1) {
                    return SymbolType.StaticInt;
                } else {
                    return SymbolType.Int;
                }
            } else {
                if (varSymbol.getIsStatic() == 1) {
                    return SymbolType.StaticIntArray;
                } else if (varSymbol.getIsCon() == 1) {
                    return SymbolType.ConstIntArray;
                } else {
                    return SymbolType.IntArray;
                }
            }
        } else {
            return ((FuncSymbol)symbol).getReType() == 0 ? SymbolType.VoidFunc : SymbolType.IntFunc;
        }
    }
}

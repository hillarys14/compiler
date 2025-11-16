package frontend.visitor;

public class FuncSymbol extends Symbol {
    public int retype;      // 0 -> void, 1 -> int
    public int paramNum;
    public int[] paramTypeList;     // 0 -> var, 1 -> array

    public FuncSymbol(int id, String token, int retype, int paramNum, int[] paramTypeList) {
        super(id, token);
        this.retype = retype;
        this.paramNum = paramNum;
        this.paramTypeList = paramTypeList;
    }
    
    public int getReType() {
        return retype;
    }

    public int getParamNum() {
        return paramNum;
    }

    public int[] getParamTypeList() {
        return paramTypeList;
    }
}

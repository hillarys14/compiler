package frontend.visitor;

public class VarSymbol extends Symbol {
    public int type; 		// 0 -> var, 1 -> array
    public int isCon;
    public int isStatic;

    public VarSymbol(int id, String token, int type, int isCon, int isStatic) {
        super(id, token);
        this.type = type;
        this.isCon = isCon;
        this.isStatic = isStatic;
    }

    public int getType() {
        return type;
    }

    public int getIsCon() {
        return isCon;
    }

    public int getIsStatic() {
        return isStatic;
    }

}

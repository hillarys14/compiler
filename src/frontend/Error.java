package frontend;

public class Error {
    private int lineNum;
    private char errorType;

    public Error(int lineNum, char errorType) {
        this.lineNum = lineNum;
        this.errorType = errorType;
    }

    public int getLineNum() {
        return lineNum;
    }

    public char getErrorType() {
        return errorType;
    }
}

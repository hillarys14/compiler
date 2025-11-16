package frontend.parser;

import frontend.Error;
import frontend.lexer.Token;
import frontend.lexer.TokenType;
import frontend.ast.ASTNode;
import frontend.ast.CompUnit;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Parser {

    private static List<Token> tokenList;
    private static int curPos = 0;
    private static List<Error> errorList;
    private static Token curToken;
    private CompUnit root;
    private boolean enableOutput;
    private final List<String> outputLines;

    public Parser(List<Token> tokenList, List<Error> errorList) {
        this.tokenList = tokenList;
        this.errorList = errorList;
        curToken = tokenList.isEmpty() ? null : tokenList.get(0);
        outputLines = new ArrayList<>();
    }

    public static void next() {
        curPos++;
        if (curPos < tokenList.size()) {
            curToken = tokenList.get(curPos);
        }
        else {
            curToken = null;
        }
    }

    public static Token getCurToken() {
        return curToken;
    }

    public static boolean match(TokenType type) {
        return curToken != null && curToken.getType() == type;
    }

    public static void addError(int lineNum, char errorType) {
        errorList.add(new Error(lineNum, errorType));
    }

    public boolean hasError() {
        return !errorList.isEmpty();
    }

    public CompUnit getRoot() {
        return root;
    }

    public void parse() throws IOException {
        root = new CompUnit();
        root.parse();
        WriteOutput();
    }

    public static Token Read(int pre) {
        return curPos+pre < tokenList.size() ? tokenList.get(curPos+pre) : new Token(null, null, null, 0);
    }

    public void setEnableOutput(boolean enable) {
        this.enableOutput = enable;
    }

    public void WriteOutput() throws IOException {
        if (enableOutput && !hasError()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("parser.txt"))) {
                postOrderTraverse(root);
                for (int i = 0; i < outputLines.size(); i++) {
                    writer.write(outputLines.get(i));
                    if (i < outputLines.size() - 1) {
                        writer.newLine();
                    }
                }
            }
        }

        if (enableOutput && hasError()) {
            errorList.sort(Comparator.comparingInt(Error::getLineNum));
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("error.txt"))) {
                for (int i = 0; i < errorList.size(); i++) {
                    Error error = errorList.get(i);
                    String output = error.getLineNum() + " " + error.getErrorType();
                    writer.write(output);
                    if (i < errorList.size() - 1) {
                        writer.newLine();
                    }
                }
            }
        }
    }

    private void postOrderTraverse(ASTNode node) {
        if (node == null) {
            return;
        }
        for (ASTNode child: node.getChildren()) {
            postOrderTraverse(child);
        }
        processNode(node);
    }

    private void processNode(ASTNode node) {
        String output;
        if (node instanceof TokenNode) {
            output = ((TokenNode) node).getTokenType() + " " + ((TokenNode) node).getTokenValue();
        } else {
            if (node.getNodeType() == NodeType.BlockItem || node.getNodeType() == NodeType.Decl || node.getNodeType() == NodeType.BType) {
                return;
            }
            else {
                output = "<" + node.getNodeType() + ">";
            }
        }
        outputLines.add(output);
    }

}

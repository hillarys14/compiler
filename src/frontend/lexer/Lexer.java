package frontend.lexer;

import frontend.Error;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private final String source;
    private int curPos;
    private int lineNum;
    private Integer number;
    private final List<Token> tokenList;
    private final List<Error> errorList;

    private boolean enableOutput = true;

    public Lexer(String filePath) throws IOException {
        this.source = new String(Files.readAllBytes(Paths.get(filePath)));
        this.curPos = 0;
        this.lineNum = 1;
        this.number = null;
        this.tokenList = new ArrayList<>();
        this.errorList = new ArrayList<>();
    }

    public void setOutput(boolean enableOutput) {
        this.enableOutput = enableOutput;
    }

    public void analyze() throws IOException {
        while (curPos < source.length()) {
            Token token = next();
            if (token != null && token.getType() != TokenType.NOTE) {
                tokenList.add(token);
            }
        }
        WriteOutput();
    }

    public Token next() {
        skipSpaces();

        if (curPos >= source.length()) {
            return null;
        }

        String tokenValue = "";
        TokenType tokenType = null;
        char c = source.charAt(curPos++);

        if (isNonDigit(c)) {   // words
            tokenValue += c;
            while (curPos < source.length() &&
                    (isNonDigit(source.charAt(curPos)) || Character.isDigit(source.charAt(curPos)))) {
                c = source.charAt(curPos++);
                tokenValue += c;
            }
            tokenType = TokenType.getTokenType(tokenValue);
        }
        else if (Character.isDigit(c)) {    // integer
            tokenValue += c;
            while (curPos < source.length() && Character.isDigit((source.charAt(curPos)))) {
                c = source.charAt(curPos++);
                tokenValue += c;
            }
            tokenType = TokenType.INTCON;
            number = Integer.valueOf(tokenValue);
            return new Token(tokenType, tokenValue, number, lineNum);
        }
        else if (c == '/') {
            tokenValue += c;
            if (curPos < source.length() && source.charAt(curPos) == '/') {
                curPos++;
                while (curPos < source.length() && source.charAt(curPos) != '\n') {
                    curPos++;
                }
                if (curPos < source.length() && source.charAt(curPos) == '\n') {
                    curPos++;
                    lineNum++;
                }
                return next();
            }
            else if (curPos < source.length() && source.charAt(curPos) == '*') {
                curPos++;
                while (curPos < source.length()) {
                    while (curPos < source.length() && source.charAt(curPos) != '*') {
                        curPos++;
                        if (curPos < source.length() && source.charAt(curPos) == '\n') {
                            curPos++;
                            lineNum++;
                        }
                    }
                    while (curPos < source.length() && source.charAt(curPos) == '*') {
                        curPos++;
                    }
                    if (curPos < source.length() && source.charAt(curPos) == '/') {
                        curPos++;
                        return next();
                    }
                }
            }
            else {
                tokenType = TokenType.DIV;
            }
        }
        else if (c == '"') {    // strcon
            tokenValue += c;
            while (curPos < source.length() && source.charAt(curPos) != '"') {
                tokenValue += source.charAt(curPos++);
            }
            if (source.charAt(curPos) == '"') {
                tokenValue += source.charAt(curPos++);
            }
            tokenType = TokenType.STRCON;
        }
        else if (c == '&') {
            tokenValue += c;
            if (curPos < source.length() && source.charAt(curPos) != '&') {
                errorList.add(new Error(lineNum, 'a'));
            } else if (curPos < source.length()){
                c = source.charAt(curPos++);
                tokenValue += c;
            }
            tokenType = TokenType.AND;
        }
        else if (c == '|') {
            tokenValue += c;
            if (curPos < source.length() && source.charAt(curPos) != '|') {
                errorList.add(new Error(lineNum, 'a'));
            } else if (curPos < source.length()) {
                c = source.charAt(curPos++);
                tokenValue += c;
            }
            tokenType = TokenType.OR;
        }
        else if (isSymbol(c)) {     // other symbols
            tokenValue += c;
            if (c == '<' || c == '>' || c == '!' || c == '=') {
                if (curPos < source.length() && source.charAt(curPos) == '=') {
                    c = source.charAt(curPos++);
                    tokenValue += c;
                }
            }
            tokenType = TokenType.getTokenType(tokenValue);
        }
        return new Token(tokenType, tokenValue, null, lineNum);
    }

    private void skipSpaces() {
        while (curPos < source.length() && Character.isWhitespace(source.charAt(curPos))) {
            if (source.charAt(curPos) == '\n') {
                lineNum++;
            }
            curPos++;
        }
    }

    private boolean isNonDigit(char c) {
        return c == '_' || Character.isLetter(c);
    }

    private boolean isSymbol(char c) {
        return !Character.isLetter(c) && !Character.isDigit(c);
    }

    private void WriteOutput() throws IOException {
        if (enableOutput && !tokenList.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("lexer.txt"))) {
                for (int i = 0; i < tokenList.size(); i++) {
                    Token token = tokenList.get(i);
                    String output = token.getType() + " " + token.getValue();
                    writer.write(output);
                    if (i < tokenList.size() - 1) {
                        writer.newLine();
                    }
                }
            }

            if (enableOutput && !errorList.isEmpty()) {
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
    }

    public List<Token> getTokenList() {
        return this.tokenList;
    }

    public List<Error> getErrorList() {
        return this.errorList;
    }

}
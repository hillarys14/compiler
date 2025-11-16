import frontend.lexer.Lexer;
import frontend.parser.Parser;
import frontend.visitor.Visitor;

import java.io.IOException;

public class Compiler {

    public static void main(String[] args) throws IOException {
        Lexer lexer = new Lexer("testfile.txt");
        lexer.setOutput(true);
        lexer.analyze();

        Parser parser = new Parser(lexer.getTokenList(), lexer.getErrorList());
        parser.setEnableOutput(true);
        parser.parse();

        Visitor visitor = new Visitor(parser.getRoot());
        visitor.setEnableOutput(true);
        visitor.visit();
    }
}
package frontend.ast;

import frontend.lexer.Token;
import frontend.lexer.TokenType;
import frontend.parser.NodeType;
import frontend.parser.Parser;

import java.util.ArrayList;
import java.util.List;

public abstract class ASTNode {

    protected NodeType nodeType;
    protected List<ASTNode> nodeList;

    public ASTNode(NodeType nodeType) {
        this.nodeType = nodeType;
        this.nodeList = new ArrayList<>();
    }

    public List<ASTNode> getChildren() {
        return nodeList;
    }

    public NodeType getNodeType() {
        return this.nodeType;
    }

    public void addNode(ASTNode node) {
        node.parse();
        this.nodeList.add(node);
    }

    public boolean match(TokenType type) {
        return Parser.match(type);
    }

    public void next() {
        Parser.next();
    }

    public void parse() {}

    public Token getCurrentToken() {
        return Parser.getCurToken();
    }

    public void addError(int lineNum, char errorType) {
        Parser.addError(lineNum, errorType);
    }

    public Token read(int pre) {
        return Parser.Read(pre);
    }

    public void visit() {}

}

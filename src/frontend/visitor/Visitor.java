package frontend.visitor;

import frontend.ast.CompUnit;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

public class Visitor {
    private static int currentScopeId;
    private static int nextTableId;
    private static Stack<SymbolTable> symbolTableStack;
    private static List<SymbolOutput> outputList;
    private CompUnit root;

    boolean enableOutput;

    public Visitor(CompUnit root) {
        this.currentScopeId = 1; // Global scope starts at 1
        this.nextTableId = 1;
        this.symbolTableStack = new Stack<>();
        this.outputList = new ArrayList<>();
        SymbolTable globalTable = new SymbolTable(nextTableId++, 0);
        symbolTableStack.push(globalTable);
        this.root = root;
    }

    public void visit() throws IOException {
        root.visit();
        printOutput();
    }

    public static void enterScope() {
        currentScopeId++;
        SymbolTable currentTable = symbolTableStack.peek();
        SymbolTable newTable = new SymbolTable(nextTableId++, currentTable.tableId);
        symbolTableStack.push(newTable);
    }

    public static void exitScope() {
        if (symbolTableStack.size() > 1) {
            symbolTableStack.pop();
            currentScopeId--;
        }
    }

    public int getCurrentScopeId() {
        return currentScopeId;
    }

    public static void addSymbol(String identifier, int type, int con, int isStatic) {
        SymbolTable currentTable = symbolTableStack.peek();
        int id = currentTable.directory.size() + 1;
        VarSymbol symbol = new VarSymbol(id, identifier, type, con, isStatic);

        currentTable.insertTable(identifier, symbol);

        SymbolType symbolType = symbol.getSymbolType();
        outputList.add(new SymbolOutput(nextTableId-1, identifier, symbolType));
    }

    public static void addSymbol(String identifier, int retype, int paramNum, int[]paramTypeList) {
        SymbolTable currentTable = symbolTableStack.peek();
        int id = currentTable.directory.size() + 1;
        FuncSymbol symbol = new FuncSymbol(id, identifier, retype, paramNum, paramTypeList);

        currentTable.insertTable(identifier, symbol);

        SymbolType symbolType = symbol.getSymbolType();
        outputList.add(new SymbolOutput(nextTableId-1, identifier, symbolType));
    }

    public void setEnableOutput(boolean enable) {
        this.enableOutput = enable;
    }

    public void printOutput() throws IOException {
        if (enableOutput) {
            outputList.sort(Comparator.comparingInt(SymbolOutput::getTableId));
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("symbol.txt"))) {
                for (int i = 0; i < outputList.size(); i++) {
                    SymbolOutput output = outputList.get(i);
                    writer.write(output.tableId + " " + output.token + " " + output.symbolType);
                    if (i < outputList.size() -1 ) {
                        writer.newLine();
                    }
                }
            }
        }
    }

    private static class SymbolOutput {
        int tableId;
        String token;
        SymbolType symbolType;

        SymbolOutput(int tableId, String token, SymbolType symbolType) {
            this.tableId = tableId;
            this.token = token;
            this.symbolType = symbolType;
        }

        public int getTableId() {
            return tableId;
        }
    }
}


package utils;
import utils.dictionary.InterfaceDict;
import utils.list.ListInterface;
import utils.stack.InterfaceMyStack;
import model.statement.*;
import model.values.*;

import java.io.BufferedReader;


public class PrgState {
    private InterfaceMyStack<Stmt> exeStack;
    private InterfaceDict<String, Value> symTable;
    private ListInterface<Value> Out;
    private InterfaceDict<StringValue, BufferedReader> fileTable;

    public PrgState(InterfaceMyStack<Stmt> stack, InterfaceDict<String,Value> dict, ListInterface<Value> out, Stmt orgPrg,
                    InterfaceDict<StringValue, BufferedReader> fileTable )
    {
        this.exeStack=stack;
        this.symTable=dict;
        this.Out=out;
        this.fileTable=fileTable;
        exeStack.push(orgPrg);
    }
    public InterfaceMyStack<Stmt> getExeStack()
    {
        return exeStack;
    }
    public InterfaceDict<String,Value> getSymTable()
    {
        return symTable;
    }
    public ListInterface<Value> getOut()
    {
        return Out;
    }
    public InterfaceDict<StringValue, BufferedReader> getFileTable() { return fileTable;}


    public void setExeStack(InterfaceMyStack<Stmt> stk)
    {
        this.exeStack=stk;
    }
    public void setSymTable(InterfaceDict<String, Value> dict)
    {
        this.symTable=dict;
    }
    public void setOut(ListInterface<Value> lst)
    {
        this.Out=lst;
    }
    public void setFileTable(InterfaceDict<StringValue, BufferedReader> ft){ this.fileTable=ft;}

    public String toStringBasic()
    {
        return "\nProgram State is: \n"+
                "Execution Stack: "+exeStack+
                "\nSymbol Table: "+symTable+
                "\nOutput: "+Out+"\n";
    }

    public String toString()
    {
        StringBuilder sb=new StringBuilder();
        sb.append("ExeStack: \n");
        var copyStack=exeStack.getAll();
        for(int i=copyStack.size()-1;i>=0;i--)
            sb.append(copyStack.get(i).toString()).append("\n");

        sb.append("\n");
        sb.append("SymTable: \n");
        var dictCopy=symTable.getAll();
        for (var entry : dictCopy.entrySet())
            sb.append(entry.getKey()).append("->").append(entry.getValue()).append("\n");

        sb.append("\n");
        sb.append("Out: \n");
        var outCopy=Out.getAll();
        for(int i=0;i<outCopy.size();i++)
            sb.append(outCopy.get(i).toString()).append("\n");

        sb.append("\n");
        sb.append("FileTable:\n");
        var fileCopy = fileTable.getAll();
        for (var entry : fileCopy.entrySet())
            sb.append("   ").append(entry.getKey()).append("\n");

        sb.append("--------------------------------------------------------------------------------------------------------------------------------------------");

        return sb.toString();
    }
}

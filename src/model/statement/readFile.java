package model.statement;

import exceptions.DictionaryException;
import exceptions.MyException;
import model.expression.Exp;
import model.type.IntType;
import model.type.StringType;
import model.values.Value;
import utils.PrgState;
import utils.dictionary.InterfaceDict;
import utils.stack.InterfaceMyStack;
import model.values.StringValue;
import model.values.IntValue;

import java.io.BufferedReader;
import java.io.IOException;

public class readFile implements Stmt{
    private Exp expr;
    private String varName;

    public readFile(Exp expr, String var)
    {
        this.expr=expr;
        this.varName=var;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException
    {
        //InterfaceMyStack<Stmt> stack=prg.getExeStack();
        InterfaceDict<String, Value> symTable=prg.getSymTable();
        InterfaceDict<StringValue, BufferedReader> fileTable=prg.getFileTable();
        if (!symTable.isDefined(varName))
            throw new MyException("Variable not declared!");
        Value val;
        val=symTable.getValueFromKey(varName);
        if (!val.getType().equals(new IntType()))
            throw new MyException("Associated value to variable is not int type!");

        Value expVal=expr.eval(symTable);
        if (!expVal.getType().equals(new StringType()))
            throw new MyException("Expression is not of type String!");

        StringValue filename=(StringValue) expVal;

        if (!fileTable.isDefined(filename))
        {
            throw new MyException("File not opened!");
        }
        BufferedReader br=fileTable.getValueFromKey(filename);

        try {
            String line=br.readLine();
            IntValue newVal;
            if (line==null)
                newVal=new IntValue(0);
            else
            {
                try {
                    newVal=new IntValue(Integer.parseInt(line));
                }catch(NumberFormatException e)
                {
                    throw new MyException("Invalid integer in file "+filename);
                }
            }
            symTable.updateDictionary(varName,newVal);
        }catch(IOException e)
        {
            throw new MyException("Error reading from file "+filename);
        }
        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new readFile(expr.deepCopy(), varName);
    }
    @Override
    public String toString()
    {
        return "readFile ("+expr+", "+varName+" )";
    }
}

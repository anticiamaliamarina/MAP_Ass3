package model.statement;

import exceptions.DictionaryException;
import exceptions.MyException;
import model.type.StringType;
import utils.PrgState;
import model.expression.*;
import utils.stack.InterfaceMyStack;
import model.values.*;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class openRFile implements Stmt{
    private Exp expr;

    public openRFile(Exp expr)
    {
        this.expr=expr;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException {
        InterfaceMyStack<Stmt> exeStack = prg.getExeStack();
        Value val;
        try {
            val = expr.eval(prg.getSymTable());
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        }

        if (!val.getType().equals(new StringType()))
            throw new MyException("Expr is not a string!");

        StringValue strVal = (StringValue) val;
        if (prg.getFileTable().isDefined(strVal)) {
            throw new DictionaryException("Value already defined!");
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(strVal.getVal()));
            prg.getFileTable().addToDictionary(strVal, br);
        } catch (FileNotFoundException e)
        {
            throw new MyException("File not found: "+e.getMessage());
        }

        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new openRFile(expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "openRFile ( "+ expr.toString()+" )";
    }
}

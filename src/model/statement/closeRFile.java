package model.statement;

import exceptions.DictionaryException;
import exceptions.MyException;
import model.type.StringType;
import utils.PrgState;
import model.expression.*;
import model.values.*;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.IOException;

public class closeRFile implements Stmt{
    Exp expr;

    public closeRFile(Exp expr)
    {
        this.expr=expr;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException
    {
        Value val;
        try {
            val=expr.eval(prg.getSymTable());
        }
        catch(MyException e)
        {
            throw new MyException(e.getMessage());
        }
        if (!val.getType().equals(new StringType()))
            throw new MyException("Expression is not a string!");

        StringValue stringValue=(StringValue) val;
        BufferedReader br;
        try {
            br=prg.getFileTable().getValueFromKey(stringValue);
        }
        catch(MyException e)
        {
            throw new MyException(e.getMessage());
        }
        if (br==null)
            throw new MyException("File "+stringValue.getVal()+" is not opened!");
        try {
            br.close();
        } catch (IOException e) {
            throw new MyException(e.getMessage());
        }
        prg.getFileTable().addToDictionary(stringValue,br);
        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new closeRFile(expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "closeRFile ( "+expr+" )";
    }

}

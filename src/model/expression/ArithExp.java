package model.expression;

import exceptions.ExpressionException;
import exceptions.MyException;
import model.type.IntType;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import model.values.*;

public class ArithExp implements Exp {

    public enum Operator {
        ADD("+"),
        SUBTRACT("-"),
        MULTIPLY("*"),
        DIVIDE("/");

        private final String symbol;
        Operator(String symbol)
        {
            this.symbol=symbol;
        }
        public String getSymbol()
        {
            return symbol;
        }
    }

    private Exp e1;
    private Exp e2;
    private Operator op;

    public ArithExp(Exp e1, Exp e2, Operator op) {
        this.e1 = e1;
        this.e2 = e2;
        this.op = op;
    }

    @Override
    public Value eval(InterfaceDict<String, Value> tbl) throws MyException, ExpressionException
    {
        Value v1, v2;
        v1 = e1.eval(tbl);
        if (v1.getType().equals(new IntType()))
        {
            v2 = e2.eval(tbl);
            if (v2.getType().equals(new IntType()))
            {
                IntValue i1 = (IntValue) v1;
                IntValue i2 = (IntValue) v2;
                int n1, n2;
                n1 = i1.getValue();
                n2 = i2.getValue();
                return switch(op)
                {
                    case ADD-> new IntValue(n1+n2);
                    case SUBTRACT -> new IntValue(n1-n2);
                    case MULTIPLY -> new IntValue(n1*n2);
                    case DIVIDE ->
                    {
                        if (n2==0)
                        {
                            throw new MyException("Division by zero!");
                        }
                        yield new IntValue(n1/n2);
                    }
                };
            } else
                throw new ExpressionException("Second operand is not an integer!");
        } else
            throw new ExpressionException("First operand is not an integer!");
    }

    @Override
    public Exp deepCopy()
    {
        return new ArithExp(e1.deepCopy(),e2.deepCopy(),op);
    }
    @Override
    public String toString()
    {
        return e1+op.getSymbol()+e2;
    }

}
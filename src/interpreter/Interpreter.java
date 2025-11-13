package interpreter;

import controller.Controller;
import model.statement.Stmt;
import model.values.StringValue;
import model.values.Value;
import repository.Repository;
import repository.RepositoryInterface;
import utils.PrgState;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.list.ListInterface;
import utils.list.MyList;
import utils.stack.InterfaceMyStack;
import utils.stack.MyStack;
import view.Examples;
import view.TextMenu;
import interpreter.commands.ExitCommand;
import interpreter.commands.RunExample;

import java.io.BufferedReader;

public class Interpreter {

    private static PrgState createPrgState(Stmt orgPrg)
    {
        InterfaceMyStack<Stmt> exeStack=new MyStack<>();
        InterfaceDict<String, Value> symTable=new MyDict<>();
        ListInterface<Value> output=new MyList<>();
        InterfaceDict<StringValue, BufferedReader> fileTable=new MyDict<>();

        return new PrgState(exeStack, symTable, output, orgPrg, fileTable);
    }


    private static Controller createController(Stmt orgPrg, String logFile)
    {
        PrgState prgState=createPrgState(orgPrg);
        RepositoryInterface repo=new Repository(prgState, logFile);
        return new Controller(repo);
    }

    static void main(String[] args)
    {
        Stmt ex1= Examples.example1();
        Controller ctrl1=createController(ex1, "src\\files\\log1.txt");

        Stmt ex2=Examples.example2();
        Controller ctrl2=createController(ex2, "src\\files\\log2.txt");

        Stmt ex3=Examples.example3();
        Controller ctrl3=createController(ex3, "src\\files\\log3.txt");

        Stmt ex4=Examples.example4();
        Controller ctrl4=createController(ex4, "src\\files\\log4.txt");

        Stmt ex5=Examples.example5();
        Controller ctrl5=createController(ex5, "src\\files\\log5.txt");

        TextMenu menu= new TextMenu();
        menu.addCommand(new ExitCommand("0", "Exit"));
        menu.addCommand(new RunExample("1", ex1.toString(), ctrl1));
        menu.addCommand(new RunExample("2", ex2.toString(), ctrl2));
        menu.addCommand(new RunExample("3", ex3.toString(), ctrl3));
        menu.addCommand(new RunExample("4", ex4.toString(), ctrl4));
        menu.addCommand(new RunExample("5", ex5.toString(), ctrl5));

        menu.show();
    }
}

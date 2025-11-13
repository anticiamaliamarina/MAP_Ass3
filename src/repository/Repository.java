package repository;

import exceptions.MyException;
import utils.PrgState;
import utils.list.ListInterface;
import utils.list.MyList;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Repository implements RepositoryInterface{
    private ListInterface<PrgState> prgStateList;
    private String logFilePath;

    public Repository(PrgState prg, String logFilePath)
    {
        this.prgStateList=new MyList<>();
        this.prgStateList.addItem(prg);
        this.logFilePath=logFilePath;
    }
    @Override
    public void addPrg(PrgState prg)
    {
        prgStateList.addItem(prg);
    }
    @Override
    public PrgState getCrrPrgState()
    {
        return prgStateList.getItemFromPos(0);
    }

    public void readLogFile()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Give the name of the file: ");
        this.logFilePath=sc.nextLine();
    }

    @Override
    public void logPrgStateExec() throws MyException
    {
        if(logFilePath==null)
            readLogFile();

        PrintWriter logFile;
        try {
            logFile=new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));
        }
        catch(IOException e) {
            throw new MyException( e.getMessage());
        }

        logFile.println(getCrrPrgState().toString());
        logFile.close();
    }
}

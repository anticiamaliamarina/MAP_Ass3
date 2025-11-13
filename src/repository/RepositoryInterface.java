package repository;

import exceptions.MyException;
import utils.PrgState;
import utils.list.ListInterface;


public interface RepositoryInterface {
    void addPrg(PrgState prg);
    PrgState getCrrPrgState();
    void logPrgStateExec() throws MyException;
}

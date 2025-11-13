package interpreter.commands;

import controller.Controller;
import exceptions.MyException;

public class RunExample extends Command{
    private Controller ctrl;

    public RunExample(String key, String desc, Controller ctrl)
    {
        super(key, desc);
        this.ctrl=ctrl;
    }
    @Override
    public void execute()
    {
        try {
            ctrl.allSteps();
        }
        catch(MyException e)
        {
            System.out.println(e.getMessage());
        }
    }
}

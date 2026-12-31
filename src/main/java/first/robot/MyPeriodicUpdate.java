package first.robot;

import java.util.ArrayList;

public interface MyPeriodicUpdate 
{
    public static final ArrayList<MyPeriodicUpdate> allPeriodicUpdates = new ArrayList<MyPeriodicUpdate>();

    default void register(MyPeriodicUpdate myPeriodicUpdate)
    {
        allPeriodicUpdates.add(myPeriodicUpdate);
    }

    public static void runPeriodic()
    {
        for(MyPeriodicUpdate myPeriodicUpdate : allPeriodicUpdates)
        {
            myPeriodicUpdate.periodic();
        }
    }

    public abstract void periodic();
}

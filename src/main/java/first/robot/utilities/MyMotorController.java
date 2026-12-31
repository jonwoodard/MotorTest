package first.robot.utilities;

import java.util.ArrayList;

import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.networktables.StringPublisher;

public interface MyMotorController
{
    public static final ArrayList<MyMotorController> allMotorControllers = new ArrayList<MyMotorController>();
    public static final NetworkTable networkTable = NetworkTableInstance.getDefault().getTable("MyTeamData");
    public static final StringPublisher motorSetupPublisher = networkTable.getStringTopic("Motors/Setup").publish();
    public static final StringPublisher motorFaultsPublisher = networkTable.getStringTopic("Motors/Faults").publish();

    default void registerMotor(MyMotorController myMotorController)
    {
        allMotorControllers.add(myMotorController);
    }

    public default void logAllStickyFaults()
    {
        for(MyMotorController myMotorController : allMotorControllers)
        {
            myMotorController.logStickyFaults();
        }
    }

    public abstract void logStickyFaults();
}

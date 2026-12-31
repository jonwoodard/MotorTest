package first.robot.commands;

import first.robot.RobotContainer;
import first.robot.mechanisms.Drivetrain;

public final class MyCommands
{
    private static Drivetrain drivetrain;

    private MyCommands()
    {}

    public static void create(RobotContainer robotContainer)
    {
        drivetrain = robotContainer.getDrivetrain();
        
    }

    // public static void reset()
    // {
    //     drivetrain = null;
    // }

}

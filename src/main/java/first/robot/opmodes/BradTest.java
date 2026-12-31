package first.robot.opmodes;

import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Utility;

import first.robot.Robot;
import first.robot.RobotContainer;

// @Utility (name="Brad Test")
public class BradTest implements OpMode
{
    private RobotContainer robotContainer;

    public BradTest(Robot robot)
    {
        robotContainer = robot.getRobotContainer();
        // robotContainer.resetRobotContainer();

        robotContainer
            .withFeeder()
            .withIntakeLauncher()
            .withBindings()
            ;
    }

    /**
     * Called on every robot period while the robot is disabled. 
     */
    @Override
    public void disabledPeriodic() 
    {}

    /**
     * Called once when the robot is enabled. 
     */
    @Override
    public void start() 
    {}

    /**
     * Called on every robot period while the robot is enabled. 
     */
    @Override
    public void periodic() 
    {}

    /**
     * Called when the robot is disabled (after previously being enabled). 
     */
    @Override
    public void end() 
    {}

    /**
     * Called when the opmode is de-selected / no additional methods will be called. 
     */
    @Override
    public void close() 
    {
        robotContainer.resetRobotContainer();
    }    
}

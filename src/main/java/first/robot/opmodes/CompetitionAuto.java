package first.robot.opmodes;

import static org.wpilib.units.Units.Seconds;

import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.opmode.OpMode;

import first.robot.Robot;
import first.robot.RobotContainer;
import first.robot.mechanisms.Drivetrain;

public class CompetitionAuto implements OpMode
{
    private final Scheduler scheduler = Scheduler.getDefault();
    private RobotContainer robotContainer = new RobotContainer();
    private Drivetrain drivetrain;

    public CompetitionAuto(Robot robot)
    {
        // robot.getRobotContainer()
        robotContainer
            .withDrivetrain();

        drivetrain = robotContainer.getDrivetrain();

        System.out.println("CompetitionAuto OpMode constructor completed");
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
    {
        scheduler.schedule(drivetrain.autoDrive());
    }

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
        // robotContainer.resetRobotContainer();
    }
}

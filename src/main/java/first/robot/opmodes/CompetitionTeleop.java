package first.robot.opmodes;

import org.wpilib.opmode.OpMode;

import first.robot.Robot;
import first.robot.RobotContainer;
import first.robot.commands.MyCommands;
import first.robot.controls.TriggerBindings;
import first.robot.mechanisms.Drivetrain;

public class CompetitionTeleop implements OpMode
{
    private RobotContainer robotContainer = new RobotContainer();
    private Drivetrain drivetrain;

    public CompetitionTeleop(Robot robot)
    {
        // robotContainer = robot.getRobotContainer();
        // robotContainer.resetRobotContainer();

        robotContainer
            .withDrivetrain();

        MyCommands.create(robotContainer);
        TriggerBindings.create(robotContainer);

        drivetrain = robotContainer.getDrivetrain();

        drivetrain.setDefaultCommand(drivetrain.arcadeDrive(TriggerBindings.getLeftYAxisSupplier(), TriggerBindings.getLeftXAxisSupplier()));

        System.out.println("Competition Teleop OpMode constructor completed");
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
        // robotContainer.resetRobotContainer();
    }
}

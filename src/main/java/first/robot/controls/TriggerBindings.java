package first.robot.controls;

import java.util.function.DoubleSupplier;

import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandXboxController;

import first.robot.RobotContainer;
import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Feeder;
import first.robot.mechanisms.IntakeLauncher;

public final class TriggerBindings
{
    private static CommandXboxController xbox = new CommandXboxController(0);
    private static DoubleSupplier leftYAxisSupplier = () -> -xbox.getLeftY();  // Up is positive
    private static DoubleSupplier leftXAxisSupplier = () -> -xbox.getLeftX();  // Left is positive

    private static Drivetrain drivetrain = null;
    private static Feeder feeder = null;
    private static IntakeLauncher intakeLauncher = null;

    private TriggerBindings()
    {}

    public static void create(RobotContainer robotContainer)
    {
        drivetrain = robotContainer.getDrivetrain();
        feeder = robotContainer.getFeeder();
        intakeLauncher = robotContainer.getIntakeLauncher();

        // configAxisSuppliers();
        configFeeder();
        configIntakeLauncher();
    }

    // public static void reset()
    // {
    //     drivetrain = null;
    //     feeder = null;
    //     intakeLauncher = null;
    // }

    // private static void configAxisSuppliers()
    // {
    //     leftYAxisSupplier = () -> -xbox.getLeftY();  // Up is positive
    //     leftXAxisSupplier = () -> -xbox.getLeftX();  // Left is positive
    // }

    public static DoubleSupplier getLeftYAxisSupplier()
    {
        return leftYAxisSupplier;
    }

    public static DoubleSupplier getLeftXAxisSupplier()
    {
        return leftXAxisSupplier;
    }

    private static void configFeeder()
    {
        Trigger aButtonTrigger = xbox.a();

        if(feeder != null)
        {
            aButtonTrigger
                .whileTrue(feeder.intake())
                .whileFalse(feeder.idle());
        }
    }

    private static void configIntakeLauncher()
    {
        Trigger bButtonTrigger = xbox.b();

        if(intakeLauncher != null)
        {
            bButtonTrigger
                .whileTrue(intakeLauncher.outtake())
                .whileFalse(intakeLauncher.idle());
        }
    }
}

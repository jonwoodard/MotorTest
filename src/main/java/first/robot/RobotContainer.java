package first.robot;

import first.robot.commands.MyCommands;
import first.robot.controls.TriggerBindings;
import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Feeder;
import first.robot.mechanisms.IntakeLauncher;

public class RobotContainer 
{
    private Drivetrain drivetrain = null;
    private IntakeLauncher intakeLauncher = null;
    private Feeder feeder = null;
    
    public RobotContainer()
    {}

    public void updateInputs()
    {
        if(drivetrain != null)
            drivetrain.periodic();
        if(intakeLauncher != null)
            intakeLauncher.periodic();
        if(feeder != null)
            feeder.periodic();
    }

    public RobotContainer withFullRobot()
    {
        withDrivetrain();
        withIntakeLauncher();
        withFeeder();
        // withBindings();

        MyCommands.create(this);
        TriggerBindings.create(this);

        return this;
    }

    public RobotContainer withDrivetrain()
    {
        if(drivetrain == null)
            drivetrain = new Drivetrain();
        return this;
    }

    public RobotContainer withIntakeLauncher()
    {
        if(intakeLauncher == null)
            intakeLauncher = new IntakeLauncher();
        return this;
    }

    public RobotContainer withFeeder()
    {
        if(feeder == null)
            feeder = new Feeder();
        return this;
    }

    // public RobotContainer withBindings()
    // {
    //     MyCommands.create(this);
    //     TriggerBindings.create(this);

    //     return this;
    // }

    // public void resetRobotContainer()
    // {
    //     drivetrain = null;
    //     intakeLauncher = null;
    //     feeder = null;

    //     // MyCommands.reset();
    //     // TriggerBindings.reset();

    //     System.gc();
    // }

    public Drivetrain getDrivetrain()
    {
        return drivetrain;
    }

    public IntakeLauncher getIntakeLauncher()
    {
        return intakeLauncher;
    }

    public Feeder getFeeder()
    {
        return feeder;
    }
}

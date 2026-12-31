// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.telemetry.Telemetry;

import first.robot.opmodes.CompetitionAuto;
import first.robot.opmodes.CompetitionTeleop;
import first.robot.opmodes.MyTeleop;

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends OpModeRobot 
{
    private final Scheduler scheduler = Scheduler.getDefault();
    // private final RobotContainer robotContainer = new RobotContainer();

    /**
     * This function is run when the robot is first started up and should be used for any
     * initialization code.
     */
    public Robot()
    {
        createOpModes();
    }

    // public RobotContainer getRobotContainer()
    // {
    //     return robotContainer;
    // }

    /**
     * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
     * that you want ran during disabled, autonomous, teleoperated and utility.
     *
     * <p>This runs after the mode specific periodic functions, but before Tunable integrated
     * updating.
     */
    @Override
    public void robotPeriodic()
    {
        // robotContainer.updateInputs();
        MyPeriodicUpdate.runPeriodic();
        scheduler.run();
    }

    /** This function is called exactly once when the DS first connects. */
    @Override
    public void driverStationConnected()
    {}

    /**
     * This function is called periodically anytime when no opmode is selected, including when the
     * Driver Station is disconnected.
     */
    @Override
    public void nonePeriodic()
    {}

    /**
     * This method is called once each time the robot enters Disabled mode.
     */
    @Override
    public void disabledStart()
    {
        System.out.println("Disabled Mode");
        Telemetry.log("Mode", "Disabled");
    }

    /** 
     * This method is called periodically during Disabled mode.
     */
    @Override
    public void disabledPeriodic()
    {}

    /** 
     * This method is called once each time the robot exits Disabled mode. 
     */
    @Override
    public void disabledEnd()
    {}
    
    /**
     * Called when the opmode is de-selected / no additional methods will be called. 
     */
    @Override
    public void close()
    {}

    /** This function is called once when the robot is first started up. */
    @Override
    public void simulationStart() 
    {}

    /** This function is called periodically whilst in simulation. */
    @Override
    public void simulationPeriodic() 
    {}

    private void createOpModes()
    {
        // AUTONOMOUS Modes
        addOpMode(RobotMode.AUTONOMOUS, "Competition Auto", () -> new CompetitionAuto(this));

        // TELEOPERATED Modes
        addOpMode(RobotMode.TELEOPERATED, "Competition Teleop", () -> new CompetitionTeleop(this));
        // addOpMode(RobotMode.TELEOPERATED, "MyTeleop", "JWOOD", () -> new MyTeleop(this));

        publishOpModes();
    }
}

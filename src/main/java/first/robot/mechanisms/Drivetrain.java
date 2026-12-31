/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.mechanisms;

import static first.robot.Constants.Drivetrain.*;
import static org.wpilib.units.Units.Seconds;

import java.util.function.DoubleSupplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.drive.DifferentialDrive;
import org.wpilib.framework.RobotBase;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import first.robot.MyPeriodicUpdate;
import first.robot.controls.TriggerBindings;

public class Drivetrain implements Mechanism, MyPeriodicUpdate
{
    private final TalonFX leftLeader = new TalonFX(LEFT_LEADER_MOTOR, DRIVETRAIN_CAN_BUS);
    // private final TalonFX leftFollower = new TalonFX(LEFT_FOLLOWER_MOTOR, DRIVETRAIN_CAN_BUS);
    private final TalonFX rightLeader = new TalonFX(RIGHT_LEADER_MOTOR, DRIVETRAIN_CAN_BUS);
    // private final TalonFX rightFollower = new TalonFX(RIGHT_FOLLOWER_MOTOR, DRIVETRAIN_CAN_BUS);

    private final DifferentialDrive differentialDrive =
        new DifferentialDrive(leftLeader::setThrottle, rightLeader::setThrottle);


    public Drivetrain() 
    {
        var leftConfig = new TalonFXConfiguration();
        leftConfig.MotorOutput.withInverted(InvertedValue.Clockwise_Positive);
        leftLeader.getConfigurator().apply(leftConfig);

        var rightConfig = new TalonFXConfiguration();
        rightConfig.MotorOutput.withInverted(InvertedValue.CounterClockwise_Positive);
        rightLeader.getConfigurator().apply(rightConfig);

        differentialDrive.setSafetyEnabled(false);

        // leftFollower.setControl(new Follower(leftLeaderID, MotorAlignmentValue.Aligned));
        // rightFollower.setControl(new Follower(rightLeaderID, MotorAlignmentValue.Aligned));

        // leftFollower.setControl(new Follower(LEFT_LEADER_MOTOR, MotorAlignmentValue.Aligned));
        // rightFollower.setControl(new Follower(RIGHT_LEADER_MOTOR, MotorAlignmentValue.Aligned));

        // setDefaultCommand(arcadeDrive(TriggerBindings.getLeftYAxisSupplier(), TriggerBindings.getLeftXAxisSupplier()));
    }

    public Command idle()
    {
        return run(coroutine -> {
            while (true) 
            {
                differentialDrive.arcadeDrive(0.0, 0.0);
                coroutine.yield();
            }
        })
        .named("Idle");
    }

    public Command arcadeDrive(DoubleSupplier forwardThrottle, DoubleSupplier rotationThrottle) 
    {
        return run(coroutine -> {
            while (true) 
            {
                differentialDrive.arcadeDrive(forwardThrottle.getAsDouble(), rotationThrottle.getAsDouble());
                coroutine.yield();
            }
        })
        .named("Drive");
    }

    public Command autoDrive()
    {
        return run((coroutine) -> {
            differentialDrive.arcadeDrive(0.5, 0.0);
            coroutine.wait(Seconds.of(3.0));
            differentialDrive.arcadeDrive(0.0, 0.0);
        })
        .named("Auto");
    }

    @Override 
    public void periodic() 
    {
        if (RobotBase.isSimulation()) 
        {
            
        }
    }
}

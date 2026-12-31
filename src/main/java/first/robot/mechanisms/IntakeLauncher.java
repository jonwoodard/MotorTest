/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.mechanisms;

import static first.robot.Constants.IntakeLauncher.INTAKE_LAUNCHER_CAN_BUS;
import static first.robot.Constants.IntakeLauncher.INTAKE_LAUNCHER_MOTOR;
import static org.wpilib.units.Units.Seconds;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.MyPeriodicUpdate;

public class IntakeLauncher implements Mechanism, MyPeriodicUpdate
{
    private final TalonFX motor = new TalonFX(INTAKE_LAUNCHER_MOTOR, INTAKE_LAUNCHER_CAN_BUS);
    
    public IntakeLauncher() 
    {
        // setDefaultCommand(idle());
    }

    public Command shoot() 
    {
        return run(coroutine -> {
            coroutine.wait(Seconds.of(2));
            while (true)
            {
                motor.setThrottle(0.9);
                coroutine.yield();
            }
        })
        .named("Shoot");
    }

    public Command intake() 
    {
        return run(coroutine -> {
            while (true) 
            {
                motor.setThrottle(0.8);
                coroutine.yield();
            }
        })
        .named("Intake");
    }

    public Command outtake() 
    {
        return run(coroutine -> {
            while (true) 
            {
                motor.setThrottle(-0.8);
                coroutine.yield();
            }
        })
        .named("Outtake");
    }

    public Command idle() 
    {
        return run(coroutine -> {
            while (true) 
            {
                motor.setThrottle(0.0);
                coroutine.yield();
            }
        })
        .named("Idle");
    }

    @Override 
    public void periodic() 
    {
    }
}

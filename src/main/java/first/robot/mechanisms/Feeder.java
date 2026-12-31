/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.mechanisms;

import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.MyPeriodicUpdate;

import static first.robot.Constants.Feeder.*;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

public class Feeder implements Mechanism, MyPeriodicUpdate
{
    private final TalonFX motor = new TalonFX(FEEDER_MOTOR, FEEDER_CAN_BUS);

    public Feeder() 
    {
        // setDefaultCommand(idle());
    }

    public Command feed() 
    {
        return run(coroutine -> {
            while (true) 
            {
                motor.setThrottle(0.75);
                coroutine.yield();
            }
        })
        .named("Feed");
    }

    public Command intake() 
    {
        return run(coroutine -> {
            while (true) 
            {
                motor.setThrottle(-1.0);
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
                motor.setThrottle(1.0);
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

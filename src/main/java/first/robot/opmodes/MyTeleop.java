/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmodes;

import first.robot.Robot;
import first.robot.RobotContainer;
import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Feeder;
import first.robot.mechanisms.IntakeLauncher;

import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.opmode.OpMode;

public class MyTeleop implements OpMode 
{
    // private final Robot robot;
    private final RobotContainer robotContainer = new RobotContainer();
    private final Drivetrain drivetrain;
    private final IntakeLauncher intakeLauncher;
    private final Feeder feeder;
    private final CommandXboxController xbox = new CommandXboxController(0);

    public MyTeleop(Robot robot)
    {
        robotContainer
            .withFullRobot();

        // robotContainer = robot.getRobotContainer();
        // this.robot = robot;

        // robot.drivetrain.setDefaultCommand(
        //     robot.drivetrain.arcadeDrive(() -> -xbox.getLeftY(), () -> xbox.getRightX()));

        // xbox.leftBumper().whileTrue(robot.intakeLauncher.intake()).whileTrue(robot.feeder.intake());

        // xbox.rightBumper().whileTrue(robot.intakeLauncher.shoot()).whileTrue(robot.feeder.feed());

        // xbox.a().whileTrue(robot.intakeLauncher.outtake()).whileTrue(robot.feeder.outtake());

        drivetrain = robotContainer.getDrivetrain();
        intakeLauncher = robotContainer.getIntakeLauncher();
        feeder = robotContainer.getFeeder();

        drivetrain.setDefaultCommand(
            drivetrain.arcadeDrive(() -> -xbox.getLeftY(), () -> xbox.getRightX()));

        xbox.leftBumper().whileTrue(intakeLauncher.intake()).whileTrue(feeder.intake());

        xbox.rightBumper().whileTrue(intakeLauncher.shoot()).whileTrue(feeder.feed());

        xbox.a().whileTrue(intakeLauncher.outtake()).whileTrue(feeder.outtake());
    }

    @Override
    public void periodic()
    {}
}

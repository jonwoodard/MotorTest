package first.robot.opmodes;

import org.wpilib.opmode.OpMode;

import first.robot.Robot;

public class CompetitionAuto implements OpMode
{
    public CompetitionAuto(Robot robot)
    {
        robot.getRobotContainer()
            .withFullRobot();
    }
}

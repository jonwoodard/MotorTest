package first.robot;

import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;

public final class Constants
{
    private Constants()
    {}

    private static final class CANBusPorts
    {
        public static final CANBus CAN_BUS_0 = new CANBus(CANPort.CAN_S0);
    }

    public static final class Drivetrain
    {
        public static final int LEFT_LEADER_MOTOR = 1;
        public static final int LEFT_FOLLOWER_MOTOR = 0;
        public static final int RIGHT_LEADER_MOTOR = 2;
        public static final int RIGHT_FOLLOWER_MOTOR = 0;
        public static final CANBus DRIVETRAIN_CAN_BUS = CANBusPorts.CAN_BUS_0;
    }
    
    public static final class Feeder
    {
        public static final int FEEDER_MOTOR = 1;
        public static final CANBus FEEDER_CAN_BUS = CANBusPorts.CAN_BUS_0;
    }

    public static final class IntakeLauncher
    {
        public static final int INTAKE_LAUNCHER_MOTOR = 2;
        public static final CANBus INTAKE_LAUNCHER_CAN_BUS = CANBusPorts.CAN_BUS_0;
    }
}

package first.robot.utilities;

import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public final class TalonFXHelper implements MyMotorController
{
    private TalonFX motor = null;
    private String motorName = "";
    private TalonFXConfiguration config = null;

    private final int SETUP_ATTEMPT_LIMIT = 5;
    private int setupErrorCount = 0;
    private int stickyFaultCount = 0;

    public TalonFXHelper(TalonFX talonFX, String name)
    {
        motor = talonFX;
        motorName = name;
        config = new TalonFXConfiguration();
        motor.getConfigurator().refresh(config);
        registerMotor(this);
    }

    private void apply(String message)
    {
        StatusCode errorCode = StatusCode.OK;
        int attemptCount = 0;
        String logMessage = "";
        
        do
        {
            errorCode = motor.getConfigurator().apply(config);

            if(message != null && !message.isEmpty())
            {
                logMessage = motorName + " : " + message + " " + errorCode;

                if(errorCode == StatusCode.OK)
                    System.out.println(">> >> " + logMessage);
                // else
                //     DriverStation.reportWarning(logMessage, true);

                motorSetupPublisher.set(logMessage);
            }

            attemptCount++;
        }
        while(errorCode != StatusCode.OK && attemptCount < SETUP_ATTEMPT_LIMIT);

        setupErrorCount += (attemptCount - 1);
    }

    public TalonFXHelper setupFactoryDefaults()
    {
        clearStickyFaults();
        config = new TalonFXConfiguration();

        apply("Factory Defaults");
        return this;
    }

    public TalonFXHelper clearStickyFaults()
    {
        motor.clearStickyFaults();
        stickyFaultCount = 0;
        return this;
    }

    public TalonFXHelper setupInverted(boolean isInverted)
    {
        if(isInverted)
            config.MotorOutput.withInverted(InvertedValue.CounterClockwise_Positive);
        else
            config.MotorOutput.withInverted(InvertedValue.Clockwise_Positive);

        apply("Set Inverted");
        return this;
    }

    public TalonFXHelper setupBrakeMode()
    {
        config.MotorOutput.withNeutralMode(NeutralModeValue.Brake);

        apply("Brake Mode");
        return this;
    }

    public TalonFXHelper setupCoastMode()
    {
        config.MotorOutput.withNeutralMode(NeutralModeValue.Coast);

        apply("Coast Mode");
        return this;
    }

    public TalonFXHelper setupForwardSoftLimit(double limit, boolean isEnabled)
    {
        config.SoftwareLimitSwitch.withForwardSoftLimitThreshold(limit);
        config.SoftwareLimitSwitch.withForwardSoftLimitEnable(isEnabled);

        apply("Forward Soft Limit");
        return this;
    }

    public TalonFXHelper setupReverseSoftLimit(double limit, boolean isEnabled)
    {
        config.SoftwareLimitSwitch.withReverseSoftLimitThreshold(limit);
        config.SoftwareLimitSwitch.withReverseSoftLimitEnable(isEnabled);

        apply("Reverse Soft Limit");
        return this;
    }

    // public final TalonFXHelp setupForwardHardLimitSwitch(boolean isEnabled, boolean isNormallyOpen)
    // {
    //     configFX.HardwareLimitSwitch.withForwardLimitSource(ForwardLimitSourceValue.LimitSwitchPin);

    //     if(isNormallyOpen)
    //         configFX.HardwareLimitSwitch.withForwardLimitType(ForwardLimitTypeValue.NormallyOpen);
    //     else
    //         configFX.HardwareLimitSwitch.withForwardLimitType(ForwardLimitTypeValue.NormallyClosed);

    //     configFX.HardwareLimitSwitch.ForwardLimitEnable = isEnabled;

    //     apply("Forward Hard Limit");
    //     return this;
    // }

    // public final TalonFXHelp setupReverseHardLimitSwitch(boolean isEnabled, boolean isNormallyOpen)
    // {
    //     configFX.HardwareLimitSwitch.withReverseLimitSource(ReverseLimitSourceValue.LimitSwitchPin);
        
    //     if(isNormallyOpen)
    //         configFX.HardwareLimitSwitch.withReverseLimitType(ReverseLimitTypeValue.NormallyOpen);
    //     else
    //         configFX.HardwareLimitSwitch.withReverseLimitType(ReverseLimitTypeValue.NormallyClosed);

    //     configFX.HardwareLimitSwitch.ReverseLimitEnable = isEnabled;

    //     apply("Forward Hard Limit");
    //     return this;
    // }

    /**
     * Follow the motor output of another Talon on the same CAN bus.
     * 
     * @param leaderMotorID The Device ID of the leader motor to follow.
     * @param isMotorAligned Do you want to spin the follower motor in the same direction as the leader motor? <br>
     * True = match the leader motor's direction, False = oppose the leader motor's direction
     */
    public TalonFXHelper setupFollower(int leaderMotorID, boolean isMotorAligned)
    {
        Follower followerConfig;

        if(isMotorAligned)
            followerConfig = new Follower(leaderMotorID, MotorAlignmentValue.Aligned);
        else
            followerConfig = new Follower(leaderMotorID, MotorAlignmentValue.Opposed);

        motor.setControl(followerConfig);
        return this;
    }

    public TalonFXHelper setupCurrentLimit(double currentLimit, double currentLowerLimit, double currentLowerTime)
    {
        config.CurrentLimits
            .withSupplyCurrentLimit(currentLimit)
            .withSupplyCurrentLowerLimit(currentLowerLimit)
            .withSupplyCurrentLowerTime(currentLowerTime)
            .withSupplyCurrentLimitEnable(true);

        apply("Current Limit");
        return this;
    }

    private void checkFault(StatusSignal<Boolean> statusSignal)
    {
        if(statusSignal.getValue())
        {
            motorFaultsPublisher.set(motorName + " : " + statusSignal.getName());
            stickyFaultCount++;
        }
    }

    @Override
    public void logStickyFaults()
    {
        if(setupErrorCount > 0)
            motorSetupPublisher.set(motorName + " : " + setupErrorCount + " setup errors");

        checkFault(motor.getStickyFault_BootDuringEnable());
        checkFault(motor.getStickyFault_BridgeBrownout());
        checkFault(motor.getStickyFault_DeviceTemp());
        checkFault(motor.getStickyFault_ForwardHardLimit());
        checkFault(motor.getStickyFault_ForwardSoftLimit());
        checkFault(motor.getStickyFault_FusedSensorOutOfSync());
        checkFault(motor.getStickyFault_Hardware());
        checkFault(motor.getStickyFault_MissingDifferentialFX());
        checkFault(motor.getStickyFault_MissingHardLimitRemote());
        checkFault(motor.getStickyFault_MissingSoftLimitRemote());
        checkFault(motor.getStickyFault_OverSupplyV());
        checkFault(motor.getStickyFault_ProcTemp());
        checkFault(motor.getStickyFault_RemoteSensorDataInvalid());
        checkFault(motor.getStickyFault_RemoteSensorPosOverflow());
        checkFault(motor.getStickyFault_RemoteSensorReset());
        checkFault(motor.getStickyFault_ReverseHardLimit());
        checkFault(motor.getStickyFault_ReverseSoftLimit());
        checkFault(motor.getStickyFault_StaticBrakeDisabled());
        checkFault(motor.getStickyFault_StatorCurrLimit());
        checkFault(motor.getStickyFault_SupplyCurrLimit());
        checkFault(motor.getStickyFault_Undervoltage());
        checkFault(motor.getStickyFault_UnlicensedFeatureInUse());
        checkFault(motor.getStickyFault_UnstableSupplyV());
        checkFault(motor.getStickyFault_UsingFusedCANcoderWhileUnlicensed());

        if(stickyFaultCount == 0)
            motorFaultsPublisher.set(motorName + " : No Sticky Faults");
    }
}

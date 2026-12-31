package first.robot.utilities;

import com.revrobotics.PersistMode;
import com.revrobotics.REVLibError;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public final class SparkMaxHelper implements MyMotorController
{
    private SparkMax motor = null;
    private SparkMaxConfig config = null;
    private String motorName = "";

    private final int SETUP_ATTEMPT_LIMIT = 5;
    private int setupErrorCount = 0;
    private int stickyFaultCount = 0;

    public SparkMaxHelper(SparkMax sparkMax, String name)
    {
        motor = sparkMax;
        motorName = name;
        config = new SparkMaxConfig();
        
        registerMotor(this);
    }

    private void apply(String message)
    {
        REVLibError errorCode = REVLibError.kOk;
        int attemptCount = 0;
        String logMessage = "";
        
        do
        {
            errorCode = motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

            if(message != null && !message.isEmpty())
            {
                logMessage = motorName + " : " + message + " " + errorCode;

                if(errorCode == REVLibError.kOk)
                    System.out.println(">> >> " + logMessage);
                // else
                //     DriverStation.reportWarning(logMessage, false);
                
                motorSetupPublisher.set(logMessage);
            }

            attemptCount++;
        }
        while(errorCode != REVLibError.kOk && attemptCount < SETUP_ATTEMPT_LIMIT);

        setupErrorCount += (attemptCount - 1);
    }

    public SparkMaxHelper setupFactoryDefaults()
    {
        clearStickyFaults();

        // Create a new Configuration, which contains factory defaults
        config = new SparkMaxConfig();

        apply("Factory Defaults");
        return this;
    }

    public SparkMaxHelper clearStickyFaults()
    {
        motor.clearFaults();
        stickyFaultCount = 0;

        return this;
    }

    public SparkMaxHelper setupInverted(boolean isInverted)
    {
        config.inverted(isInverted);

        apply("Inverted");
        return this;
    }

    public SparkMaxHelper setupBrakeMode()
    {
        config.idleMode(IdleMode.kBrake);

        apply("Brake Mode");
        return this;
    }
    
    public SparkMaxHelper setupCoastMode()
    {
        config.idleMode(IdleMode.kCoast);

        apply("Coast Mode");
        return this;
    }

    public SparkMaxHelper setupForwardSoftLimit(double limit, boolean isEnabled)
    {
        config.softLimit.forwardSoftLimit(limit);
        config.softLimit.forwardSoftLimitEnabled(isEnabled);

        apply("Forward Soft Limit");
        return this;
    }

    public SparkMaxHelper setupReverseSoftLimit(double limit, boolean isEnabled)
    {
        config.softLimit.reverseSoftLimit(limit);
        config.softLimit.reverseSoftLimitEnabled(isEnabled);

        apply("Reverse Soft Limit");
        return this;
    }

    public SparkMaxHelper setupCurrentLimit(double currentLimit)
    {
        config.smartCurrentLimit((int) currentLimit);
        
        apply("Current Limit");
        return this;
    }

    @Override 
    public void logStickyFaults()
    {}
}

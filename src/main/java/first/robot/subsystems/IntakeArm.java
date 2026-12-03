package first.robot.subsystems; //this is Sid's Code

import static org.wpilib.units.Units.RotationsPerSecond;
import static org.wpilib.units.Units.RotationsPerSecondPerSecond;
import static org.wpilib.units.Units.Second;

import org.wpilib.command2.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;

public class IntakeArm extends SubsystemBase{

    private final TalonFX intakeArm;

    private MotionMagicVoltage m_mmReq = new MotionMagicVoltage(0);

    public static TalonFXConfiguration intakeArmConfig;

    public IntakeArm() {
       
       intakeArm = new TalonFX(51, CANBus.systemcore(1));

        intakeArmConfig = new TalonFXConfiguration(); 


//   Do this configuaration later

        // Configuring the intakeArm

        intakeArmConfig.MotorOutput
        .withNeutralMode(NeutralModeValue.Coast)  // Change to Brake after testing
        .withInverted(InvertedValue.CounterClockwise_Positive);

        intakeArmConfig.Feedback    
        .withFeedbackSensorSource(FeedbackSensorSourceValue.RotorSensor)
        .withSensorToMechanismRatio(75)
        // .withFeedbackRotorOffset(-0.37)
        ;

        intakeArmConfig.CurrentLimits
        .withStatorCurrentLimitEnable(true)
        .withStatorCurrentLimit(40);

        intakeArmConfig.SoftwareLimitSwitch
        //TODO make limits
        .withForwardSoftLimitEnable(false)
        .withReverseSoftLimitEnable(false)
        .withForwardSoftLimitThreshold(3)
        .withReverseSoftLimitThreshold(0);
        
        intakeArmConfig.MotionMagic
        .withMotionMagicCruiseVelocity(RotationsPerSecond.of(1)) // 5 (mechanism) rotations per second cruise
        .withMotionMagicAcceleration(RotationsPerSecondPerSecond.of(40)) // Take approximately 0.5 seconds to reach max vel
        // Take approximately 0.1 seconds to reach max accel 
        .withMotionMagicJerk(RotationsPerSecondPerSecond.per(Second).of(100));

//TODO test the config

        Slot0Configs slot0 = intakeArmConfig.Slot0.withGravityType(GravityTypeValue.Arm_Cosine);
        slot0.kG = 0;
        slot0.kS = 0; // Add 0.25 V output to overcome static friction
        slot0.kV = 0; // A velocity target of 1 rps results in 0.12 V output 2.99
        slot0.kA = 0; // An acceleration of 1 rps/s requires 0.01 V output 0.09
        slot0.kP = 0; // A position error of 0.2 rotations results in 12 V output 80
        slot0.kI = 0; // No output for integrated error
        slot0.kD = 0; // A velocity error of 1 rps results in 0.5 V output

        // intakeArm.setPosition(0.355);


        StatusCode status = StatusCode.StatusCodeNotInitialized;
        for (int i = 0; i < 5; ++i) {
        status = intakeArm.getConfigurator().apply(intakeArmConfig);
        if (status.isOK()) break;
        }
        if (!status.isOK()) {
        System.out.println("Could not configure device. Error: " + status.toString());
        }
        
    } 

    public void ArmIntakePos() {
        intakeArm. setControl(m_mmReq.withPosition(.4).withSlot(0))
    }

    public void ArmStowedPos() {)
        intakeArm. setControl(m_mmReq.withPosition(.2).withSlot(0))
    }
}

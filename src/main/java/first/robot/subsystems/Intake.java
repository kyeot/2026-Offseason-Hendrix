package first.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import org.wpilib.command2.SubsystemBase;

import com.ctre.phoenix6.mechanisms.DifferentialMechanism.DisabledReasonValue;
import com.ctre.phoenix6.signals.Enable5VRailValue;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.LimitSwitchConfig.Type;

public class Intake extends SubsystemBase {
    private SparkMax m_IntakeMotor;
    private SparkLimitSwitch m_forwardlimitswitch;

    public Intake() {


        m_IntakeMotor = new SparkMax(1,50, SparkLowLevel.MotorType.kBrushless);
        m_forwardlimitswitch = m_IntakeMotor.getForwardLimitSwitch();

        SparkMaxConfig m_IntakeMotorConfig = new SparkMaxConfig();
        m_IntakeMotorConfig
        .smartCurrentLimit(40)
        .idleMode(IdleMode.kBrake)
        .inverted(false);
        
        m_IntakeMotorConfig.limitSwitch
        .forwardLimitSwitchType(Type.kNormallyOpen)
        .forwardLimitSwitchTriggerBehavior(null);
       

        m_IntakeMotor.configure(m_IntakeMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }


    
        public boolean noteCaptured() {
             return m_forwardlimitswitch.isPressed().get();
        }

        public void EjectNote() {
            m_IntakeMotor.setThrottle(-0.6);
        }

        public void IntakeNote() {
            m_IntakeMotor.setThrottle(0.5);
        }

        public void stopMotor() {
            m_IntakeMotor.setThrottle(0);
        }
        
        @Override
        public void simulationPeriodic() {
            // This method will be called once per scheduler run during simulation
        }
    }
package first.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import org.wpilib.command2.SubsystemBase;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class Intake extends SubsystemBase {
    private SparkMax m_IntakeMotor;
    private SparkLimitSwitch m_forwardlimitswitch;

    public Intake() {


        m_IntakeMotor = new SparkMax(1,50, SparkLowLevel.MotorType.kBrushless);
        m_forwardlimitswitch = m_IntakeMotor.getForwardLimitSwitch();

        SparkMaxConfig m_IntakeMotorConfig = new SparkMaxConfig();
        m_IntakeMotorConfig
        .smartCurrentLimit(40);
        .idleMode(IdleMode.kBrake);
        //TODO fix whatever this is -The order of the duck


    }
}
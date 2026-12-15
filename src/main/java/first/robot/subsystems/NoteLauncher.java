package first.robot.subsystems;

import org.wpilib.command2.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkBase.ResetMode;

public class NoteLauncher extends SubsystemBase{
    private SparkMax m_leadShooterMotor;
    private SparkMax m_followShooterMotor;

    public ShooterSubsystem() {
        m_leadShooterMotor = new SparkMax(Constants.ShooterConstants.m_leadShooterMotorID, com.ctre.phoenix6.sim.TalonFXSimState.MotorType.kBrushless);
        m_followShooterMotor = new SparkMax(Constants.ShooterConstants.followShooterMotorID, MotorType.kBrushless);}

        SparkMaxConfig m_leadShooterMotorConfig = new SparkMaxConfig();
        m_leadShooterMotorConfig
            .smartCurrentlimit(40)
            .inverted(true)
            .IdleMode(IdleMode.kBrake);
    }



}

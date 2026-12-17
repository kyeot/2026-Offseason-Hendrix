package first.robot.subsystems;

import org.wpilib.command2.SubsystemBase;
import first.robot.Constants;

import com.ctre.phoenix6.CANBus;
import com.revrobotics.spark.SparkMax;
// import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.ResetMode;
import com.revrobotics.PersistMode;

public class NoteLauncher extends SubsystemBase{
    private SparkMax m_leadShooterMotor;
    private SparkMax m_followShooterMotor;

    public NoteLauncher() {
        m_leadShooterMotor = new SparkMax(1, Constants.ShooterConstants.leadShooterMotorID, 
            MotorType.kBrushless);
        m_followShooterMotor = new SparkMax(1, 
            Constants.ShooterConstants.followShooterMotorID, MotorType.kBrushless);

        
        // Try SparkMaxConfig.Presets().REV_NEO;
        SparkMaxConfig leadShooterMotorConfig = new SparkMaxConfig();
        leadShooterMotorConfig
            .smartCurrentLimit(40)
            .inverted(true)
            .idleMode(IdleMode.kBrake);


        SparkMaxConfig followShooterMotorConfig = new SparkMaxConfig();
        followShooterMotorConfig
            .smartCurrentLimit(40)
            .idleMode(IdleMode.kBrake)
            .follow(m_leadShooterMotor, true);
        
        m_leadShooterMotor.configure(leadShooterMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        m_followShooterMotor.configure(followShooterMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

    }

public void shootNote() {
    m_leadShooterMotor.setThrottle(Constants.ShooterConstants.shootSpeed);
}

public void stopMotor() {
    m_leadShooterMotor.setThrottle(0);
}

@Override
public void periodic() {

}

@Override
public void simulationPeriodic () {

}
}

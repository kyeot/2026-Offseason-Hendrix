package first.robot;

// import edu.wpi.first.math.geometry.Rotation3d;
// import edu.wpi.first.math.geometry.Transform3d;
// import edu.wpi.first.math.geometry.Translation3d;

public final class Constants {   
    
    public static final class ArmConstants {

        // TODO: These values need to be assigned to the new CTRE motor

        // public static final int armMotorCanID = 51;
        // public static final double kSoftLimitForward = 67;
        // public static final double kSoftLimitReverse = 1;
        // public static final boolean kForward = true;
        // public static final boolean kReverse = true;
        // public static final boolean kArmInverted = false;
        // public static final int kCurrentLimit = 40;
        // public static final double kPositionFactor = 1 * 125; //absolute encoder converted for gear box ratio
        // public static final double zeroOffset = -3;

        /*configure closed loop control */

        // public static final double kP = .00008;
        // public static final double kI = .000001;
        // public static final double kD = 0;
        // public static final double kIz = 0;
        // public static final double kFF = .000156;
        // public static final double kMaxOutput = 1;
        // public static final double kMinOutput = -1;
        
        /**
     * Smart Motion coefficients are set on a SparkMaxPIDController object
     * 
     * - setSmartMotionMaxVelocity() will limit the velocity in RPM of
     * the pid controller in Smart Motion mode
     * - setSmartMotionMinOutputVelocity() will put a lower bound in
     * RPM of the pid controller in Smart Motion mode
     * - setSmartMotionMaxAccel() will limit the acceleration in RPM^2
     * of the pid controller in Smart Motion mode
     * - setSmartMotionAllowedClosedLoopError() will set the max allowed
     * error for the pid controller in Smart Motion mode
     */
        // public static final double maxVel = 5000; //rpm 3700
        // public static final double minVel = 0;
        // public static final double maxAcc = 5000; //rpm 4000
        // public static final int smartMotionSlot = 0;
        // public static final double allowedErr = 0.02;
        
        // /*arm positions */
        // public static final double intakePosition = 66; //63
        // public static final double ejectPosition = 2; // 5
        // public static final double clearJamPosition = 30;
    }

    public static final class IntakeConstants {
        public static final int intakeMotorCanID = 50;
        public static final boolean kForward = true;
        public static final boolean kReverse = true;
        public static final boolean kArmInverted = false;
        public static final int kCurrentLimit = 60;
        public static final double intakeSpeed = 0.5;
        public static final double ejectSpeed = -0.6;//-0.5
        public static final double intakeSpeedJam = 0.3;
        public static final double ejectSpeedJam = -0.7;

        }

    public static final class ShooterConstants {
        public static final int leadShooterMotorID = 53;
        public static final int followShooterMotorID = 52;
        public static final boolean kForward = true;
        public static final boolean kReverse = true;
        public static final int kCurrentLimit = 60;
        public static final double shootSpeed = 0.75;
        }
    
    
    
}
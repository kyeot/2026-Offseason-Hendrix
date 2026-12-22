package first.robot.commands;
import org.wpilib.system.Timer;
import org.wpilib.command2.Command;

import first.robot.subsystems.NoteLauncher;

public class ShootComand extends Command
{
    private final NoteLauncher noteLauncher;
    private Timer timer;
    

    public ShootComand(NoteLauncher noteLauncher) {
        this.noteLauncher = noteLauncher;
        addRequirements(noteLauncher);
        timer = new Timer();
    }
@Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() { 
    timer.start(); 
    noteLauncher.shootNote();
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    noteLauncher.stopMotor();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (timer.hasElapsed(1)) {
        noteLauncher.stopMotor();
        return true;
    }
    else {
        return false;
    }
  }

}

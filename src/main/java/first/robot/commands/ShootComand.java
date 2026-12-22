package first.robot.commands;

import org.wpilib.command2.Command;

import first.robot.subsystems.NoteLauncher;

public class ShootComand extends Command
{
    private final NoteLauncher noteLauncher;

    public ShootComand(NoteLauncher noteLauncher) {
        this.noteLauncher = noteLauncher;

    
    }
@Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    noteLauncher.shootNote();
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }

}

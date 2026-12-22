package first.robot.commands;

import org.wpilib.command2.Command;
import org.wpilib.system.Timer;
import first.robot.subsystems.Intake;


public class NoteEject extends Command {

  private final Intake intake;
  private Timer timer;

  public NoteEject(Intake intake) {
    this.intake = intake;
    timer = new Timer();
    addRequirements(intake);
  }

  @Override
  public void initialize() {
    timer.reset();
  }

  @Override
  public void execute() {
    intake.EjectNote();
  }

  @Override
  public void end(boolean interrupted) {
    intake.stopMotor();
  }

  @Override
  public boolean isFinished() {
    if(timer.hasElapsed(1)){
      intake.stopMotor();
      return true;
    }
    else{
      return false;
    }
  }
}

package first.robot.commands;

import org.wpilib.command2.Command;

import first.robot.subsystems.Intake;


public class IntakeNoteCommand extends Command {

  private final Intake intake;

  public IntakeNoteCommand(Intake intake) {
    this.intake = intake;
    addRequirements(intake);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    intake.IntakeNote();
  }

  @Override
  public void end(boolean interrupted) {
    intake.stopMotor();
  }

  @Override
  public boolean isFinished() {
    return intake.noteCaptured();
  }
}

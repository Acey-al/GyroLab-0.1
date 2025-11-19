package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveSubsystem;

public class DriveStraightWithGyro extends Command {

  private final DriveSubsystem drive;

  public DriveStraightWithGyro(DriveSubsystem subsystem) {
    this.drive = subsystem;
    addRequirements(subsystem);
  }

  @Override
  public void initialize() {
    drive.resetGyro();
  }

  @Override
  public void execute() {
    double error = -drive.getHeading();   // want to hold angle = 0
    double kP = 0.03;

    double correction = error * kP;

    drive.arcadeDrive(0.4, correction);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}

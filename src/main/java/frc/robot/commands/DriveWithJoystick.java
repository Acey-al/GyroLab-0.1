package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.wpilibj.XboxController;

public class DriveWithJoystick extends Command {

    private final DriveSubsystem drive;
    private final XboxController controller;

    public DriveWithJoystick(DriveSubsystem subsystem, XboxController xbox) {
        this.drive = subsystem;
        this.controller = xbox;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        double forward = -controller.getLeftY();
        double rotation = controller.getRightX();
        drive.arcadeDrive(forward, rotation);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}

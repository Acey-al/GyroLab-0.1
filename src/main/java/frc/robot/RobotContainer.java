// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot;

import frc.robot.subsystems.DriveSubsystem;
import frc.robot.commands.DriveWithJoystick;
import frc.robot.commands.DriveStraightWithGyro;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;

public class RobotContainer {

  private final DriveSubsystem drive = new DriveSubsystem();
  private final XboxController controller = new XboxController(0);

  public RobotContainer() {
    configureBindings();
    drive.setDefaultCommand(new DriveWithJoystick(drive, controller));
  }

  private void configureBindings() {
    new JoystickButton(controller, XboxController.Button.kA.value)
        .whileTrue(new DriveStraightWithGyro(drive));
  }
}


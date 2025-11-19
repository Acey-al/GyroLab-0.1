package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.commands.DriveWithJoystick;
import edu.wpi.first.wpilibj.xrp.XRPMotor;
import edu.wpi.first.wpilibj.xrp.XRPGyro;


public class DriveSubsystem extends SubsystemBase {
    private final XRPMotor leftMotor = new XRPMotor(0);
    private final XRPMotor rightMotor = new XRPMotor(1);
    private final XRPGyro gyro = new XRPGyro();

    public DriveSubsystem() {
        gyro.reset();
      }
      public void arcadeDrive(double forward, double rotation) {
        // Standard arcade drive math
        double left = forward + rotation;
        double right = forward - rotation;
    
        // Limit output to [-1,1]
        left = Math.max(-1, Math.min(1, left));
        right = Math.max(-1, Math.min(1, right));
    
        leftMotor.set(left);
        rightMotor.set(right);
      }
    
      public double getHeading() {
        return gyro.getAngleZ();
      }
    
      public void resetGyro() {
        gyro.reset();
      }
    
      @Override
      public void periodic() {}
    public void setDefaultCommand(DriveWithJoystick driveWithJoystick) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDefaultCommand'");
    }
    }


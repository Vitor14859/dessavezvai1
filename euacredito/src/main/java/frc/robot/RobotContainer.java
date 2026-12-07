  
package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Armcontrol;
import frc.robot.commands.Auto;
import frc.robot.commands.GarraControl;
import frc.robot.commands.locomo;
import frc.robot.subsystems.Arm;
import frc.robot.subsystems.Garra;
import frc.robot.subsystems.InfraVermelho;
import frc.robot.subsystems.drivetrain;
import frc.robot.subsystems.encoder;
import frc.robot.subsystems.fisheye;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;

public class RobotContainer {
  public static final Joystick  sim = new Joystick(OperatorConstants.sim);
  public static final drivetrain drivetrain = new drivetrain();
  public static final encoder encoder = new encoder();
  public static final InfraVermelho infravermelho = new InfraVermelho();
  public static final locomo locomo = new locomo(sim, drivetrain, infravermelho, encoder);
  public static final Arm arm = new Arm();
  public static final Armcontrol armcontrol = new Armcontrol(sim, arm);
  public static final Garra garra = new Garra();
  public static final GarraControl garracontrol= new GarraControl(garra, sim);
  public static final fisheye fisheye = new fisheye();

  public RobotContainer() {
    armcontrol.addRequirements(arm);
    arm.setDefaultCommand(armcontrol);
    locomo.addRequirements(drivetrain);
    drivetrain.setDefaultCommand(locomo);
    garracontrol.addRequirements(garra);
    garra.setDefaultCommand(garracontrol);
  } 
  
 public Command getAutonomousCommand() {
    return new Auto(drivetrain, locomo, encoder);
  }
}




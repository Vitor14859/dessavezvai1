package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.ResetMode;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.commands.Armcontrol;

public class Arm extends SubsystemBase{
    public final SparkMax armmotor = new SparkMax(Constants.MotoresConstants.motorangulo ,MotorType.kBrushless);
    public final RelativeEncoder armEncoder;
    double setpoint = 0; boolean manual = false;
    public final PIDController PID = new PIDController(
        Constants.Arm.KpArmPID, 
      Constants.Arm.KiArmPID, 
    Constants.Arm.KdArmPID
    );
    public Arm (){
        armEncoder = armmotor.getEncoder();
        PID.setTolerance(Constants.Arm.PIDtolerance);
        setpoint = armEncoder.getPosition();

        SparkMaxConfig arm = new SparkMaxConfig();
        arm.idleMode(IdleMode.kBrake);
        armmotor.configure(arm ,ResetMode.kResetSafeParameters ,PersistMode.kPersistParameters);

    }

    public void setvelarm(double vel){
   if (Math.abs(vel) > 0.001) {
        manual = true;
        armmotor.set(vel);
    } else if (manual) {
        manual = false;
        setpoint = armEncoder.getPosition();
        PID.reset();
    }
    }

    public double pegarposicao(){
        return armEncoder.getPosition();
    }
      @Override
  public void periodic() {
    if(!manual){
      double out = PID.calculate(armEncoder.getPosition(), setpoint);
      out = MathUtil.clamp(out, -0.5, 0.5);
      armmotor.set(out);
    }
    else if(Armcontrol.botaoD == true) {
      double Value = PID.calculate(armEncoder.getPosition(), Constants.Arm.objetivoPID);
     Value =  MathUtil.clamp(Value, -0.5, 0.5);
     armmotor.set(Value);
     }
    SmartDashboard.putNumber("encoder posição: ", pegarposicao());
    SmartDashboard.putNumber("taxa de erro pid: ", PID.getError());
    SmartDashboard.putNumber("setpoint", setpoint);
  }

  public void PIDfuncionar(){
  }
}

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.cscore.UsbCamera;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class fisheye extends SubsystemBase {
  private final UsbCamera camera;

  public fisheye() {
    camera = CameraServer.startAutomaticCapture("ELP", Constants.fisheye.cameraUSB);
    camera.setResolution(320, 240);
    camera.setFPS(10);
  }


  @Override
  public void periodic() {

  }
}

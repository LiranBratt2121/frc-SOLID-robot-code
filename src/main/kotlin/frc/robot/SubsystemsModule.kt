package frc.robot

import frc.robot.io.mock.*
import frc.robot.subsystems.climber.ClimberSubsystem
import frc.robot.subsystems.drivetrain.DrivetrainSubsystem
import frc.robot.subsystems.drivetrain.SwerveModule
import frc.robot.subsystems.feeder.FeederSubsystem
import frc.robot.subsystems.hood.HoodSubsystem
import frc.robot.subsystems.intake.IntakeSubsystem
import frc.robot.subsystems.shooter.ShooterSubsystem
import frc.robot.subsystems.vision.VisionSubsystem

class SubsystemsModule {
    val drivetrain = DrivetrainSubsystem(
        frontLeft = SwerveModule(MotorMock(), MotorMock(), AbsoluteEncoderMock()),
        frontRight = SwerveModule(MotorMock(), MotorMock(), AbsoluteEncoderMock()),
        backLeft = SwerveModule(MotorMock(), MotorMock(), AbsoluteEncoderMock()),
        backRight = SwerveModule(MotorMock(), MotorMock(), AbsoluteEncoderMock()),
        gyro = GyroMock()
    )

    val shooter = ShooterSubsystem(topMotor = MotorMock(), bottomMotor = MotorMock())
    val hood = HoodSubsystem(motor = MotorMock(), encoder = AbsoluteEncoderMock())
    val intake = IntakeSubsystem(rollerMotor = MotorMock(), piston = SolenoidMock())
    val feeder = FeederSubsystem(motor = MotorMock(), bottomSensor = BeamBreakMock(), topSensor = BeamBreakMock())
    val climber = ClimberSubsystem(motor = MotorMock(), topLimit = BeamBreakMock(), bottomLimit = BeamBreakMock())
    val vision = VisionSubsystem(camera = VisionCameraMock())
}

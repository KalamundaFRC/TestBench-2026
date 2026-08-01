package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Intake extends SubsystemBase {

    SparkMax intakeMotor;
    SparkMaxConfig config;
    RelativeEncoder encoder;

    public Intake(){
        // intakeMotorBack = new SparkMax(99, MotorType.kBrushless); 
        // intakeMotorFront = new SparkMax(99, MotorType.kBrushless);
        intakeMotor = new SparkMax(99, MotorType.kBrushless);
        encoder = intakeMotor.getEncoder();
        
    }

    public Command runIntakeRaw(){
        return runEnd(
            () -> {
                intakeMotor.set(0.8);
            }, () -> {
                intakeMotor.set(0);
            });
    }

    public Command runPivotRaw(){
        return runEnd(() -> {intakeMotor.set(0.5);}, () -> {intakeMotor.set(0);});
    }

}

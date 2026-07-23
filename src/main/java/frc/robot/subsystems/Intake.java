package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class Intake {

    SparkMax intakeMotor;

    public Intake(){
        intakeMotor = new SparkMax(99, MotorType.kBrushless);
        
    }

}

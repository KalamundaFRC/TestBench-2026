package frc.robot.subsystems;

import frc.robot.Constants;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

public class MichyTestBench extends SubsystemBase{

SparkMax firstCode;
SparkBaseConfig config;

    public MichyTestBench(){
firstCode = new SparkMax(Constants.TestBenchConstants.ID, MotorType.kBrushless);
    }
}
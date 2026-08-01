package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.revrobotics.RelativeEncoder;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Pivot extends SubsystemBase {
    WPI_TalonSRX frontMotor;
    WPI_TalonSRX backMotor;
    DutyCycleEncoder encoder;
    PIDController pivotController = new PIDController(0, 0, 0);


    public Pivot(){
        frontMotor = new WPI_TalonSRX(99);
        backMotor = new WPI_TalonSRX(99);
        encoder = new DutyCycleEncoder(99);

        backMotor.follow(frontMotor);
        backMotor.setInverted(true);

    }

    public Command setPosition(double position){
        return runEnd(
            () -> {
                double target = MathUtil.clamp(position, -100, 100);
                double result = MathUtil.clamp(pivotController.calculate(encoder.get(), target), -50, 50);
                frontMotor.set(result);
                
            },
            () -> {frontMotor.set(0);}
        );
    }

    
}

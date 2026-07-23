package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

public class Pivot {
    WPI_TalonSRX frontMotor;
    WPI_TalonSRX backMotor;

    public Pivot(){
        frontMotor = new WPI_TalonSRX(0);
        backMotor = new WPI_TalonSRX(0);
    }
    
}

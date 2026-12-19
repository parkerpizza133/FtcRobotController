package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="Servo test")
public class ServoTestTele extends LinearOpMode {
    private Servo servo;



    @Override
    public void runOpMode(){
        servo = hardwareMap.get(Servo.class,"servo");

        servo.setPosition(0);
        waitForStart();
        while(opModeIsActive()){
            if(gamepad1.x){
                servo.setPosition(1);
            }else{
                servo.setPosition(0);
            }
            telemetry.addData("servo position",servo.getPosition());
            telemetry.update();
        }


    }

}

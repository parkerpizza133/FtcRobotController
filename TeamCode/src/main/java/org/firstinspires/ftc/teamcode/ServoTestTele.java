package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

@TeleOp(name="Servo test")
public class ServoTestTele extends LinearOpMode {
    private Servo servo;
    private Limelight3A limelight;



    @Override
    public void runOpMode() throws InterruptedException{
        servo = hardwareMap.get(Servo.class,"servo");
        limelight= hardwareMap.get(Limelight3A.class,"limelight");

        telemetry.setMsTransmissionInterval(11);
        limelight.pipelineSwitch(4);
        limelight.start();

        servo.setPosition(0);
        waitForStart();
        while(opModeIsActive()){
            LLResult result=limelight.getLatestResult();
            if(result!=null){
                if(result.isValid()){
                    Pose3D botpose = result.getBotpose();
                    telemetry.addData("tx", result.getTx());
                    telemetry.addData("ty", result.getTy());
                    telemetry.addData("Bot position", botpose.toString());
                }
            }

            telemetry.addData("servo position",servo.getPosition());
            telemetry.update();
        }


    }

}

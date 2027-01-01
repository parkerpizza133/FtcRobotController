package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
public class LimeLightServoing extends LinearOpMode {
    private Limelight3A limelight;

    @Override
    public void runOpMode(){
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        telemetry.setMsTransmissionInterval(11);
        limelight.pipelineSwitch(4);
        limelight.setPollRateHz(100);
        limelight.start();

        waitForStart();
        while(opModeIsActive()) {
            LLResult result =limelight.getLatestResult();

            if (result != null && result.isValid()) {
                double Tx = result.getTx();
                double Ty = result.getTy();
                telemetry.addData("Tx", Tx);
                telemetry.addData("Ty", Ty);
                if (Tx < 0.1 && Tx > -0.1 && Ty < 0.1 && Ty > -0.1) {
                    telemetry.clearAll();
                    telemetry.addLine("Lined up!");
                } else {
                    telemetry.clearAll();
                    telemetry.addLine("Not lined up!");
                }
            }
            telemetry.update();
        }
    }
}

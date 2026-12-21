package org.firstinspires.ftc.teamcode;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;

@TeleOp
public class LimeLightTest extends LinearOpMode{
    private Limelight3A limelight;

    @Override
    public void runOpMode(){
        limelight= hardwareMap.get(Limelight3A.class,"limelight");

        telemetry.setMsTransmissionInterval(11);
        limelight.pipelineSwitch(4);
        limelight.setPollRateHz(100);
        limelight.start();

        waitForStart();
        while(opModeIsActive()){
            LLResult result=limelight.getLatestResult();
            if(result!=null) {
                if (result.isValid()) {
                    if (result != null && result.isValid()) {
                        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();

                        for (LLResultTypes.FiducialResult fiducial : fiducials) {
                            int tagId = fiducial.getFiducialId(); // Returns the integer ID of the AprilTag
                            telemetry.addData("Detected Tag ID", tagId);
                        }
                    }
                }
            }
            telemetry.update();
        }
    }
}

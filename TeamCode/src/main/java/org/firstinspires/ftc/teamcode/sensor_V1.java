
package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


@TeleOp(name = "Sensor: REV2mDistance", group = "Sensor")
@Disabled
public class sensor_V1 extends LinearOpMode {

    private DistanceSensor sensorDistance;
    private DcMotorEx IntakeElbow;
    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {
        // you can use this as a regular DistanceSensor.
        sensorDistance = hardwareMap.get(DistanceSensor.class, "sensor_distance");

        // you can also cast this to a Rev2mDistanceSensor if you want to use added
        // methods associated with the Rev2mDistanceSensor class.
        Rev2mDistanceSensor sensorTimeOfFlight = (Rev2mDistanceSensor) sensorDistance;

        waitForStart();
        while(opModeIsActive()) {
            // generic DistanceSensor methods.
            telemetry.addData("deviceName", sensorDistance.getDeviceName() );
            telemetry.addData("range", String.format("%.01f mm", sensorDistance.getDistance(DistanceUnit.MM)));
            telemetry.addData("range", String.format("%.01f cm", sensorDistance.getDistance(DistanceUnit.CM)));
            telemetry.addData("range", String.format("%.01f m", sensorDistance.getDistance(DistanceUnit.METER)));
            telemetry.addData("range", String.format("%.01f in", sensorDistance.getDistance(DistanceUnit.INCH)));

            // Rev2mDistanceSensor specific methods.
            telemetry.addData("ID", String.format("%x", sensorTimeOfFlight.getModelID()));
            telemetry.addData("did time out", Boolean.toString(sensorTimeOfFlight.didTimeoutOccur()));

            telemetry.update();

            IntakeElbow = hardwareMap.get(DcMotorEx.class, "IntakeElbow");

//            while(sensorDistance.getDistance(DistanceUnit.INCH)<3.6){
//             sleep(1000);
//             IntakeElbow.setPower(-1);

            if (sensorDistance.getDistance(DistanceUnit.INCH)<3.6) {
                runtime.reset();
                if (runtime.seconds() > 1) {
                    IntakeElbow.setPower(-1);
                }
            } else IntakeElbow.setPower(1);
            //



            }
        }
    }




//sensorDistance . getDistance (DistanceUnit.MM)
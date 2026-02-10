

package org.firstinspires.ftc.teamcode.tuning;
import com.acmerobotics.roadrunner.SleepAction;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantFunction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.ftccommon.internal.manualcontrol.parameters.SetMotorModeParameters;
import org.firstinspires.ftc.teamcode.MecanumDrive;
@Autonomous(name = "autoRR")
public class autoRR extends LinearOpMode {

        DcMotorEx shooter;
        Servo doorman;



    public class flyWheelon implements InstantFunction{
        double shooterSpeed;

        public flyWheelon(double shooterSpeed){
            this.shooterSpeed = shooterSpeed;
        }


        public void run(){

            shooter.setVelocity(shooterSpeed);
        }

    }

    public class doormanOpen implements InstantFunction{


        public void run(){
            doorman.setPosition(0.5);
        }

    }

    public class doormanClose implements InstantFunction{


        public void run(){
            doorman.setPosition(1);
        }

    }

    private final Object      runningNotifier = new Object();
    public void runOpMode() throws InterruptedException {

        telemetry.addLine("WORKING");
        shooter = hardwareMap.get(DcMotorEx.class,"shooter");
        doorman = hardwareMap.get(Servo.class, "doorman");
        shooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);

            Pose2d startPose = new Pose2d(new Vector2d(52, 53), Math.toRadians(45));
            MecanumDrive drive = new MecanumDrive(hardwareMap,startPose);



        while (!isStarted()) {
            synchronized (runningNotifier) {
                try {
                    runningNotifier.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

            Action path = drive.actionBuilder(startPose)


                    //.stopAndAdd(new flyWheelon(1000))

                    //.stopAndAdd(new doormanOpen())
                   // .stopAndAdd(new SleepAction(0.15))
                   // .stopAndAdd((new doormanClose()))
                   // .stopAndAdd(new SleepAction(1))

                    //.stopAndAdd(new doormanOpen())
                   // .stopAndAdd(new SleepAction(0.35))
                   // .stopAndAdd((new doormanClose()))
                   // .stopAndAdd(new SleepAction(1))

                    //.stopAndAdd(new doormanOpen())
                   // .stopAndAdd(new SleepAction(0.5))
                  //  .stopAndAdd((new doormanClose()))

                   // .stopAndAdd(new flyWheelon(0))

                    .setTangent(Math.toRadians(225))
                    .splineToLinearHeading(new Pose2d(46,23,Math.toRadians(270)), Math.toRadians(0))


                    .build();



            Actions.runBlocking(new SequentialAction(path));


            }

        }



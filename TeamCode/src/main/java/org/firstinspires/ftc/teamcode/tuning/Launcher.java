/*
package org.firstinspires.ftc.teamcode.tuning;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Launcher {



    private Servo doorMan;
    public DcMotorEx shooter;

    //double targetRPM = 0;     // actual shooter RPM target
    double Cannon_speed;

    boolean rumble;
    Gamepad controler;
    Telemetry telemetry;

    double real_speed;

    //  public static final double TICKS_PER_REV = 28;

    public Launcher(Gamepad gamepad2, Telemetry tel, HardwareMap hardwareMap) {



        controler = gamepad2;
        telemetry = tel;
        doorMan = hardwareMap.get(Servo.class, "doorMan");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");

        shooter.setVelocity(0);
        rumble = false;
        shooter.setDirection(DcMotorEx.Direction.REVERSE);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    }

    public void tick() {
        telemetry.addData("Cannon speed :", Cannon_speed);
        telemetry.addData("actual speed", shooter.getVelocity());
        real_speed = -shooter.getVelocity();


        if (controler.left_bumper) {
            doorMan.setPosition(0.5);
        } else {
            doorMan.setPosition(0);
        }
        if (controler.dpadRightWasPressed()) {
            Cannon_speed += -100;
        }
        if (controler.dpadLeftWasPressed()) {
            Cannon_speed += 100;
        }
        if (controler.dpadUpWasPressed()) {
            ((DcMotorEx) shooter).setVelocity(-Cannon_speed);
        }
        if (controler.dpadDownWasPressed()) {
            ((DcMotorEx) shooter).setVelocity(0);
        }

        if (Cannon_speed == real_speed){
            rumble = true;
        }else{
            rumble = false;
        }



        if (Math.abs(Cannon_speed - real_speed) <50 ){
            controler.rumble(100, 100,500);

        }


        telemetry.update();
    }


}



*/
package org.firstinspires.ftc.teamcode.tuning;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Launcher {

   // public CRServo spindex;

    private Servo doorMan;
    public DcMotorEx shooter;
    public double real_speed;

    //double targetRPM = 0;     // actual shooter RPM target
    public double Cannon_speed;

    double shooterSpeedChange;
    double previousSpeedA;

    boolean rumble;

    Gamepad controler;
    Telemetry telemetry;
    //  public static final double TICKS_PER_REV = 28;

    public Launcher(Gamepad gamepad2, Telemetry tel, HardwareMap hardwareMap) {



        controler = gamepad2;
        telemetry = tel;
      //  spindex = hardwareMap.get(CRServo.class, "spindex");
        doorMan = hardwareMap.get(Servo.class, "doorMan");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter.setVelocity(0);
        shooterSpeedChange = 100;
       // shooter.setDirection(DcMotorEx.Direction.REVERSE);

    }

    public void tick() {
        real_speed = shooter.getVelocity();
       telemetry.addData("Cannon speed :", Cannon_speed);
       telemetry.addData("actual speed", real_speed);



        if (controler.triangleWasPressed()) {
            shooterSpeedChange = 100;
           // Cannon_speed = Cannon_speed;
        }else if (controler.squareWasPressed()){
            shooterSpeedChange = 50;
           // Cannon_speed = Cannon_speed;
        }

      //  if(controler.x){
       //     spindex.setPower(1);
       // }



            if (controler.left_bumper) {
               doorMan.setPosition(0.5);
            } else {
                doorMan.setPosition(0);
            }
            if (controler.dpadRightWasPressed()) {
                Cannon_speed += -shooterSpeedChange;
            }
            if (controler.dpadLeftWasPressed()) {
                Cannon_speed += shooterSpeedChange;
            }
            if (controler.dpadUpWasPressed()) {
                ((DcMotorEx) shooter).setVelocity(-Cannon_speed);
            }
            if (controler.dpadDownWasPressed()) {
                ((DcMotorEx) shooter).setVelocity(0);
            }

        if (Math.abs(real_speed - Cannon_speed) < 30){
            controler.rumble(100, 100,50);
            controler.setLedColor(6,64,43, 100);


        }

        telemetry.update();
    }


}

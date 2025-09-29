package com.example.smarthome;

/**
 * Fan can be turned off by setting speed to 0. Valid speeds: 0 (off), 1, 2.
 */
public class Fan implements Appliance {
    private int speed = 0;
    private final String name;

    public Fan(String name) {
        this.name = name;
    }

    public void setSpeed(int speed) {
        if (speed < 0 || speed > 2) {
            throw new IllegalArgumentException("Speed must be 0,1 or 2");
        }
        this.speed = speed;
    }

    @Override
    public void turnOn() {
        setSpeed(1);
    }

    @Override
    public void turnOff() {
        // Turn off by reducing speed to zero
        setSpeed(0);
    }

    @Override
    public String getStatus() {
        return "Speed=" + speed;
    }

    @Override
    public String getName() {
        return name;
    }
}

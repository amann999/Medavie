package com.example.smarthome;

/**
 * Light can be turned off by toggling the switch to 'off'.
 */
public class Light implements Appliance {
    private boolean switchOn = false;
    private final String name;

    public Light(String name) {
        this.name = name;
    }

    public void toggleSwitch(boolean on) {
        this.switchOn = on;
    }

    @Override
    public void turnOn() {
        toggleSwitch(true);
    }

    @Override
    public void turnOff() {
        // Turn off by toggling the switch to off
        toggleSwitch(false);
    }

    @Override
    public String getStatus() {
        return switchOn ? "ON" : "OFF";
    }

    @Override
    public String getName() {
        return name;
    }
}

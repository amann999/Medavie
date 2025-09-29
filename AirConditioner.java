package com.example.smarthome;

/**
 * Air Conditioner can be turned off by setting thermostat mode to 'off'.
 */
public class AirConditioner implements Appliance {
    private String mode = "off"; // e.g., "cool", "heat", "off"
    private final String name;

    public AirConditioner(String name) {
        this.name = name;
    }

    public void setMode(String mode) {
        if (mode == null) throw new IllegalArgumentException("mode cannot be null");
        this.mode = mode.toLowerCase();
    }

    @Override
    public void turnOn() {
        setMode("cool");
    }

    @Override
    public void turnOff() {
        // Turn off by setting mode to 'off'
        setMode("off");
    }

    @Override
    public String getStatus() {
        return "Mode=" + mode;
    }

    @Override
    public String getName() {
        return name;
    }
}

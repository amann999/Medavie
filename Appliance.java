package com.example.smarthome;

/**
 * Generic appliance interface.
 */
public interface Appliance {
    void turnOn();
    void turnOff();
    String getStatus();
    String getName();
}

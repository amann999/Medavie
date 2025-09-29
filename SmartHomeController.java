package com.example.smarthome;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller that manages appliances.
 */
public class SmartHomeController {
    private final List<Appliance> appliances = new ArrayList<>();

    public void register(Appliance a) {
        appliances.add(a);
    }

    public void turnOffAll() {
        for (Appliance a : appliances) {
            a.turnOff();
        }
    }

    public String statusReport() {
        StringBuilder sb = new StringBuilder();
        for (Appliance a : appliances) {
            sb.append(a.getName()).append(" -> ").append(a.getStatus()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Perform yearly update action if provided date-time matches Jan 1 01:00 local time.
     * If match, turns off all devices and returns true; otherwise returns false.
     */
    public boolean performYearlyUpdate(LocalDateTime when) {
        if (when.getMonthValue() == 1 && when.getDayOfMonth() == 1
                && when.getHour() == 1 && when.getMinute() == 0) {
            turnOffAll();
            return true;
        }
        return false;
    }
}

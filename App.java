package com.example.smarthome;

import java.time.LocalDateTime;

/**
 * Simple CLI demo.
 */
public class App {
    public static void main(String[] args) {
        SmartHomeController controller = new SmartHomeController();

        Light livingRoomLight = new Light("LivingRoomLight");
        Fan hallFan = new Fan("HallFan");
        AirConditioner ac = new AirConditioner("MainAC");

        controller.register(livingRoomLight);
        controller.register(hallFan);
        controller.register(ac);

        // Turn all on initially
        livingRoomLight.turnOn();
        hallFan.setSpeed(2);
        ac.setMode("cool");

        System.out.println("Initial status:\n" + controller.statusReport());

        // If an argument is provided, treat it as ISO date-time to simulate the scheduled update.
        // Example: 2025-01-01T01:00
        LocalDateTime now = args.length > 0 ? LocalDateTime.parse(args[0]) : LocalDateTime.now();

        boolean updated = controller.performYearlyUpdate(now);
        if (updated) {
            System.out.println("Yearly update triggered at " + now + ". All appliances turned off.");
        } else {
            System.out.println("No yearly update at " + now + ".");
        }

        System.out.println("Final status:\n" + controller.statusReport());
    }
}

# Smart Home Appliance Control

Java Maven project that demonstrates controlling multiple smart home appliances (Light, Fan, Air Conditioner),
each with its own way of being turned off.

- Light: turned off by toggling switch to "off".
- Fan: turned off by setting speed to 0 (0 = off, 1, 2).
- Air Conditioner: turned off by setting thermostat mode to "off".

The system also performs an automatic yearly update on **January 1st at 01:00 local time**, during which it
turns off all devices.

## Build

Requires Java 17 and Maven.

```bash
mvn -v
mvn clean package
```

## Run

Run the demo main class:

```bash
mvn exec:java -Dexec.mainClass="com.example.smarthome.App"
```

Or build jar and run:

```bash
mvn package
java -cp target/smart-home-1.0-SNAPSHOT.jar com.example.smarthome.App
```

### Simulate yearly update

You can simulate the yearly update by passing an ISO date/time argument as the first program argument, for example:

```bash
# simulate Jan 1 01:00
java -cp target/smart-home-1.0-SNAPSHOT.jar com.example.smarthome.App 2025-01-01T01:00
```

This will cause the controller to check the provided time and perform the yearly update (turn off all devices) if it matches.

## Project structure

Standard Maven layout:
- `src/main/java` - application code
- `src/test/java` - a basic unit test for the yearly update behavior

## License

MIT

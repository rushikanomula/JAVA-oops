import java.util.ArrayList;

class Customer {
    private int customerId;
    private String customerName;
    private ArrayList<Home> homes = new ArrayList<>();

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    boolean registerHome(Home home) {
        return homes.add(home);
    }

    boolean removeHome(String homeName) {
        Home home = findHome(homeName);

        if (home != null) {
            homes.remove(home);
            return true;
        }

        return false;
    }

    Home findHome(String homeName) {
        for (Home home : homes) {
            if (home.getHomeName().equalsIgnoreCase(homeName)) {
                return home;
            }
        }

        return null;
    }

    void displayHomes() {
        System.out.println("Homes of " + customerName + ":");

        for (Home home : homes) {
            System.out.println(home.getHomeName());
        }
    }

    double calculateTotalPowerConsumption() {
        double total = 0;

        for (Home home : homes) {
            total += home.calculatePowerConsumption();
        }

        return total;
    }

    void emergencyShutdownAllDevices() {
        for (Home home : homes) {
            home.emergencyShutdown();
        }
    }
}


class Home {
    private String homeName;
    private ArrayList<Room> rooms = new ArrayList<>();

    Home(String homeName) {
        this.homeName = homeName;
    }

    String getHomeName() {
        return homeName;
    }

    boolean addRoom(Room room) {
        return rooms.add(room);
    }

    boolean removeRoom(String roomName) {
        Room room = findRoom(roomName);

        if (room != null) {
            rooms.remove(room);
            return true;
        }

        return false;
    }

    Room findRoom(String roomName) {
        for (Room room : rooms) {
            if (room.getRoomName().equalsIgnoreCase(roomName)) {
                return room;
            }
        }

        return null;
    }

    void displayRooms() {
        System.out.println("Rooms in " + homeName + ":");

        for (Room room : rooms) {
            System.out.println(room.getRoomName());
        }
    }

    boolean moveDevice(int deviceId, Room destinationRoom) {

        for (Room room : rooms) {

            SmartDevice device = room.findDevice(deviceId);

            if (device != null) {

                if (destinationRoom.findDevice(deviceId) != null) {
                    System.out.println(
                        "Device ID already exists in destination room."
                    );
                    return false;
                }

                boolean removed = room.removeDevice(deviceId);

                if (removed) {
                    destinationRoom.addDevice(device);

                    System.out.println(
                        device.getDeviceName()
                        + " moved from "
                        + room.getRoomName()
                        + " to "
                        + destinationRoom.getRoomName()
                    );

                    return true;
                }
            }
        }

        System.out.println("Device could not be found in the home.");
        return false;
    }

    boolean containsDeviceId(int deviceId) {

        for (Room room : rooms) {

            if (room.findDevice(deviceId) != null) {
                return true;
            }
        }

        return false;
    }

    double calculatePowerConsumption() {
        double total = 0;

        for (Room room : rooms) {
            total += room.calculatePowerConsumption();
        }

        return total;
    }

    void emergencyShutdown() {
        for (Room room : rooms) {
            room.emergencyShutdown();
        }
    }
}


class Room {
    private String roomName;
    private ArrayList<SmartDevice> devices = new ArrayList<>();

    Room(String roomName) {
        this.roomName = roomName;
    }

    String getRoomName() {
        return roomName;
    }

    boolean addDevice(SmartDevice device) {

        if (findDevice(device.getDeviceId()) != null) {
            System.out.println(
                "Device ID " + device.getDeviceId()
                + " already exists in " + roomName
            );

            return false;
        }

        return devices.add(device);
    }

    boolean removeDevice(int deviceId) {
        SmartDevice device = findDevice(deviceId);

        if (device != null) {
            devices.remove(device);
            return true;
        }

        return false;
    }

    SmartDevice findDevice(int deviceId) {

        for (SmartDevice device : devices) {

            if (device.getDeviceId() == deviceId) {
                return device;
            }
        }

        return null;
    }

    void displayDevices() {

        System.out.println(
            "\nDevices in " + roomName + ":"
        );

        if (devices.isEmpty()) {
            System.out.println("No devices installed.");
            return;
        }

        for (SmartDevice device : devices) {
            device.displayStatus();
        }
    }

    double calculatePowerConsumption() {

        double total = 0;

        for (SmartDevice device : devices) {

            if (device.isPowerOn()) {
                total += device.getPowerConsumption();
            }
        }

        return total;
    }

    void emergencyShutdown() {

        for (SmartDevice device : devices) {
            device.emergencyShutdown();
        }
    }
}


abstract class SmartDevice {

    private final int deviceId;
    private String deviceName;
    private boolean powerStatus;
    private double powerConsumption;

    SmartDevice(
        int deviceId,
        String deviceName,
        double powerConsumption
    ) {

        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.powerConsumption = powerConsumption;
        this.powerStatus = false;
    }

    int getDeviceId() {
        return deviceId;
    }

    String getDeviceName() {
        return deviceName;
    }

    void switchOn() {

        powerStatus = true;

        System.out.println(
            deviceName + " switched ON."
        );
    }

    void switchOff() {

        powerStatus = false;

        System.out.println(
            deviceName + " switched OFF."
        );
    }

    boolean isPowerOn() {
        return powerStatus;
    }

    double getPowerConsumption() {
        return powerConsumption;
    }

    void displayStatus() {

        System.out.println(
            "Device ID: " + deviceId
            + ", Name: " + deviceName
            + ", Power: "
            + (powerStatus ? "ON" : "OFF")
            + ", Consumption: "
            + powerConsumption + " W"
        );
    }

    public final void emergencyShutdown() {

        powerStatus = false;

        System.out.println(
            deviceName
            + " emergency shutdown completed."
        );
    }
}


class SmartLight extends SmartDevice {

    private int brightness;

    SmartLight(
        int deviceId,
        String deviceName,
        double powerConsumption
    ) {

        super(
            deviceId,
            deviceName,
            powerConsumption
        );

        brightness = 0;
    }

    void setBrightness(int percentage) {

        if (percentage >= 0 && percentage <= 100) {

            brightness = percentage;

        } else {

            System.out.println(
                "Brightness must be between 0 and 100."
            );
        }
    }

    void increaseBrightness() {

        if (brightness < 100) {

            brightness += 10;

            if (brightness > 100) {
                brightness = 100;
            }
        }
    }

    void decreaseBrightness() {

        if (brightness > 0) {

            brightness -= 10;

            if (brightness < 0) {
                brightness = 0;
            }
        }
    }

    @Override
    void displayStatus() {

        System.out.println(
            "Device ID: " + getDeviceId()
            + ", Name: " + getDeviceName()
            + ", Type: Smart Light"
            + ", Power: "
            + (isPowerOn() ? "ON" : "OFF")
            + ", Brightness: "
            + brightness + "%"
            + ", Consumption: "
            + getPowerConsumption() + " W"
        );
    }
}


class SmartAC extends SmartDevice {

    private double temperature;
    private String mode;

    SmartAC(
        int deviceId,
        String deviceName,
        double powerConsumption
    ) {

        super(
            deviceId,
            deviceName,
            powerConsumption
        );

        temperature = 24;
        mode = "Cool";
    }

    void setTemperature(double temperature) {

        if (temperature >= 16 && temperature <= 30) {

            this.temperature = temperature;

        } else {

            System.out.println(
                "Temperature must be between 16 and 30 C."
            );
        }
    }

    void increaseTemperature() {

        if (temperature < 30) {
            temperature++;
        }
    }

    void decreaseTemperature() {

        if (temperature > 16) {
            temperature--;
        }
    }

    void changeMode(String mode) {

        if (
            mode.equalsIgnoreCase("Cool")
            || mode.equalsIgnoreCase("Fan")
            || mode.equalsIgnoreCase("Dry")
        ) {

            this.mode = mode;

        } else {

            System.out.println(
                "Invalid AC mode."
            );
        }
    }

    @Override
    void displayStatus() {

        System.out.println(
            "Device ID: " + getDeviceId()
            + ", Name: " + getDeviceName()
            + ", Type: Smart AC"
            + ", Power: "
            + (isPowerOn() ? "ON" : "OFF")
            + ", Temperature: "
            + temperature + " C"
            + ", Mode: " + mode
            + ", Consumption: "
            + getPowerConsumption() + " W"
        );
    }
}


class SmartFan extends SmartDevice {

    private int speed;

    SmartFan(
        int deviceId,
        String deviceName,
        double powerConsumption
    ) {

        super(
            deviceId,
            deviceName,
            powerConsumption
        );

        speed = 0;
    }

    void setSpeed(int speed) {

        if (speed >= 0 && speed <= 5) {

            this.speed = speed;

        } else {

            System.out.println(
                "Fan speed must be between 0 and 5."
            );
        }
    }

    void increaseSpeed() {

        if (speed < 5) {
            speed++;
        }
    }

    void decreaseSpeed() {

        if (speed > 0) {
            speed--;
        }
    }

    @Override
    void displayStatus() {

        System.out.println(
            "Device ID: " + getDeviceId()
            + ", Name: " + getDeviceName()
            + ", Type: Smart Fan"
            + ", Power: "
            + (isPowerOn() ? "ON" : "OFF")
            + ", Speed: " + speed
            + ", Consumption: "
            + getPowerConsumption() + " W"
        );
    }
}


final class SecurityConfiguration {

    private String encryptionKey;
    private String adminPassword;

    SecurityConfiguration() {

        encryptionKey = "HOME_SYNC_KEY";
        adminPassword = "admin123";
    }

    void loadConfiguration() {

        System.out.println(
            "Security configuration loaded."
        );
    }

    void displayConfiguration() {

        System.out.println(
            "Security configuration is active."
        );
    }
}


public class SmartHome {

    public static void main(String[] args) {

        // 1. Create Rahul
        Customer rahul =
            new Customer(1, "Rahul");


        // 2. Register Green Villa
        Home greenVilla =
            new Home("Green Villa");

        rahul.registerHome(greenVilla);


        // 3. Add rooms
        Room livingRoom =
            new Room("Living Room");

        Room bedroom =
            new Room("Bedroom");

        Room kitchen =
            new Room("Kitchen");

        greenVilla.addRoom(livingRoom);
        greenVilla.addRoom(bedroom);
        greenVilla.addRoom(kitchen);


        // 4. Install devices

        SmartLight mainLight =
            new SmartLight(
                101,
                "Main Light",
                20
            );

        SmartAC livingAC =
            new SmartAC(
                102,
                "Living Room AC",
                1500
            );

        SmartFan ceilingFan =
            new SmartFan(
                103,
                "Ceiling Fan",
                75
            );

        SmartLight bedroomLight =
            new SmartLight(
                201,
                "Bedroom Light",
                20
            );

        SmartAC bedroomAC =
            new SmartAC(
                202,
                "Bedroom AC",
                1500
            );

        SmartLight kitchenLight =
            new SmartLight(
                301,
                "Kitchen Light",
                20
            );


        livingRoom.addDevice(mainLight);
        livingRoom.addDevice(livingAC);
        livingRoom.addDevice(ceilingFan);

        bedroom.addDevice(bedroomLight);
        bedroom.addDevice(bedroomAC);

        kitchen.addDevice(kitchenLight);


        // 5. Switch on Living Room light
        mainLight.switchOn();


        // 6. Set brightness to 70%
        mainLight.setBrightness(70);


        // 7. Switch on Living Room AC
        livingAC.switchOn();


        // 8. Set temperature to 22 C
        livingAC.setTemperature(22);


        // 9. Set AC mode to Cool
        livingAC.changeMode("Cool");


        // 10. Switch on Living Room fan
        ceilingFan.switchOn();


        // 11. Set fan speed to 3
        ceilingFan.setSpeed(3);


        // 12. Display all devices
        System.out.println(
            "\n========== LIVING ROOM =========="
        );

        livingRoom.displayDevices();


        // 13. Search for device ID 102
        System.out.println(
            "\n========== DEVICE SEARCH =========="
        );

        SmartDevice foundDevice =
            livingRoom.findDevice(102);

        if (foundDevice != null) {

            System.out.println(
                "Device found:"
            );

            foundDevice.displayStatus();

        } else {

            System.out.println(
                "Device could not be found."
            );
        }


        // 14. Calculate Living Room power
        System.out.println(
            "\n========== POWER CONSUMPTION =========="
        );

        double livingPower =
            livingRoom.calculatePowerConsumption();

        System.out.println(
            "Living Room Power Consumption: "
            + livingPower + " W"
        );


        // 15. Move Ceiling Fan
        System.out.println(
            "\n========== MOVING FAN =========="
        );

        greenVilla.moveDevice(
            103,
            bedroom
        );


        // 16. Display both rooms
        System.out.println(
            "\n========== LIVING ROOM AFTER MOVE =========="
        );

        livingRoom.displayDevices();


        System.out.println(
            "\n========== BEDROOM AFTER MOVE =========="
        );

        bedroom.displayDevices();


        // 17. Calculate complete home power
        System.out.println(
            "\n========== HOME POWER CONSUMPTION =========="
        );

        double homePower =
            greenVilla.calculatePowerConsumption();

        System.out.println(
            "Green Villa Total Power Consumption: "
            + homePower + " W"
        );


        // 18. Emergency shutdown
        System.out.println(
            "\n========== EMERGENCY SHUTDOWN =========="
        );

        greenVilla.emergencyShutdown();

        System.out.println(
            "Emergency shutdown completed."
        );


        // 19. Verify all devices are OFF
        System.out.println(
            "\n========== FINAL DEVICE STATUS =========="
        );

        livingRoom.displayDevices();

        bedroom.displayDevices();

        kitchen.displayDevices();
    }
}
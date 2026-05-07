package Day_4;

abstract class Device {
    protected boolean isOn;
    abstract void turnOn();
    abstract void turnOff();
    abstract void showStatus();
}
// Light Class
class Light extends Device {
    @Override
    void turnOn() {
        isOn = true;
        System.out.println("Light is ON");
    }

    @Override
    void turnOff() {
        isOn = false;
        System.out.println("Light is OFF");
    }

    @Override
    void showStatus() {
        if (isOn) {
            System.out.println("Light Status: ON");
        } else {
            System.out.println("Light Status: OFF");
        }
    }
}
// Fan Class
class Fan extends Device {
    private int speed;

    // Set fan speed
    void setSpeed(int speed) {
        this.speed = speed;
        System.out.println("Fan Speed set to " + speed);
    }

    @Override
    void turnOn() {
        isOn = true;
        System.out.println("Fan is ON");
    }

    @Override
    void turnOff() {
        isOn = false;
        System.out.println("Fan is OFF");
    }

    @Override
    void showStatus() {
        if (isOn) {
            System.out.println("Fan Status: ON");
            System.out.println("Fan Speed: " + speed);
        } else {
            System.out.println("Fan Status: OFF");
        }
    }
}

// AC Class
class AC extends Device {
    private int temperature;

    void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("AC Temperature set to " + temperature + "°C");
    }

    @Override
    void turnOn() {
        isOn = true;
        System.out.println("AC is ON");
    }

    @Override
    void turnOff() {
        isOn = false;
        System.out.println("AC is OFF");
    }

    @Override
    void showStatus() {
        if (isOn) {
            System.out.println("AC Status: ON");
            System.out.println("Temperature: " + temperature + "°C");
        } else {
            System.out.println("AC Status: OFF");
        }
    }
}

// Main Class
public class SmartHomeController {

    public static void main(String[] args) {

        // Light Object
        Light light = new Light();
        light.turnOn();
        light.showStatus();
        light.turnOff();

        System.out.println();

        // Fan Object
        Fan fan = new Fan();
        fan.setSpeed(3);
        fan.turnOn();
        fan.showStatus();
        fan.turnOff();

        System.out.println();

        // AC Object
        AC ac = new AC();
        ac.setTemperature(24);
        ac.turnOn();
        ac.showStatus();
        ac.turnOff();
    }
}
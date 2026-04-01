interface Switchable {
    void turnOn();
}

interface TemperatureControllable {
    void adjustTemperature(int t);
}

class HomeAutomation {
    public void activateDevice(Switchable device) {
        device.turnOn();
    }
}

class Light implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("Light On");
    }
}

class AirConditioner implements Switchable, TemperatureControllable {
    @Override
    public void turnOn() {
        System.out.println("AC On");
    }

    @Override
    public void adjustTemperature(int t) {
        System.out.println("Temp set to " + t);
    }
}
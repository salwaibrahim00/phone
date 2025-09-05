package phone;

public class Phone {
    private int batteryLevel;
    private boolean isOn;
    private String number;

    // Constructor
    public Phone(int batteryLevel, boolean isOn, String number) {
        this.batteryLevel = batteryLevel;
        this.isOn = isOn;
        this.number = number;
    }

    // Getter for battery level
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Setter for battery level
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
        if (batteryLevel <= 20) {
            System.out.println("Battery is low. Need charging!");
        } else {
            System.out.println("Battery level is good.");
        }
    }

    // Getter for isOn
    public boolean isOn() {
        return isOn;
    }

    // Setter for isOn
    public void setOn(boolean isOn) {
        this.isOn = isOn;
        if (isOn) {
            System.out.println("The phone is ON.");
        } else {
            System.out.println("The phone is OFF.");
        }
    }

    // Getter for number
    public String getNumber() {
        return number;
    }

    // Setter for number
    public void setNumber(String number) {
        this.number = number;
        System.out.println("Phone number changed to: " + this.number);
    }
}

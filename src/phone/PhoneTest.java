package phone;

public class PhoneTest {

    public static void main(String[] args) {
        // Create a Phone object
        Phone myPhone = new Phone(10, true, "55252-727");

        // Change the phone number
        myPhone.setNumber("6363636");

        // Set and check battery level
        myPhone.setBatteryLevel(20);
        System.out.println("Current battery level: " + myPhone.getBatteryLevel());

        // Check if the phone is on
        System.out.println("Is the phone on? " + myPhone.isOn());

        // Turn off the phone
        myPhone.setOn(false);
    }
}

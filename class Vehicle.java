class Vehicle {
String brand = &quot;Generic Brand&quot;;
int speed = 60;
void displayInfo() {
System.out.println(&quot;Brand: &quot; + brand);
System.out.println(&quot;Speed: &quot; + speed + &quot; km/h&quot;);
}
void honk() {
System.out.println(&quot;Vehicle is honking!&quot;);
}
}
class Scooter extends Vehicle {
    boolean hasStorageBox = true;

    void showScooterFeatures() {
        System.out.println(&quot;Has storage box: &quot; + hasStorageBox);
    }
}
public class InheritanceDemo {
    public static void main(String[] args) {
        Scooter myScooter = new Scooter();
        myScooter.displayInfo();     // from Vehicle
        myScooter.honk();            // from Vehicle

        myScooter.showScooterFeatures();
    }
}
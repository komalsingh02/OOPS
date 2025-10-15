// Access Members of a Class
// object to access the field and method of the clas
public class Vehicle {
 // field of class
    int gear=5;
    int speed=90;
    String material;
 // method of class
    void Brake() {
        System.out.println("Vehicle Brake");
    }
    public static void main(String[] args)
    {
        // create object
        Vehicle cycle=new Vehicle();
        // access field and method
        System.out.println("Gear: " + cycle.gear);
        System.out.println("Speed: " + cycle.speed);
        cycle.Brake();
    }
}


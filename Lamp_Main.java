public class Lamp_Main{
    public static void main(String[] args) {
        Lamp led=new Lamp();
        Lamp halogen=new Lamp();
        System.out.println("led is on");
        led.turnOn();
        System.out.println("halogen is off");
        halogen.turnoff();
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //        Test cases for Client A
        //        testing vehicles
        Client clientA = new Client("meow");
        clientA.createVehicle(1,"tesla","tesla 100","Personal","Active");
        clientA.createVehicle(2,"mesla","mesla 100","Rental","Decommissioned");
        System.out.println(clientA.getVehicle(2));
        clientA.removeVehicle(2);
        clientA.showVehicles();

    //        Test cases for updating telemetry - it is supposed to be automated by nature
        clientA.getVehicle(1).updateTelemetry();
        clientA.getTelemetry();
    }
}
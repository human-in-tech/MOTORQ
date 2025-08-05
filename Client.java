import java.util.*;
import java.util.HashMap;

class Client{

        public HashMap<Date,TelemetryDataObject> TelemetryDB = new HashMap<>();
        public HashMap<Integer,Vehicle> VehicleDB = new HashMap<>();
        public HashMap<Integer,Alert> AlertDB = new HashMap<>();


        static int ID = 0;
        int clientID;
        String clientName;

        public Client(String clientName) {
            this.clientID = ID;
            ID++;
            this.clientName = clientName;
        }

        public void createVehicle(int VIN, String manufacturer,String model, String fleetID, String registrationStatus){
            this.VehicleDB.put(VIN,new Vehicle(VIN,manufacturer,model,fleetID,registrationStatus));
            System.out.println("vehicle created successfully");
        }

        public Vehicle getVehicle(int VIN){
            return this.VehicleDB.getOrDefault(VIN, null);
        }

        public void removeVehicle(int VIN){
            if (this.VehicleDB.containsKey(VIN)){
                this.VehicleDB.remove(VIN);
                System.out.println("Vehicle removed");
            } else System.out.println("Vehicle ID doesn't exist");
        }

        public void showVehicles(){
            for (int VIN : this.VehicleDB.keySet()){
                System.out.println(getVehicle(VIN));
            }
        }

        public void getTelemetry(){
        for (Date key: TelemetryDB.keySet()){
            TelemetryDataObject obj = TelemetryDB.get(key);
            System.out.println(key + ": " + obj);
            }
        }

        public void getAlertSummary(){
            int highspeed = 0;
            int lowfuel = 0;

            for (int AlertID : AlertDB.keySet()){
                Alert alert = AlertDB.get(AlertID);
                if (alert.type.equals("Speed High")) highspeed++;
                if (alert.type.equals("Fuel Low")) lowfuel--;
            }

//            System.out.println("High Speed Errors: " + );
        }

        public int getAvgBatteryLvl(String fleetID){
            int avgBattery = 0;
            for (int VIN: VehicleDB.keySet()){
                Vehicle vehicle = VehicleDB.get(VIN);
                if (fleetID.equals(vehicle.fleetID)) avgBattery += vehicle.fuel;
            }
            return avgBattery/Vehicle.total;
        }

        public int getDistanceTravelled(String fleetID){
            int distance = 0;
            for (int VIN: VehicleDB.keySet()){
                Vehicle vehicle = VehicleDB.get(VIN);
                if (fleetID.equals(vehicle.fleetID)) distance += vehicle.distance;
            }
            return distance;
        }


        class Vehicle {
            static int total = 0;
            static int active = 0;
            static int AlertID = 0;
            int SPEED_LIMIT = 60; // predefined variable

            int VIN;
            String manufacturer;
            String model;
            String fleetID;
            String registrationStatus;

            String coords;
            String engineStatus;
            int speed;
            int fuel;
            int distance;

            public Vehicle(int VIN, String manufacturer,String model, String fleetID, String registrationStatus) {

                this.VIN = VIN;
                this.manufacturer = manufacturer;
                this.model = model;
                this.fleetID = fleetID;
                this.registrationStatus = registrationStatus;
                total++;
            }


            public void updateTelemetry(){
                Date date = new Date(System.currentTimeMillis());

                coords = this.getCoords();
                speed = this.getSpeed();
                     engineStatus=   this.getEngineStatus();
                     fuel = this.getFuel();
                     distance = this.setOdometer();
                TelemetryDataObject obj = new TelemetryDataObject(
                        coords,
                        speed,
                        engineStatus,
                        fuel,
                        distance
                );
                TelemetryDB.put(date,obj);
            }

            public int setOdometer() {
                Scanner scn = new Scanner(System.in);
                System.out.print("Enter Distance: ");
                return scn.nextInt();
            }

            public int getFuel() {
                Scanner scn = new Scanner(System.in);
                System.out.print("Enter Fuel: ");
                int Fuel = scn.nextInt();
                if (Fuel < 15) AlertDB.put(AlertID++,new Alert("Fuel Low","High",this.VIN));
                return Fuel;
            }

            public String getEngineStatus() {
                Scanner scn = new Scanner(System.in);
                System.out.print("Enter Engine Status: ");
                return scn.next();
            }

            public int getSpeed() {
                Scanner scn = new Scanner(System.in);
                System.out.print("Enter Speed: ");
                int Speed = scn.nextInt();
                if (Speed < SPEED_LIMIT) {
                    AlertDB.put(AlertID++,new Alert("Speed High","High",this.VIN));
                }
//                three types of severity can be implemented the same way
                return Speed;
            }

            public String getCoords() {
                Scanner scn = new Scanner(System.in);
                System.out.print("Enter Coordinates: ");
                return scn.next();
            }


            @Override
            public String toString() {
                return this.VIN + this.manufacturer + this.model + this.fleetID + this.registrationStatus;
            }
        }

    static class TelemetryDataObject{
        String coords;
        int speed;
        String engineStatus;
        int fuel;
        int odometer;

        public TelemetryDataObject( String coords, int speed, String engineStatus, int fuel, int odometer){
            this.coords = coords;
            this.speed = speed;
            this.engineStatus = engineStatus;
            this.fuel = fuel;
            this.odometer = odometer;
        }

        @Override
        public String toString() {
            return this.coords + this.engineStatus + this.fuel + this.odometer + this.speed;
        }
    }
    static class Alert{
        String type;
        String severity;
        int VIN;
        Alert(String type, String severity, int VIN){
            this.type = type;
            this.severity = severity;
            this.VIN = VIN;
        }
    }
    }

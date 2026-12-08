// Car extends Vehicle (отношение IS-A) и implements Convertible (возможность CAN-DO)
class Car extends Vehicle implements Convertible {
    private int numDoors;
    
    public Car(String brand, int year, int numDoors) {
        super(brand, year);
        this.numDoors = numDoors;
    }
    
    public String startEngine() {
        return brand + " car engine started";
    }
    
    public String openRoof() {
        return brand + " roof opening";
    }
    
    public String closeRoof() {
        return brand + " roof closing";
    }
}

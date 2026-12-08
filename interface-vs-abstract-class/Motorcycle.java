// Motorcycle расширяет Vehicle, но НЕ реализует Convertible
// (у мотоциклов нет крыш, которые можно откидывать!)
class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }
    
    public String startEngine() {
        return brand + " motorcycle engine roaring";
    }
}

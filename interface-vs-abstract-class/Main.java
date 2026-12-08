import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Читаем входные данные
        String carBrand = scanner.nextLine();
        int carYear = scanner.nextInt();
        scanner.nextLine(); // поглощаем перевод строки
        String motorcycleBrand = scanner.nextLine();
        int motorcycleYear = scanner.nextInt();
        
        Car car = new Car(carBrand, carYear, 4);
        
        Motorcycle motorcycle = new Motorcycle(motorcycleBrand, motorcycleYear, false);
        
        System.out.println(car.getInfo());
        System.out.println(motorcycle.getInfo());
        
        System.out.println(car.startEngine());
        System.out.println(motorcycle.startEngine());
        
        System.out.println(car.openRoof());
        System.out.println(car.closeRoof());
    }
}

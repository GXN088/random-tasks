import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Считать входные данные
        String humanName = scanner.nextLine();
        String robotModel = scanner.nextLine();

        // Создать объекты Human и Robot
        Speaker human = new Human(humanName);
        Speaker robot = new Robot(robotModel);

        // Создать массив ссылок Speaker, содержащий оба объекта
        Speaker[] speakers = { human, robot };

        // Пройти по массиву и вывести результат speak() для каждого speaker
        for (Speaker speaker : speakers) {
            System.out.println(speaker.speak());
        }
        
        scanner.close();
    }
}

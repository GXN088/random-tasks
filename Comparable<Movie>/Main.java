import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Movie> movies = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            
            String title = parts[0].trim();
            String director = parts[1].trim();
            double rating = Double.parseDouble(parts[2].trim());
            
            movies.add(new Movie(title, director, rating));
        }

        Collections.sort(movies);

        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}

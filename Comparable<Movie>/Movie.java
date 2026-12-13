public class Movie implements Comparable<Movie> {
    private String title;
    private String director;
    private double rating;

    public Movie(String title, String director, double rating) {
        this.title = title;
        this.director = director;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public int compareTo(Movie other) {
        // Меняем порядок аргументов (other, this) для сортировки по убыванию
        return Double.compare(other.rating, this.rating);
    }

    @Override
    public String toString() {
        return title + " by " + director + " - Rating: " + rating;
    }
}

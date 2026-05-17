package assignment7;

public class Movie {
	private String movieId;
    private String name;
    private String genre;
    private int year;
    private int duration;
    private double rating;
    private long views;
    public Movie(String movieId, String name, String genre, int year, int duration, double rating, long views) {
        this.movieId = movieId;
        this.name = name;
        this.genre = genre;
        this.year = year;
        this.duration = duration;
        this.rating = rating;
        this.views = views;
    }
    public String getMovieId() { return movieId; }
    public String getName() { return name; }
    public String getGenre() { return genre; }
    public int getYear() { return year; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }
    public long getViews() { return views; }
 
    public String toString() {
        return name + " (" + genre + ", " + year + ", Rating: " + rating + ", Views: " + views + ")";
    }

}

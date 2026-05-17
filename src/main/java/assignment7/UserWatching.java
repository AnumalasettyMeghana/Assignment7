package assignment7;
import java.time.LocalDate;

public class UserWatching {
	private String userId;
    private String movieId;
    private int minutes;
    private double completion;
    private double userRating;
    private LocalDate date;
 
    public UserWatching(String userId, String movieId, int minutes, double completion, double userRating, LocalDate date) {
        this.userId = userId;
        this.movieId = movieId;
        this.minutes = minutes;
        this.completion = completion;
        this.userRating = userRating;
        this.date = date;
    }
 
    public String getMovieId() { return movieId; }
    public double getCompletion() { return completion; 
    }

}

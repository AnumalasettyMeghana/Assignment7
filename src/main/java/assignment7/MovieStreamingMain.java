package assignment7;
import java.util.*;

public class MovieStreamingMain {

	public static void main(String[] args) {
		MovieData data = new MovieData();
		 
        System.out.println("High Rated Movies:");
        System.out.println(data.filterByRating(8));
 
        System.out.println("\nAction Movies:");
        System.out.println(data.filterByGenre("Action"));
 
        System.out.println("\nAll Movies Count: " + data.getCount());
 
        System.out.println("\nSorted Movies:");
        data.showSorted();
 
        System.out.println("\nTrend Movies:");
        System.out.println(data.trending());
 
        System.out.println("\nCompletion Rate: " + data.completionRate());
		

	}

}

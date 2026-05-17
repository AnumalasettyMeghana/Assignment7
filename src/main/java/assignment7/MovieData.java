package assignment7;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

public class MovieData {
	private List<Movie> movieList = new ArrayList<>();
    private List<UserWatching> watchRecords = new ArrayList<>();
 
    public MovieData() {
        movieList.add(new Movie("M1", "Jungle Book", "Fiction", 2016, 180, 4.9, 1000100));
        movieList.add(new Movie("M2", "Avengers", "Fiction", 2018, 110, 7.9, 2222300));
        movieList.add(new Movie("M3", "Phantom", "Action", 2013, 180, 6.9, 323000));
        movieList.add(new Movie("M4", "Border 2", "Action", 2025, 180, 8.9, 412304));
        movieList.add(new Movie("M5", "Extraction 2", "Action", 2023, 180, 8.2, 597064));
        movieList.add(new Movie("M6", "Glass Onion", "Thriller", 2022, 180, 8.5, 668036));
 
        watchRecords.add(new UserWatching("U1","M1",120,95,9.0,LocalDate.now()));
        watchRecords.add(new UserWatching("U2","M2",60,50,6.5,LocalDate.now()));
    }
    public List<Movie> filterByRating(double r){
        return movieList.stream()
                .filter(m -> m.getRating() > r)
                .collect(Collectors.toList());
    }
 
    public List<Movie> filterByGenre(String g){
        return movieList.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(g))
                .collect(Collectors.toList());
    }
 
    public long getCount(){
        return movieList.size();
    }
 
    public void showSorted(){
        movieList.stream()
                .sorted((a,b)-> Double.compare(b.getRating(), a.getRating()))
                .forEach(System.out::println);
    }
    public List<Movie> afterYear(int y){
        return movieList.stream()
                .filter(m -> m.getYear() > y)
                .collect(Collectors.toList());
    }
 
    public double avgRating(){
        return movieList.stream()
                .mapToDouble(Movie::getRating)
                .average()
                .orElse(0);
    }
 
    public void genreCount(){
        Map<String, Long> map = movieList.stream()
                .collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));
 
        map.forEach((k,v) -> System.out.println(k + ": " + v));
    }
    public void topWatched(){
        movieList.stream()
                .sorted((a,b)-> Long.compare(b.getViews(), a.getViews()))
                .limit(5)
                .forEach(System.out::println);
    }
 
    public List<Movie> durationRange(){
        return movieList.stream()
                .filter(m -> m.getDuration() >= 90 && m.getDuration() <= 120)
                .collect(Collectors.toList());
    }
 
    public List<Movie> millionViews(){
        return movieList.stream()
                .filter(m -> m.getViews() > 1000000)
                .collect(Collectors.toList());
    }
    public void longestByGenre(){
        Map<String, Optional<Movie>> map =
                movieList.stream().collect(Collectors.groupingBy(
                        Movie::getGenre,
                        Collectors.maxBy((a,b)->a.getDuration()-b.getDuration())
                ));
 
        map.forEach((k,v)->{
            if(v.isPresent())
                System.out.println(k + " -> " + v.get().getName());
        });
    }
 
    public double completionRate(){
        long count = watchRecords.stream()
                .filter(w -> w.getCompletion() > 90)
                .count();
 
        return (double)count / watchRecords.size() * 100;
    }
    public List<Movie> trending(){
        int year = LocalDate.now().getYear();
        return movieList.stream()
                .filter(m -> year - m.getYear() <= 2)
                .filter(m -> m.getRating() > 7.5 && m.getViews() > 500000)
                .collect(Collectors.toList());
    }
 
    public List<Movie> recommend(String genre, List<String> watched){
        return movieList.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .filter(m -> !watched.contains(m.getMovieId()))
                .sorted((a,b)-> Long.compare(b.getViews(), a.getViews()))
                .limit(5)
                .collect(Collectors.toList());
    }
 
    public List<Movie> lowRatedHighViews(){
        return movieList.stream()
                .filter(m -> m.getViews() > 1000000)
                .filter(m -> m.getRating() < 6.0)
                .collect(Collectors.toList());
    }

}

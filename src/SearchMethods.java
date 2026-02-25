import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SearchMethods {


    final UniqueSearcherInterface languageSearch = Movie::getLanguages;
    final UniqueSearcherInterface genreSearch = Movie::getGenres;

    //Högre ordningens funktion.
    public int searchForUniqueValues(UniqueSearcherInterface usi, List<Movie> movieList) {
        return movieList.stream().flatMap(movie -> usi.search(movie).stream()).
                distinct().mapToInt(s -> 1).sum();
    }

    public int howManyMovies(List<Movie> movieList) {
        return movieList.stream().mapToInt(m -> 1).sum();
    }

    public int lengthOfLongestMovie(List<Movie> movieList) {
        return movieList.stream().mapToInt(Movie::getRuntime).max().orElse(0);
    }

    public int howManyUniqueGenres(List<Movie> movieList) {
        return searchForUniqueValues(genreSearch, movieList);
    }

    public List<String> actorsInHighestRatedMovie(List<Movie> movieList) {
        return movieList.stream().max(Comparator.comparingDouble(Movie::getImdbRating)).
                map(Movie::getCast).orElseThrow();
    }

    public String movieWithTheFewestActorsListed(List<Movie> movieList) {
        return movieList.stream().min(Comparator.comparingInt(m -> m.getCast().size())).map(Movie::getTitle).orElse("No value found");
    }

    public int allUniqueLanguages(List<Movie> movieList) {
        return searchForUniqueValues(languageSearch, movieList);
    }

    public boolean anyDoubletteTitles(List<Movie> movieList) {
        return movieList.stream().map(Movie::getTitle).distinct().mapToInt(s -> 1).sum() != movieList.size();
    }

    public int amountOfActorsInMoreThanOneMovie(List<Movie> movieList) {
        return movieList.stream().flatMap(movie -> movie.getCast().stream()).
                collect(Collectors.groupingBy(s -> s)).values().stream().
                filter(l -> l.size() > 1).mapToInt(l -> 1).sum();
    }

    public String actorInTheMostMovies(List<Movie> movieList) {
        return movieList.stream().flatMap(movie -> movie.getCast().stream()).
                collect(Collectors.groupingBy(s -> s)).values().stream().
                max(Comparator.comparingInt(List::size)).orElseThrow().getFirst();
    }
}

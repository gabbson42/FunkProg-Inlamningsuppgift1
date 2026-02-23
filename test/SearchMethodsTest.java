import org.junit.jupiter.api.Test;

import java.util.List;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SearchMethodsTest {

    SearchMethods sm = new SearchMethods();

    Movie movie1 = new Movie(
            "tt0111161",
            "The Shawshank Redemption",
            1994,
            List.of("Drama"),
            "Frank Darabont",
            List.of("Tim Robbins", "Morgan Freeman", "Bob Gunton"),
            9.3,
            List.of("English"),
            142
    );

    Movie movie2 = new Movie(
            "tt0068646",
            "The Godfather",
            1972,
            List.of("Crime", "Drama"),
            "Francis Ford Coppola",
            List.of("Marlon Brando", "Al Pacino", "James Caan"),
            9.2,
            List.of("English", "Italian", "Latin"),
            175
    );

    Movie movie3 = new Movie(
            "tt0816692",
            "Interstellar",
            2014,
            List.of("Adventure", "Drama", "Sci-Fi"),
            "Christopher Nolan",
            List.of("Matthew McConaughey", "Anne Hathaway", "Jessica Chastain", "Michael Caine"),
            8.7,
            List.of("English"),
            169
    );

    Movie movie4 = new Movie(
            "tt6751668",
            "Parasite",
            2019,
            List.of("Comedy", "Drama", "Thriller"),
            "Bong Joon-ho",
            List.of("Song Kang-ho", "Lee Sun-kyun", "Cho Yeo-jeong"),
            8.5,
            List.of("Korean", "English"),
            132
    );

    Movie movie5 = new Movie(
            "tt0110912",
            "Pulp Fiction",
            1994,
            List.of("Crime", "Drama"),
            "Quentin Tarantino",
            List.of("John Travolta", "Uma Thurman", "Morgan Freeman", "Samuel L. Jackson"),
            8.9,
            List.of("English", "Spanish", "French"),
            154
    );

    Movie movie6 = new Movie(
            "tt0137523",
            "Fight Club",
            1999,
            List.of("Drama"),
            "David Fincher",
            List.of("Brad Pitt", "Edward Norton", "Helena Bonham Carter"),
            8.8,
            List.of("English"),
            139
    );

    Movie movie7 = new Movie(
            "tt0245429",
            "Spirited Away",
            2001,
            List.of("Animation", "Adventure", "Family"),
            "Hayao Miyazaki",
            List.of("Daveigh Chase", "Suzanne Pleshette", "Michael Chastain", "Morgan Freeman"),
            8.6,
            List.of("Japanese", "English"),
            125
    );

    Movie movie8 = new Movie(
            "tt0172495",
            "Gladiator",
            2000,
            List.of("Action", "Adventure", "Drama"),
            "Ridley Scott",
            List.of("Russell Crowe", "Joaquin Phoenix", "Connie Nielsen", "Al Pacino"),
            8.5,
            List.of("English", "German"),
            155
    );

    Movie movie9 = new Movie(
            "tt0120737",
            "The Lord of the Rings: The Fellowship of the Ring",
            2001,
            List.of("Adventure", "Fantasy"),
            "Peter Jackson",
            List.of("Elijah Wood", "Ian McKellen", "Viggo Mortensen", "Brad Pitt"),
            8.8,
            List.of("English", "Elvish"),
            228
    );

    Movie movie10 = new Movie(
            "tt0133093",
            "The Matrix",
            1999,
            List.of("Action", "Sci-Fi"),
            "Lana Wachowski",
            List.of("Keanu Reeves", "Laurence Fishburne", "Carrie-Anne Moss"),
            8.7,
            List.of("English"),
            136
    );

    Movie movie11 = new Movie(
            "tt0109830",
            "Forrest Gump",
            1994,
            List.of("Drama", "Romance"),
            "Robert Zemeckis",
            List.of("Tom Hanks", "Robin Wright", "Gary Sinise"),
            8.8,
            List.of("English"),
            142
    );

    Movie movie12 = new Movie(
            "tt9999999",
            "Interstellar",
            2023,
            List.of("Sci-Fi"),
            "Some Director",
            List.of("John Doe"),
            5.1,
            List.of("English"),
            98
    );

    List<Movie> movieList = asList(movie1, movie2, movie3, movie4, movie5, movie6,
            movie7, movie8, movie9, movie10, movie11, movie12);

    @Test
    public void howManyMoviesTest() {

        int expected = 12;
        int result = sm.howManyMovies(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void lengthOfLongestMovieTest() {

        int expected = 228;
        int result = sm.lengthOfLongestMovie(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void howManyUniqueGenresTest() {

        int expected = 11;
        int result = sm.howManyUniqueGenres(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void actorsInHighestRatedMovieTest() {

        List<String> expected = asList("Tim Robbins", "Morgan Freeman", "Bob Gunton");
        List<String> result = sm.actorsInHighestRatedMovie(movieList);

        assertEquals(expected, result);
        assertEquals(3, result.size());
    }

    @Test
    public void movieWithTheFewestActorsListedTest() {

        String expected = "Interstellar";
        String result = sm.movieWithTheFewestActorsListed(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void allUniqueLanguagesTest() {

        int expected = 9;
        int result = sm.allUniqueLanguages(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void anyDoubletteTitlesTest() {

        boolean expected = true;
        boolean result = sm.anyDoubletteTitles(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void amountOfActorsInMoreThanOneMovieTest() {

        int expected = 3;
        int result = sm.amountOfActorsInMoreThanOneMovie(movieList);

        assertEquals(expected, result);
    }

    @Test
    public void actorInTheMostMoviesTest() {

        String expected = "Morgan Freeman";
        String result = sm.actorInTheMostMovies(movieList);

        assertEquals(expected, result);
    }
}
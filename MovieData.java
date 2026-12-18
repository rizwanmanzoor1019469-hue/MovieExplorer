package com.example.movieexplorer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Internal data source (in-memory list) used by the adapters.
 * Search text and sort mode are shared by all movie tabs.
 */
public class MovieData {

    public static final String POPULAR = "popular";
    public static final String TOP_RATED = "toprated";
    public static final String UPCOMING = "upcoming";
    public static final String FAVOURITES = "favourites";

    public static final int SORT_DEFAULT = 0;
    public static final int SORT_RATING = 1;
    public static final int SORT_TITLE = 2;

    public static String query = "";
    public static int sortMode = SORT_DEFAULT;

    private static final List<Movie> MOVIES = new ArrayList<>();

    static {
        // Popular
        add("Oppenheimer", 2023, 8.3, "Biography / Drama", POPULAR,
                "The story of J. Robert Oppenheimer and the creation of the atomic bomb.");
        add("Dune: Part Two", 2024, 8.5, "Sci-Fi / Adventure", POPULAR,
                "Paul Atreides unites with the Fremen to take revenge on those who destroyed his family.");
        add("Inside Out 2", 2024, 7.6, "Animation / Family", POPULAR,
                "Riley meets new emotions as she enters her teenage years.");
        add("Deadpool & Wolverine", 2024, 7.6, "Action / Comedy", POPULAR,
                "Deadpool teams up with Wolverine on a mission that changes the Marvel universe.");
        add("Joker", 2019, 8.4, "Crime / Drama", POPULAR,
                "A failed comedian slowly turns into the criminal mastermind known as Joker.");
        add("Barbie", 2023, 6.8, "Comedy / Fantasy", POPULAR,
                "Barbie leaves Barbie Land and discovers the real world.");

        // Top rated
        add("The Shawshank Redemption", 1994, 9.3, "Drama", TOP_RATED,
                "Two imprisoned men bond over the years and find hope and redemption.");
        add("The Godfather", 1972, 9.2, "Crime / Drama", TOP_RATED,
                "The aging patriarch of a crime dynasty transfers control to his reluctant son.");
        add("The Dark Knight", 2008, 9.0, "Action / Crime", TOP_RATED,
                "Batman faces the Joker, a criminal mastermind who wants to plunge Gotham into chaos.");
        add("Pulp Fiction", 1994, 8.9, "Crime / Drama", TOP_RATED,
                "The lives of two hitmen, a boxer and a gangster intertwine in four tales of violence.");
        add("Forrest Gump", 1994, 8.8, "Drama / Romance", TOP_RATED,
                "The life of a kind man who witnesses and influences several historic events.");
        add("Inception", 2010, 8.8, "Sci-Fi / Thriller", TOP_RATED,
                "A thief who steals secrets through dreams is given a chance to plant an idea instead.");

        // Upcoming (rating 0 = not rated yet)
        add("Avengers: Doomsday", 2026, 0, "Action / Sci-Fi", UPCOMING,
                "The next big Avengers adventure.");
        add("Dune: Part Three", 2026, 0, "Sci-Fi / Adventure", UPCOMING,
                "The third chapter of the Dune saga.");
        add("Spider-Man: Brand New Day", 2026, 0, "Action / Adventure", UPCOMING,
                "A new chapter in the life of Peter Parker.");
        add("The Odyssey", 2026, 0, "Epic / Adventure", UPCOMING,
                "An epic retelling of Homer's classic story.");
        add("Toy Story 5", 2026, 0, "Animation / Family", UPCOMING,
                "Woody, Buzz and friends return for a new adventure.");
        add("Supergirl", 2026, 0, "Action / Adventure", UPCOMING,
                "Kara Zor-El takes flight in her own big-screen story.");
    }

    private static void add(String title, int year, double rating,
                            String genre, String category, String description) {
        MOVIES.add(new Movie(MOVIES.size() + 1, title, year, rating,
                genre, category, description));
    }

    /** Returns the movies of one tab, filtered by search text and sorted by the chosen mode. */
    public static List<Movie> getMovies(String category) {
        List<Movie> result = new ArrayList<>();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        for (Movie m : MOVIES) {
            boolean inTab = category.equals(FAVOURITES)
                    ? m.isFavourite() : m.getCategory().equals(category);
            boolean matches = q.isEmpty() || m.getTitle().toLowerCase(Locale.ROOT).contains(q);
            if (inTab && matches) {
                result.add(m);
            }
        }
        if (sortMode == SORT_RATING) {
            Collections.sort(result, new Comparator<Movie>() {
                @Override
                public int compare(Movie a, Movie b) {
                    return Double.compare(b.getRating(), a.getRating());
                }
            });
        } else if (sortMode == SORT_TITLE) {
            Collections.sort(result, new Comparator<Movie>() {
                @Override
                public int compare(Movie a, Movie b) {
                    return a.getTitle().compareToIgnoreCase(b.getTitle());
                }
            });
        }
        return result;
    }

    public static void remove(Movie movie) {
        MOVIES.remove(movie);
    }
}

package com.example.movieexplorer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

/**
 * Custom RecyclerView adapter that shows movies from the data source.
 * Each row has a context menu (long press) and a popup menu (3-dot button).
 */
public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    /** Callbacks for the item-specific actions (context menu and popup menu). */
    public interface OnMovieActionListener {
        void onFavourite(Movie movie);
        void onEdit(Movie movie);
        void onDelete(Movie movie);
        void onDetails(Movie movie);
        void onShare(Movie movie);
    }

    private List<Movie> movies;
    private final OnMovieActionListener listener;

    public MovieAdapter(List<Movie> movies, OnMovieActionListener listener) {
        this.movies = movies;
        this.listener = listener;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        final Movie movie = movies.get(position);
        Context context = holder.itemView.getContext();

        holder.tvInitial.setText(movie.getTitle().substring(0, 1).toUpperCase(Locale.ROOT));
        holder.tvTitle.setText(movie.isFavourite()
                ? movie.getTitle() + " \u2665" : movie.getTitle());
        holder.tvMeta.setText(context.getString(R.string.movie_meta,
                movie.getYear(), movie.getGenre()));
        holder.tvRating.setText(movie.getRating() > 0
                ? String.format(Locale.US, "\u2605 %.1f", movie.getRating())
                : context.getString(R.string.rating_tba));

        // Short click -> details
        holder.itemView.setOnClickListener(v -> listener.onDetails(movie));

        // Context menu (long press on the row)
        holder.itemView.setOnCreateContextMenuListener((menu, v, info) -> {
            menu.setHeaderTitle(movie.getTitle());
            MenuItem fav = menu.add(0, 1, 0, movie.isFavourite()
                    ? R.string.ctx_unfav : R.string.ctx_fav);
            MenuItem edit = menu.add(0, 2, 1, R.string.ctx_edit);
            MenuItem delete = menu.add(0, 3, 2, R.string.ctx_delete);
            fav.setOnMenuItemClickListener(item -> {
                listener.onFavourite(movie);
                return true;
            });
            edit.setOnMenuItemClickListener(item -> {
                listener.onEdit(movie);
                return true;
            });
            delete.setOnMenuItemClickListener(item -> {
                listener.onDelete(movie);
                return true;
            });
        });

        // Popup menu (3-dot button)
        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.menu_movie_popup, popup.getMenu());
            popup.getMenu().findItem(R.id.popup_favourite).setTitle(movie.isFavourite()
                    ? R.string.ctx_unfav : R.string.ctx_fav);
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.popup_details) {
                    listener.onDetails(movie);
                } else if (id == R.id.popup_favourite) {
                    listener.onFavourite(movie);
                } else if (id == R.id.popup_share) {
                    listener.onShare(movie);
                }
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        final TextView tvInitial, tvTitle, tvMeta, tvRating;
        final ImageButton btnMore;

        MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInitial = itemView.findViewById(R.id.tvInitial);
            tvTitle = itemView.findViewById(R.id.tvMovieTitle);
            tvMeta = itemView.findViewById(R.id.tvMovieMeta);
            tvRating = itemView.findViewById(R.id.tvMovieRating);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}

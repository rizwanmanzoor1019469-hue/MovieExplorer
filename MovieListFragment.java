package com.example.movieexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

/** One tab: shows a list of movies (Popular, Top Rated, Upcoming or Favourites). */
public class MovieListFragment extends Fragment implements MovieAdapter.OnMovieActionListener {

    private static final String ARG_CATEGORY = "category";

    private String category;
    private MovieAdapter adapter;
    private TextView tvEmpty;

    public static MovieListFragment newInstance(String category) {
        MovieListFragment fragment = new MovieListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_movie_list, container, false);
        category = requireArguments().getString(ARG_CATEGORY, MovieData.POPULAR);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerMovies);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new MovieAdapter(new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        load();
    }

    /** Reads the data source again and refreshes the list. */
    public void load() {
        if (adapter == null) return;
        adapter.setMovies(MovieData.getMovies(category));
        boolean empty = adapter.getItemCount() == 0;
        tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
        tvEmpty.setText(category.equals(MovieData.FAVOURITES)
                ? R.string.msg_empty_fav : R.string.msg_empty);
    }

    @Override
    public void onFavourite(Movie movie) {
        movie.setFavourite(!movie.isFavourite());
        Toast.makeText(requireContext(),
                getString(movie.isFavourite() ? R.string.msg_added_fav : R.string.msg_removed_fav,
                        movie.getTitle()), Toast.LENGTH_SHORT).show();
        load();
    }

    @Override
    public void onEdit(Movie movie) {
        final EditText input = new EditText(requireContext());
        input.setText(movie.getTitle());
        input.setSelection(input.getText().length());
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.dialog_edit_title)
                .setView(input)
                .setPositiveButton(R.string.btn_save, (d, w) -> {
                    String newTitle = input.getText().toString().trim();
                    if (newTitle.isEmpty()) {
                        Toast.makeText(requireContext(), R.string.err_required,
                                Toast.LENGTH_SHORT).show();
                    } else {
                        movie.setTitle(newTitle);
                        Toast.makeText(requireContext(), R.string.msg_title_updated,
                                Toast.LENGTH_SHORT).show();
                        load();
                    }
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    @Override
    public void onDelete(Movie movie) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.dialog_delete_title)
                .setMessage(getString(R.string.dialog_delete_msg, movie.getTitle()))
                .setPositiveButton(R.string.ctx_delete, (d, w) -> {
                    MovieData.remove(movie);
                    Toast.makeText(requireContext(),
                            getString(R.string.msg_deleted, movie.getTitle()),
                            Toast.LENGTH_SHORT).show();
                    load();
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    @Override
    public void onDetails(Movie movie) {
        String rating = movie.getRating() > 0
                ? String.format(Locale.US, "%.1f / 10", movie.getRating())
                : getString(R.string.rating_tba);
        String message = getString(R.string.movie_meta, movie.getYear(), movie.getGenre())
                + "\n" + getString(R.string.label_rating, rating)
                + "\n\n" + movie.getDescription();
        new AlertDialog.Builder(requireContext())
                .setTitle(movie.getTitle())
                .setMessage(message)
                .setPositiveButton(R.string.btn_ok, null)
                .show();
    }

    @Override
    public void onShare(Movie movie) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT,
                getString(R.string.share_text, movie.getTitle(), movie.getYear()));
        startActivity(Intent.createChooser(intent, getString(R.string.share_chooser)));
    }
}

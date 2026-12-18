package com.example.movieexplorer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/** First tab: the module cards (GridLayout) from Assignment 2. */
public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        final HomeActivity activity = (HomeActivity) requireActivity();

        TextView tvWelcome = view.findViewById(R.id.tvWelcome);
        tvWelcome.setText(getString(R.string.home_welcome, activity.getUserName()));

        view.findViewById(R.id.cardPopular).setOnClickListener(v -> activity.selectTab(1));
        view.findViewById(R.id.cardTopRated).setOnClickListener(v -> activity.selectTab(2));
        view.findViewById(R.id.cardUpcoming).setOnClickListener(v -> activity.selectTab(3));
        view.findViewById(R.id.cardFavourites).setOnClickListener(v -> activity.selectTab(4));
        view.findViewById(R.id.cardSearch).setOnClickListener(v -> activity.expandSearch());
        view.findViewById(R.id.cardProfile).setOnClickListener(v -> activity.openProfile());
        return view;
    }
}

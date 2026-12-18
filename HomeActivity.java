package com.example.movieexplorer;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SearchView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * Main screen: Toolbar with options menu, Tabs (ViewPager2) and a Navigation Drawer.
 */
public class HomeActivity extends AppCompatActivity {

    private static final int[] TAB_TITLES = {
            R.string.tab_home, R.string.module_popular, R.string.module_toprated,
            R.string.module_upcoming, R.string.module_favourites
    };
    private static final int[] DRAWER_IDS = {
            R.id.nav_home, R.id.nav_popular, R.id.nav_toprated,
            R.id.nav_upcoming, R.id.nav_favourites
    };

    private String name, email;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ViewPager2 viewPager;
    private MenuItem searchItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        name = getIntent().getStringExtra("name");
        email = getIntent().getStringExtra("email");
        if (name == null) name = UserSession.DEFAULT_NAME;
        if (email == null) email = UserSession.DEFAULT_EMAIL;

        // Toolbar (options menu lives here)
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Navigation drawer
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navView);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.nav_open, R.string.nav_close);
        toggle.getDrawerArrowDrawable().setColor(getColor(R.color.on_primary));
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        TextView tvNavName = navigationView.getHeaderView(0).findViewById(R.id.tvNavName);
        TextView tvNavEmail = navigationView.getHeaderView(0).findViewById(R.id.tvNavEmail);
        tvNavName.setText(name);
        tvNavEmail.setText(email);
        navigationView.setNavigationItemSelectedListener(this::onDrawerItemSelected);
        navigationView.setCheckedItem(R.id.nav_home);

        // Tabs
        viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        viewPager.setAdapter(new PagerAdapter(this));
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(TAB_TITLES[position])).attach();
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                navigationView.setCheckedItem(DRAWER_IDS[position]);
            }
        });

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    // ---------------------------------------------------------------- Options menu

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setQueryHint(getString(R.string.search_hint));
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                MovieData.query = newText;
                if (viewPager.getCurrentItem() == 0 && !newText.isEmpty()) {
                    viewPager.setCurrentItem(1);
                }
                refreshFragments();
                return true;
            }
        });
        searchItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() {
            @Override
            public boolean onMenuItemActionExpand(@NonNull MenuItem item) {
                return true;
            }

            @Override
            public boolean onMenuItemActionCollapse(@NonNull MenuItem item) {
                MovieData.query = "";
                refreshFragments();
                return true;
            }
        });
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_sort_rating) {
            MovieData.sortMode = MovieData.SORT_RATING;
            refreshFragments();
            Toast.makeText(this, R.string.menu_sort_rating, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_sort_title) {
            MovieData.sortMode = MovieData.SORT_TITLE;
            refreshFragments();
            Toast.makeText(this, R.string.menu_sort_title, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_dark_mode) {
            boolean night = (getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
            AppCompatDelegate.setDefaultNightMode(night
                    ? AppCompatDelegate.MODE_NIGHT_NO : AppCompatDelegate.MODE_NIGHT_YES);
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.about_title)
                    .setMessage(R.string.about_message)
                    .setPositiveButton(R.string.btn_ok, null)
                    .show();
            return true;
        } else if (id == R.id.action_profile) {
            openProfile();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ---------------------------------------------------------------- Navigation drawer

    private boolean onDrawerItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            selectTab(0);
        } else if (id == R.id.nav_popular) {
            selectTab(1);
        } else if (id == R.id.nav_toprated) {
            selectTab(2);
        } else if (id == R.id.nav_upcoming) {
            selectTab(3);
        } else if (id == R.id.nav_favourites) {
            selectTab(4);
        } else if (id == R.id.nav_profile) {
            openProfile();
        } else if (id == R.id.nav_logout) {
            logout();
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    // ---------------------------------------------------------------- Helpers

    public String getUserName() {
        return name;
    }

    public void selectTab(int position) {
        viewPager.setCurrentItem(position);
    }

    public void expandSearch() {
        if (searchItem != null) {
            searchItem.expandActionView();
        }
    }

    public void openProfile() {
        Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
        intent.putExtra("name", name);
        intent.putExtra("email", email);
        startActivity(intent);
    }

    private void logout() {
        Toast.makeText(this, R.string.msg_logged_out, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    /** Asks every movie tab to read the data source again (after search or sort changes). */
    private void refreshFragments() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof MovieListFragment && fragment.isAdded()) {
                ((MovieListFragment) fragment).load();
            }
        }
    }

    /** Adapter that connects the tabs with their fragments. */
    private static class PagerAdapter extends FragmentStateAdapter {

        PagerAdapter(@NonNull FragmentActivity activity) {
            super(activity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 1:
                    return MovieListFragment.newInstance(MovieData.POPULAR);
                case 2:
                    return MovieListFragment.newInstance(MovieData.TOP_RATED);
                case 3:
                    return MovieListFragment.newInstance(MovieData.UPCOMING);
                case 4:
                    return MovieListFragment.newInstance(MovieData.FAVOURITES);
                default:
                    return new HomeFragment();
            }
        }

        @Override
        public int getItemCount() {
            return TAB_TITLES.length;
        }
    }
}

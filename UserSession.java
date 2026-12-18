package com.example.movieexplorer;


import android.content.Context;
import android.content.SharedPreferences;

/** Simulated local authentication (no backend). */
public class UserSession {

    public static final String DEFAULT_EMAIL = "test@gmail.com";
    public static final String DEFAULT_USERNAME = "rizwan";
    public static final String DEFAULT_PASSWORD = "123456";
    public static final String DEFAULT_NAME = "Muhammad Rizwan";

    private final SharedPreferences prefs;

    public UserSession(Context context) {
        prefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
    }

    private String resolveEmail(String id) {
        id = id.trim().toLowerCase();
        return id.equals(DEFAULT_USERNAME) ? DEFAULT_EMAIL : id;
    }

    public boolean userExists(String id) {
        String email = resolveEmail(id);
        return email.equals(DEFAULT_EMAIL) || prefs.contains("pw_" + email);
    }

    public boolean checkLogin(String id, String password) {
        String email = resolveEmail(id);
        String saved = prefs.getString("pw_" + email,
                email.equals(DEFAULT_EMAIL) ? DEFAULT_PASSWORD : null);
        return saved != null && saved.equals(password);
    }

    public String getEmail(String id) {
        return resolveEmail(id);
    }

    public String getName(String id) {
        String email = resolveEmail(id);
        return prefs.getString("name_" + email,
                email.equals(DEFAULT_EMAIL) ? DEFAULT_NAME : "User");
    }

    public void register(String name, String email, String password) {
        email = resolveEmail(email);
        prefs.edit().putString("name_" + email, name)
                .putString("pw_" + email, password).apply();
    }

    public void updatePassword(String email, String password) {
        prefs.edit().putString("pw_" + resolveEmail(email), password).apply();
    }
}

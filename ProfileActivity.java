package com.example.movieexplorer;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView tvName = findViewById(R.id.tvName);
        TextView tvEmail = findViewById(R.id.tvEmail);
        Button btnLogout = findViewById(R.id.btnLogout);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");
        tvName.setText(name != null ? name : UserSession.DEFAULT_NAME);
        tvEmail.setText(email != null ? email : UserSession.DEFAULT_EMAIL);

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, R.string.msg_logged_out, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            // Clear back stack so Back button cannot return to Home/Profile
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}

package com.example.movieexplorer;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;
    private UserSession session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        session = new UserSession(this);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvForgot = findViewById(R.id.tvForgot);
        TextView tvRegister = findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(v -> attemptLogin());
        tvForgot.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class)));
        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String id = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (id.isEmpty()) {
            tilEmail.setError(getString(R.string.err_required));
            return;
        }
        if (password.isEmpty()) {
            tilPassword.setError(getString(R.string.err_required));
            return;
        }
        if (!session.checkLogin(id, password)) {
            tilPassword.setError(getString(R.string.err_invalid_credentials));
            return;
        }

        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
        intent.putExtra("name", session.getName(id));
        intent.putExtra("email", session.getEmail(id));
        startActivity(intent);
        finish();
    }
}

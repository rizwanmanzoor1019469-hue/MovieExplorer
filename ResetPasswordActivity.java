package com.example.movieexplorer;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputLayout tilPassword, tilConfirm;
    private TextInputEditText etPassword, etConfirm;
    private UserSession session;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        session = new UserSession(this);
        email = getIntent().getStringExtra("email");
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirm = findViewById(R.id.tilConfirm);
        etPassword = findViewById(R.id.etPassword);
        etConfirm = findViewById(R.id.etConfirm);
        Button btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        tilPassword.setError(null);
        tilConfirm.setError(null);

        String password = etPassword.getText().toString();
        String confirm = etConfirm.getText().toString();
        boolean valid = true;

        if (password.isEmpty()) {
            tilPassword.setError(getString(R.string.err_required));
            valid = false;
        } else if (password.length() < 6) {
            tilPassword.setError(getString(R.string.err_password_short));
            valid = false;
        }
        if (confirm.isEmpty()) {
            tilConfirm.setError(getString(R.string.err_required));
            valid = false;
        } else if (!confirm.equals(password)) {
            tilConfirm.setError(getString(R.string.err_password_mismatch));
            valid = false;
        }
        if (!valid) return;

        if (email != null) {
            session.updatePassword(email, password);
        }
        Toast.makeText(this, R.string.msg_password_reset, Toast.LENGTH_LONG).show();
        Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}

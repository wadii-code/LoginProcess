package com.example.loginproces.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.loginproces.R;
import com.example.loginproces.database.UserDAO;
import com.example.loginproces.models.User;
import com.example.loginproces.utils.FormValidator;

public class SignUpActivity extends AppCompatActivity {
    private EditText etNom, etAge, etEmail, etPassword;
    private Button btnValider;
    private UserDAO userDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_signup);
            
            initViews();
            userDAO = new UserDAO(this);
            
            setupTextWatchers();
            
            btnValider.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        inscrireUtilisateur();
                    } catch (Exception e) {
                        Toast.makeText(SignUpActivity.this, 
                            "Erreur lors de l'inscription: " + e.getMessage(), 
                            Toast.LENGTH_SHORT).show();
                    }
                }
            });
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erreur d'initialisation", Toast.LENGTH_SHORT).show();
        }
    }

    private void initViews() {
        etNom = findViewById(R.id.etNom);
        etAge = findViewById(R.id.etAge);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnValider = findViewById(R.id.btnValider);
    }

    private void setupTextWatchers() {
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                verifierFormulaire();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etNom.addTextChangedListener(textWatcher);
        etAge.addTextChangedListener(textWatcher);
        etEmail.addTextChangedListener(textWatcher);
        etPassword.addTextChangedListener(textWatcher);
    }

    private void verifierFormulaire() {
        try {
            String nom = etNom.getText().toString();
            String age = etAge.getText().toString();
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            etNom.setError(FormValidator.verifierNom(nom));
            etAge.setError(FormValidator.verifierAge(age));
            etEmail.setError(FormValidator.verifierEmail(email));
            etPassword.setError(FormValidator.verifierPassword(password));

            btnValider.setEnabled(FormValidator.validerFormulaire(nom, age, email, password));
            
        } catch (Exception e) {
            btnValider.setEnabled(false);
            e.printStackTrace();
        }
    }

    private void inscrireUtilisateur() {
        try {
            String nom = etNom.getText().toString();
            int age = Integer.parseInt(etAge.getText().toString());
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            User user = new User(nom, age, email, password);
            long result = userDAO.insertUser(user);

            if (result != -1) {
                Toast.makeText(this, "Inscription réussie!", Toast.LENGTH_LONG).show();
                
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de l'inscription", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Âge invalide", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}

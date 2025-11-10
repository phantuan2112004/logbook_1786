package com.example.contactdatabase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper db;
    EditText editName, editDob, editEmail;
    Spinner spinnerAvatar;

    int[] avatarIds = {R.drawable.avatar1, R.drawable.avatar2, R.drawable.avatar3};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        editName = findViewById(R.id.nameText);
        editDob = findViewById(R.id.dobText);
        editEmail = findViewById(R.id.emailText);
        spinnerAvatar = findViewById(R.id.spinnerAvatar);

        List<String> avatarNames = new ArrayList<>();
        avatarNames.add("Avatar 1");
        avatarNames.add("Avatar 2");
        avatarNames.add("Avatar 3");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, avatarNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAvatar.setAdapter(adapter);

        findViewById(R.id.buttonSaveDetails).setOnClickListener(v -> {
            String name = editName.getText().toString();
            String dob = editDob.getText().toString();
            String email = editEmail.getText().toString();
            int avatarId = avatarIds[spinnerAvatar.getSelectedItemPosition()];

            long id = db.addPerson(new Person(name, dob, email, avatarId));
            Toast.makeText(this, "Saved with ID: " + id, Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.buttonViewDetails).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, DetailsActivity.class));
        });
    }
}
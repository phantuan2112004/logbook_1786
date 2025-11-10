package com.example.comp1786_logbook2_viewer;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    Button btnPrevious, btnNext;

    int[] imageResources = {
            R.drawable.ipair,
            R.drawable.iphone17pro,
            R.drawable.macbookm3,
            R.drawable.oppox8

    };

    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        btnPrevious = findViewById(R.id.buttonPrevious);
        btnNext = findViewById(R.id.buttonNext);

        updateImage();

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex++;

                if (currentIndex >= imageResources.length) {
                    currentIndex = 0;
                }

                updateImage();
            }
        });

        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex--;

                if (currentIndex < 0) {
                    currentIndex = imageResources.length - 1;
                }

                updateImage();
            }
        });
    }

    private void updateImage() {
        imageView.setImageResource(imageResources[currentIndex]);
    }
}
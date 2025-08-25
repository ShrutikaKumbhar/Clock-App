package com.example.blogapp2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button addBlogBtn, viewBlogBtn;

    // We'll use temporary variables to hold blog data from AddBlogActivity
    String latestTitle = null, latestContent = null, latestImageUrl = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addBlogBtn = findViewById(R.id.addBlogBtn);
        viewBlogBtn = findViewById(R.id.viewBlogBtn);

        addBlogBtn.setOnClickListener(v -> {
            // Go to AddBlogActivity and wait for result
            Intent intent = new Intent(MainActivity.this, AddBlogActivity.class);
            startActivityForResult(intent, 1);
        });

        viewBlogBtn.setOnClickListener(v -> {
            if (latestTitle == null || latestContent == null) {
                Toast.makeText(MainActivity.this, "No blog to show. Please add one first.", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(MainActivity.this, ViewBlogActivity.class);
                intent.putExtra("blogTitle", latestTitle);
                intent.putExtra("blogContent", latestContent);
                intent.putExtra("imageUrl", latestImageUrl);
                startActivity(intent);
            }
        });
    }

    // Receive data back from AddBlogActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            latestTitle = data.getStringExtra("blogTitle");
            latestContent = data.getStringExtra("blogContent");
            latestImageUrl = data.getStringExtra("imageUrl");
            Toast.makeText(this, "Blog saved!", Toast.LENGTH_SHORT).show();
        }
    }
}

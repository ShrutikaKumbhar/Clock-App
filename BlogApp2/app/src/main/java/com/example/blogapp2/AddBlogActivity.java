package com.example.blogapp2;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddBlogActivity extends AppCompatActivity {

    EditText titleInput, contentInput, imageUrlInput;
    Button uploadBtn;

    private static final String CHANNEL_ID = "blog_channel_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_blog);

        titleInput = findViewById(R.id.titleInput);
        contentInput = findViewById(R.id.contentInput);
        imageUrlInput = findViewById(R.id.imageUrlInput);
        uploadBtn = findViewById(R.id.submitBlogBtn);

        createNotificationChannel();
        requestNotificationPermission(); // Ask for permission on Android 13+

        uploadBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            String content = contentInput.getText().toString().trim();
            String imageUrl = imageUrlInput.getText().toString().trim();

            if (title.isEmpty() || content.isEmpty() || imageUrl.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
            String currentTime = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());

            Intent intent = new Intent(AddBlogActivity.this, ViewBlogActivity.class);
            intent.putExtra("title", title);
            intent.putExtra("content", content);
            intent.putExtra("imageUrl", imageUrl);
            intent.putExtra("date", currentDate);
            intent.putExtra("time", currentTime);
            startActivity(intent);

            showNotification(title);
        });
    }

    private void showNotification(String blogTitle) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info) // ✅ System icon, always available
                .setContentTitle("Blog Uploaded")
                .setContentText("Blog \"" + blogTitle + "\" uploaded successfully!")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        NotificationManagerCompat manager = NotificationManagerCompat.from(this);
        try {
            manager.notify(1, builder.build());
        } catch (Exception e) {
            Toast.makeText(this, "Notification error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Blog Notifications",
                    NotificationManager.IMPORTANCE_HIGH
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 1);
            }
        }
    }
}

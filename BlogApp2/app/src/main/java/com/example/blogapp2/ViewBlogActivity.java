package com.example.blogapp2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class ViewBlogActivity extends AppCompatActivity {

    ImageView blogImageView;
    TextView blogTitle, blogContent, blogDate, blogTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_blog);

        blogImageView = findViewById(R.id.viewImage);
        blogTitle = findViewById(R.id.viewBlogTitle);
        blogContent = findViewById(R.id.viewBlogContent);
        blogDate = findViewById(R.id.viewBlogDate);
        blogTime = findViewById(R.id.viewBlogTime);

        String imageUrl = getIntent().getStringExtra("imageUrl");
        String title = getIntent().getStringExtra("title");
        String content = getIntent().getStringExtra("content");
        String date = getIntent().getStringExtra("date");
        String time = getIntent().getStringExtra("time");

        blogTitle.setText(title != null ? title : "No Title");
        blogContent.setText(content != null ? content : "No Content");
        blogDate.setText(date != null ? date : "No Date");
        blogTime.setText(time != null ? time : "No Time");

        // ✅ Glide loading with fallback
        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
            Glide.with(this)
                    .load(imageUrl)
                    .placeholder(R.drawable.image)     // replace with your actual drawable
                    .error(R.drawable.pawna)     // optional fallback
                    .into(blogImageView);
        }
    }
}

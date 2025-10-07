package com.example.loginprofileapp; // Thay bằng package của bạn

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName, tvFriends, tvFollowers, tvEmail, tvPhone, tvSkype, tvWeb;
    private ImageView imgSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Ánh xạ view
        tvProfileName = findViewById(R.id.tv_profile_name);
        tvFriends = findViewById(R.id.tv_friends);
        tvFollowers = findViewById(R.id.tv_followers);
        tvEmail = findViewById(R.id.tv_email);
        tvPhone = findViewById(R.id.tv_phone);
        tvSkype = findViewById(R.id.tv_skype);
        tvWeb = findViewById(R.id.tv_web);
        imgSettings = findViewById(R.id.img_settings);

        // Lấy username từ Intent
        String username = getIntent().getStringExtra("USERNAME");
        if (username != null) {
            tvProfileName.setText(username); // Hiển thị username làm tên profile
        }

        // Hardcode thông tin thêm (bạn có thể chỉnh)
        tvFriends.setText("125 Friends");
        tvFollowers.setText("250 Followers");
        tvEmail.setText("Email: mail@mail.com");
        tvPhone.setText("Phone: +1 999 555 222");
        tvSkype.setText("Skype: me007");
        tvWeb.setText("Web: cssauthor.com/");

        // Sự kiện bấm Settings -> Về Login
        imgSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Kết thúc Profile để không quay lại bằng back button
            }
        });
    }
}
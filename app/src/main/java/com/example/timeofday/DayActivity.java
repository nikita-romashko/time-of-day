package com.example.timeofday;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DayActivity extends AppCompatActivity {

    private Button back;
    private Button next;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_day);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        back = findViewById(R.id.btnBack);
        next = findViewById(R.id.btnNext);

        back.setOnClickListener(v -> BackHelper.goToMain(this));


        next.setOnClickListener(view -> {
            Intent intent = new Intent(this, EveningActivity.class);
            startActivity(intent);
            if (MyPushNotification.checkNotificationPermission(this)) {
                MyPushNotification myPushNotification = new MyPushNotification(this,
                        getSystemService(NotificationManager.class));
                myPushNotification.sendNotify("🌙 Пора спать", "Хорошего отдыха и сладких снов!");
            }
        });
    }

}
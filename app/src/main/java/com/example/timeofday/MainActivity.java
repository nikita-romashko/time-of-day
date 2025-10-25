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

public class MainActivity extends AppCompatActivity {

    private Button morningButton;
    private Button dayButton;
    private Button eveningButton;
    private Button nightButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        morningButton = findViewById(R.id.morning);
        dayButton = findViewById(R.id.day);
        eveningButton = findViewById(R.id.evening);
        nightButton = findViewById(R.id.night);

        morningButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MorningActivity.class);
            startActivity(intent);
        });

        dayButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, DayActivity.class);
            startActivity(intent);
            if (MyPushNotification.checkNotificationPermission(this)) {

                MyPushNotification myPushNotification = new MyPushNotification(this,
                        getSystemService(NotificationManager.class));
                myPushNotification.sendNotify("⏰Скоро конец рабочего дня", "Не забудьте завершить важные задачи!");
            }
        });

        eveningButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, EveningActivity.class);
            startActivity(intent);
            if (MyPushNotification.checkNotificationPermission(this)) {

                MyPushNotification myPushNotification = new MyPushNotification(this,
                        getSystemService(NotificationManager.class));
                myPushNotification.sendNotify("🌙 Пора спать", "Хорошего отдыха и сладких снов!");
            }
        });

        nightButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, NightActivity.class);
            startActivity(intent);
        });
    }
}
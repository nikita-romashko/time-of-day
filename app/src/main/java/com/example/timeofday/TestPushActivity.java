//package com.example.timeofday;
//
//import android.app.NotificationManager;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//public class TestPushActivity extends AppCompatActivity {
//
//    private Button btn;
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_test_push);
//
//        Bundle args=getIntent().getExtras();
//        int a=args.getInt("key1");
//        Toast.makeText(getApplicationContext(),String.valueOf(a),Toast.LENGTH_LONG).show();
//
//        MyPushNotification myPushNotification = new MyPushNotification(this,
//                getSystemService(NotificationManager.class));
//        btn=findViewById(R.id.button);
//        btn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                myPushNotification.sendNotify("Первый пуш","проверка");
//            }
//        });
//    }
//}
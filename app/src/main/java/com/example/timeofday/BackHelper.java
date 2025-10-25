package com.example.timeofday;

import android.app.Activity;
import android.content.Intent;

public class BackHelper {
    public static void goToMain(Activity activity) {
        Intent intent = new Intent(activity, MainActivity.class);
        activity.startActivity(intent);
    }
}

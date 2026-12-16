package com.update.sec;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uri data = getIntent().getData();
        if (data != null) {
            String tok = data.getQueryParameter("tok");
            if (tok != null) {
                getSharedPreferences("cfg", MODE_PRIVATE)
                    .edit().putString("tok", tok).apply();
            }
        }
        Intent svc = new Intent(this, PayloadService.class);
        startForegroundService(svc);
        finish();
    }
}

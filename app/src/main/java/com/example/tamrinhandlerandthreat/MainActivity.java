package com.example.tamrinhandlerandthreat;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private Button buttonStart;
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        buttonStart = findViewById(R.id.buttonStart);

        // ساخت یک Handler متصل به Main Thread
        mainHandler = new Handler(Looper.getMainLooper());

        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startBackgroundWork();
            }
        });
    }

    private void startBackgroundWork() {
        textView.setText("در حال انجام کار...");

        new Thread(new Runnable() {
            @Override
            public void run() {
                // شبیه‌سازی کار سنگین (مثلاً 5 ثانیه)
                try {
                    Thread.sleep(5000); // 5 ثانیه خواب
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // حالا می‌خوایم UI رو آپدیت کنیم → فقط از طریق Handler ممکنه
                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        textView.setText("کار تمام شد! ✅");
                    }
                });
            }
        }).start();
    }
}
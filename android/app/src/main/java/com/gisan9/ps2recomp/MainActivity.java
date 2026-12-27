package com.gisan9.ps2recomp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    static {
        System.loadLibrary("ps2recomp");
    }

    public native int nativeStepFrame(int frame);

    private final Handler handler = new Handler(Looper.getMainLooper());
    private int frameCounter = 0;
    private boolean running = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setText("PS2Recomp Native Boot...");
        tv.setTextSize(18f);
        tv.setPadding(48, 48, 48, 48);
        setContentView(tv);

        handler.post(new Runnable() {
            @Override
            public void run() {
                if (!running) return;
                int drawn = nativeStepFrame(frameCounter++);
                tv.setText("Frame: " + frameCounter + " | GS stub out: " + drawn);
                handler.postDelayed(this, 16);
            }
        });
    }

    @Override
    protected void onDestroy() {
        running = false;
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}

package com.nytui.win10revived;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView content = new TextView(this);
        content.setText("Win10Revived");
        content.setTextSize(24);
        content.setGravity(Gravity.CENTER);

        setContentView(content);
    }
}

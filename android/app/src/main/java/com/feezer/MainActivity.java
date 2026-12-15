package com.feezer;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;

import io.flutter.embedding.android.FlutterFragmentActivity;

// A FlutterFragmentActivity is a ComponentActivity, which EdgeToEdge needs.
public class MainActivity extends FlutterFragmentActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Draw behind the system bars on every Android version, not only 15+.
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
    }
}

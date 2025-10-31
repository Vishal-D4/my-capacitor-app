package com.example.mycapacitorapp;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable edge-to-edge display
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        
        // Configure window insets controller for better status bar handling
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (controller != null) {
            controller.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        }
        
        // Handle system insets to ensure content doesn't overlap with system bars
        View rootView = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (view, windowInsets) -> {
            // Get system bar insets
            int topInset = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).top;
            int bottomInset = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
            int leftInset = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).left;
            int rightInset = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).right;
            
            // Apply padding to avoid content overlap with system bars
            view.setPadding(leftInset, topInset, rightInset, bottomInset);
            
            return WindowInsetsCompat.CONSUMED;
        });
    }
}

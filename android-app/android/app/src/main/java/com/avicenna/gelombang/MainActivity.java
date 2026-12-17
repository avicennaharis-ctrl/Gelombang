package com.avicenna.gelombang;

import android.os.Bundle;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    /** True while Gelombang is playing: keep the WebView's audio and timers running in the background. */
    public volatile boolean keepAlive = false;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(GelombangPlugin.class);
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onPause() {
        super.onPause();
        if (keepAlive) wakeWebView();
    }

    @Override
    public void onStop() {
        super.onStop();
        if (keepAlive) wakeWebView();
    }

    private void wakeWebView() {
        try {
            WebView w = getBridge().getWebView();
            w.onResume();
            w.resumeTimers();
        } catch (Exception ignored) {}
    }
}

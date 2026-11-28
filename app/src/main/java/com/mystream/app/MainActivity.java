package com.mystream.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF080A12);
        getWindow().setNavigationBarColor(0xFF080A12);
        getWindow().getDecorView().setSystemUiVisibility(0);
        web = new WebView(this);
        web.setBackgroundColor(0xFF080A12);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(false);
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient());
        web.setFocusable(true);
        web.setFocusableInTouchMode(true);
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
        web.requestFocus();
    }

    @Override public boolean dispatchKeyEvent(KeyEvent event) {
        if (web != null && (event.getKeyCode() == KeyEvent.KEYCODE_DPAD_UP ||
            event.getKeyCode() == KeyEvent.KEYCODE_DPAD_DOWN ||
            event.getKeyCode() == KeyEvent.KEYCODE_DPAD_LEFT ||
            event.getKeyCode() == KeyEvent.KEYCODE_DPAD_RIGHT ||
            event.getKeyCode() == KeyEvent.KEYCODE_DPAD_CENTER ||
            event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
            return super.dispatchKeyEvent(event);
        }
        return super.dispatchKeyEvent(event);
    }

    @Override public void onBackPressed() {
        if (web != null) web.evaluateJavascript(
            "if(document.getElementById('player').classList.contains('show'))closePlayer();else if(document.getElementById('modal').classList.contains('show'))closeModal();else setPage('Home');", null);
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (web != null) web.destroy();
        super.onDestroy();
    }
}

package com.mystream.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import android.util.Log;

public class MainActivity extends Activity {
    private WebView web;

    private void showLoadError(String message) {
        if (web == null) return;
        String safe = message == null ? "Unknown loading error" : message;
        String html = "<html><meta name='viewport' content='width=device-width, initial-scale=1'><body style='margin:0;background:#080a12;color:#fff;font:16px Arial;padding:28px'><h2>My Stream</h2><p style='color:#ffb4b4'>App screen load nahi ho payi.</p><p style='color:#c5cada'>"+safe.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")+"</p><p style='color:#9ca5ba'>Internet on karke app ko dobara kholiye. Agar yeh message rahe, screenshot bhejiye.</p></body></html>";
        web.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF080A12);
        getWindow().setNavigationBarColor(0xFF080A12);

        web = new WebView(this);
        web.setBackgroundColor(0xFF080A12);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(false);

        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onConsoleMessage(ConsoleMessage message) {
                Log.e("MyStreamWeb", message.message() + " -- line " + message.lineNumber());
                return true;
            }
        });
        web.setWebViewClient(new WebViewClient() {
            @Override public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request.isForMainFrame()) showLoadError(error.getDescription().toString());
            }
        });
        web.setFocusable(true);
        web.setFocusableInTouchMode(true);
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
        web.requestFocus();
    }

    @Override public boolean dispatchKeyEvent(KeyEvent event) {
        return super.dispatchKeyEvent(event);
    }

    @Override public void onBackPressed() {
        if (web != null) web.evaluateJavascript(
            "if(document.getElementById('modal')&&document.getElementById('modal').classList.contains('show'))closeModal();else if(typeof setPage==='function')setPage('Home');", null);
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (web != null) {
            web.stopLoading();
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}
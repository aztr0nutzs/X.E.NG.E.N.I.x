package com.example.xenogenics;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.webkit.WebChromeClient;
import android.webkit.ConsoleMessage;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.webkit.WebViewAssetLoader;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private TextView errorOverlay;
    private final StringBuilder errorBuffer = new StringBuilder();

    @SuppressLint({"SetJavaScriptEnabled"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);
        webView = new WebView(this);
        root.addView(webView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));
        errorOverlay = new TextView(this);
        errorOverlay.setTextColor(0xFF39FF14);
        errorOverlay.setBackgroundColor(0xCC000000);
        errorOverlay.setTextSize(12);
        int pad = (int) (12 * getResources().getDisplayMetrics().density);
        errorOverlay.setPadding(pad, pad, pad, pad);
        errorOverlay.setVisibility(View.GONE);
        root.addView(errorOverlay, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        ));
        setContentView(root);

        // Fullscreen / immersive
        setImmersiveSticky();

        WebSettings ws = webView.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);

        // Performance + sane defaults
        ws.setLoadsImagesAutomatically(true);
        ws.setMediaPlaybackRequiresUserGesture(false);
        ws.setCacheMode(WebSettings.LOAD_NO_CACHE);

        // Asset loading
        ws.setAllowFileAccess(true);
        ws.setAllowContentAccess(true);
        // Allow file:// assets to load HTTPS CDN scripts/styles.
        ws.setAllowFileAccessFromFileURLs(true);
        ws.setAllowUniversalAccessFromFileURLs(true);

        // For modern sites / CDN usage inside WebView
        // (CDNs are https; no cleartext needed)
        ws.setMixedContentMode(WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                if (consoleMessage == null) return super.onConsoleMessage(consoleMessage);
                if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR
                        || (consoleMessage.message() != null && consoleMessage.message().contains("Uncaught"))) {
                    appendError("JS: " + consoleMessage.message()
                            + " (" + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber() + ")");
                }
                return super.onConsoleMessage(consoleMessage);
            }
        });

        // Serve app assets over https://appassets.androidplatform.net to avoid file:// restrictions.
        WebViewAssetLoader assetLoader = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return assetLoader.shouldInterceptRequest(request.getUrl());
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, android.webkit.WebResourceError error) {
                if (request != null && request.isForMainFrame()) {
                    appendError("WEB: " + (error != null ? error.getDescription() : "Unknown error"));
                }
                super.onReceivedError(view, request, error);
            }
        });

        // Ensure stale assets do not reappear between installs.
        webView.clearCache(true);
        webView.clearHistory();

        // Debug toggle (keep off for release)
        if (BuildConfig.DEBUG) {
            WebView.setWebContentsDebuggingEnabled(true);
        }

        // Load local assets entrypoint via appassets https origin.
        webView.loadUrl("https://appassets.androidplatform.net/assets/www/index.html");

        // Android back button logic:
        // If WebView can go back, go back; else exit app.
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override public void handleOnBackPressed() {
                if (webView != null && webView.canGoBack()) {
                    webView.goBack();
                } else {
                    finish();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        setImmersiveSticky();
    }

    private void setImmersiveSticky() {
        View decor = getWindow().getDecorView();
        decor.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }

    private void appendError(String line) {
        if (TextUtils.isEmpty(line)) return;
        if (errorBuffer.length() > 0) errorBuffer.append("\n");
        errorBuffer.append(line);
        if (errorBuffer.length() > 4000) {
            errorBuffer.delete(0, errorBuffer.length() - 4000);
        }
        errorOverlay.setText(errorBuffer.toString());
        errorOverlay.setVisibility(View.VISIBLE);
    }
}

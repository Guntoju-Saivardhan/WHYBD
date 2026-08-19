package com.whybd.app;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.Window;
import android.graphics.Color;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private WebView webView;
    private static final String PREFS = "whybd";
    private static final String STATE = "state";
    private static final String CHANNEL = "whybd_daily";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setStatusBarColor(Color.rgb(9,10,16));
        getWindow().setNavigationBarColor(Color.rgb(9,10,16));

        createChannel();
        scheduleReminderCheck();

        webView = new WebView(this);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setAllowContentAccess(true);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
        s.setMediaPlaybackRequiresUserGesture(true);
        webView.setBackgroundColor(Color.BLACK);
        webView.setWebViewClient(new WebViewClient());
        webView.addJavascriptInterface(new AndroidBridge(this), "Android");
        webView.loadUrl("file:///android_asset/index.html");
        setContentView(webView);

        if (Build.VERSION.SDK_INT >= 33) requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1001);
    }

    private void createChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(new NotificationChannel(CHANNEL, "WHYBD reminders", NotificationManager.IMPORTANCE_DEFAULT));
        }
    }

    private void scheduleReminderCheck() {
        AlarmManager am = (AlarmManager)getSystemService(ALARM_SERVICE);
        Intent i = new Intent(this, ReminderReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(this, 7331, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long first = ((System.currentTimeMillis()/60000)+1)*60000;
        am.setRepeating(AlarmManager.RTC_WAKEUP, first, 60000, pi);
    }

    public static class AndroidBridge {
        private final Context context;
        AndroidBridge(Context c){ context=c.getApplicationContext(); }
        @JavascriptInterface public void saveState(String json){
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(STATE, json).apply();
        }
        @JavascriptInterface public String getState(){
            return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(STATE, null);
        }
        @JavascriptInterface public void syncReminders(String json){ saveState(json); }
        @JavascriptInterface public void notify(String title, String body){
            NotificationHelper.show(context, title, body);
        }
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack(); else super.onBackPressed();
    }
}

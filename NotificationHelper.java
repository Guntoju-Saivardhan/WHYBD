package com.whybd.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

public final class NotificationHelper {
    private static final String CHANNEL="whybd_daily";
    private NotificationHelper(){}
    public static void show(Context context, String title, String body){
        NotificationManager nm=(NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE);
        if(Build.VERSION.SDK_INT>=26) nm.createNotificationChannel(new NotificationChannel(CHANNEL,"WHYBD reminders",NotificationManager.IMPORTANCE_DEFAULT));
        Notification n;
        if(Build.VERSION.SDK_INT>=26) {
            n=new Notification.Builder(context,CHANNEL).setContentTitle(title).setContentText(body).setSmallIcon(android.R.drawable.ic_popup_reminder).setAutoCancel(true).build();
        } else {
            n=new Notification.Builder(context).setContentTitle(title).setContentText(body).setSmallIcon(android.R.drawable.ic_popup_reminder).setAutoCancel(true).build();
        }
        nm.notify((int)(System.currentTimeMillis()%100000), n);
    }
}

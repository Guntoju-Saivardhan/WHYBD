package com.whybd.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReminderReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent){
        try{
            String raw=context.getSharedPreferences("whybd",Context.MODE_PRIVATE).getString("state",null);
            if(raw==null) return;
            JSONObject state=new JSONObject(raw);
            boolean changed=false;

            JSONArray arr=state.optJSONArray("reminders");
            if(arr!=null){
                String hhmm=new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date());
                String today=new SimpleDateFormat("yyyy-MM-dd",Locale.getDefault()).format(new Date());
                for(int i=0;i<arr.length();i++){
                    JSONObject r=arr.getJSONObject(i);
                    if(r.optBoolean("enabled",false) && hhmm.equals(r.optString("time")) && !today.equals(r.optString("lastFiredDate"))){
                        NotificationHelper.show(context,"WHYBD reminder",r.optString("text","Check in with yourself."));
                        r.put("lastFiredDate",today); changed=true;
                    }
                }
            }

            // Hourly (or custom-interval) check-in ping — handled here, natively, so it still
            // fires even when the app is closed or the screen is off. A JS setInterval alone
            // gets frozen by Android as soon as the WebView isn't visible.
            JSONObject checkin=state.optJSONObject("checkin");
            if(checkin!=null && checkin.optBoolean("enabled", true)){
                long intervalMs = Math.max(1, checkin.optInt("intervalMinutes", 60)) * 60000L;
                long lastFired = checkin.optLong("lastFired", 0);
                long now = System.currentTimeMillis();
                if(now - lastFired >= intervalMs){
                    NotificationHelper.show(context, "Time to check in", "Update your activity list — what have you been doing?");
                    checkin.put("lastFired", now);
                    changed=true;
                }
            }

            if(changed) context.getSharedPreferences("whybd",Context.MODE_PRIVATE).edit().putString("state",state.toString()).apply();
        }catch(Exception ignored){}
    }
}

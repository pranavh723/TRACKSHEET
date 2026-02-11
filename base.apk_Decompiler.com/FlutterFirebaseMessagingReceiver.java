package io.flutter.plugins.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.firebase.messaging.t;
import java.util.HashMap;

public class FlutterFirebaseMessagingReceiver extends BroadcastReceiver {
    private static final String TAG = "FLTFireMsgReceiver";
    static HashMap<String, t> notifications = new HashMap<>();

    public void onReceive(Context context, Intent intent) {
        Context context2;
        Log.d(TAG, "broadcast received for message");
        if (ContextHolder.getApplicationContext() == null) {
            if (context.getApplicationContext() != null) {
                context2 = context.getApplicationContext();
            } else {
                context2 = context;
            }
            ContextHolder.setApplicationContext(context2);
        }
        if (intent.getExtras() == null) {
            Log.d(TAG, "broadcast received but intent contained no extras to process RemoteMessage. Operation cancelled.");
            return;
        }
        Bundle extras = intent.getExtras();
        t tVar = new t(extras);
        if (tVar.f() != null) {
            notifications.put(tVar.c(), tVar);
            FlutterFirebaseMessagingStore.getInstance().storeFirebaseMessage(tVar);
        }
        if (FlutterFirebaseMessagingUtils.isApplicationForeground(context)) {
            FlutterFirebaseRemoteMessageLiveData.getInstance().postRemoteMessage(tVar);
            return;
        }
        Intent intent2 = new Intent(context, FlutterFirebaseMessagingBackgroundService.class);
        Parcel obtain = Parcel.obtain();
        boolean z3 = false;
        tVar.writeToParcel(obtain, 0);
        intent2.putExtra("notification", obtain.marshall());
        String string = extras.getString("google.original_priority");
        if (string == null) {
            string = extras.getString("google.priority");
        }
        if ("high".equals(string)) {
            z3 = true;
        } else {
            "normal".equals(string);
        }
        FlutterFirebaseMessagingBackgroundService.enqueueMessageProcessing(context, intent2, z3);
    }
}

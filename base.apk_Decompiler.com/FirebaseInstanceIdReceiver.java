package com.google.firebase.iid;

import B2.C0080w1;
import Q1.b;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import w4.C2801C;

public final class FirebaseInstanceIdReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static SoftReference f18794a;

    /* renamed from: b  reason: collision with root package name */
    public static SoftReference f18795b;

    public static int a(Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.remove("pending_intent");
        } else {
            extras = new Bundle();
        }
        if (Objects.equals(intent.getAction(), "com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
            Intent putExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(extras);
            if (!C2801C.z(putExtras)) {
                return -1;
            }
            C2801C.y(putExtras.getExtras(), "_nd");
            return -1;
        }
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    }

    public final void onReceive(Context context, Intent intent) {
        ExecutorService executorService;
        ExecutorService executorService2;
        if (intent != null) {
            boolean isOrderedBroadcast = isOrderedBroadcast();
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (FirebaseInstanceIdReceiver.class) {
                try {
                    SoftReference softReference = f18794a;
                    if (softReference != null) {
                        executorService = (ExecutorService) softReference.get();
                    } else {
                        executorService = null;
                    }
                    if (executorService == null) {
                        executorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new b("firebase-iid-executor", 1)));
                        f18794a = new SoftReference(executorService);
                    }
                    executorService2 = executorService;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            executorService2.execute(new C0080w1(this, intent, context, isOrderedBroadcast, goAsync));
        }
    }
}

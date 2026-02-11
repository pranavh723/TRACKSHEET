package com.google.firebase.sessions;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.util.Log;
import n5.h;
import o4.C2535b0;

public final class SessionLifecycleService extends Service {

    /* renamed from: r  reason: collision with root package name */
    public final HandlerThread f18941r = new HandlerThread("FirebaseSessions_HandlerThread");

    /* renamed from: s  reason: collision with root package name */
    public C2535b0 f18942s;

    /* renamed from: t  reason: collision with root package name */
    public Messenger f18943t;

    public final IBinder onBind(Intent intent) {
        Messenger messenger;
        if (intent == null) {
            Log.d("SessionLifecycleService", "Service bound with null intent. Ignoring.");
            return null;
        }
        Log.d("SessionLifecycleService", "Service bound to new client on process " + intent.getAction());
        if (Build.VERSION.SDK_INT >= 33) {
            messenger = (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class);
        } else {
            messenger = (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
        }
        if (messenger != null) {
            Message obtain = Message.obtain((Handler) null, 4, 0, 0);
            obtain.replyTo = messenger;
            C2535b0 b0Var = this.f18942s;
            if (b0Var != null) {
                b0Var.sendMessage(obtain);
            }
        }
        Messenger messenger2 = this.f18943t;
        if (messenger2 != null) {
            return messenger2.getBinder();
        }
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = this.f18941r;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        h.d("handlerThread.looper", looper);
        this.f18942s = new C2535b0(looper);
        this.f18943t = new Messenger(this.f18942s);
        Log.d("SessionLifecycleService", "Service created on process " + Process.myPid());
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f18941r.quit();
    }
}

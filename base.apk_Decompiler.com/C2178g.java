package com.google.firebase.messaging;

import G2.i;
import G2.j;
import G2.r;
import Q1.b;
import Q3.C0364b;
import W1.l;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.C2498a;

/* renamed from: com.google.firebase.messaging.g  reason: case insensitive filesystem */
public abstract class C2178g extends Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final String TAG = "EnhancedIntentService";
    private Binder binder;
    final ExecutorService executor;
    private int lastStartId;
    private final Object lock = new Object();
    private int runningTasks = 0;

    public C2178g() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b("Firebase-Messaging-Intent-Handle", 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.executor = Executors.unconfigurableExecutorService(threadPoolExecutor);
    }

    public static i access$000(C2178g gVar, Intent intent) {
        if (gVar.handleIntentOnMainThread(intent)) {
            return W5.b.p((Object) null);
        }
        j jVar = new j();
        gVar.executor.execute(new C0364b(gVar, intent, jVar, 11));
        return jVar.f2110a;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            D.b(intent);
        }
        synchronized (this.lock) {
            try {
                int i6 = this.runningTasks - 1;
                this.runningTasks = i6;
                if (i6 == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Intent getStartCommandIntent(Intent intent);

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Service received bind request");
            }
            if (this.binder == null) {
                this.binder = new E(new l(3, (Object) this));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.binder;
    }

    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    public final int onStartCommand(Intent intent, int i6, int i7) {
        r rVar;
        synchronized (this.lock) {
            this.lastStartId = i7;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            a(intent);
            return 2;
        }
        if (handleIntentOnMainThread(startCommandIntent)) {
            rVar = W5.b.p((Object) null);
        } else {
            j jVar = new j();
            this.executor.execute(new C0364b(this, startCommandIntent, jVar, 11));
            rVar = jVar.f2110a;
        }
        if (rVar.l()) {
            a(intent);
            return 2;
        }
        rVar.c(new C2498a(1), new A1.l(16, this, intent));
        return 3;
    }

    public boolean stopSelfResultHook(int i6) {
        return stopSelfResult(i6);
    }
}

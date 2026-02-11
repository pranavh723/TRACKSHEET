package com.google.android.gms.internal.measurement;

import B2.Q0;
import N0.h;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import i2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.measurement.o0  reason: case insensitive filesystem */
public final class C2089o0 {

    /* renamed from: h  reason: collision with root package name */
    public static volatile C2089o0 f18501h;

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f18502a;

    /* renamed from: b  reason: collision with root package name */
    public final h f18503b = new h(this);

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f18504c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public int f18505d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f18506e;

    /* renamed from: f  reason: collision with root package name */
    public final String f18507f;

    /* renamed from: g  reason: collision with root package name */
    public volatile J f18508g;

    public C2089o0(Context context, Bundle bundle) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C2059i0(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f18502a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        try {
            if (Q0.b(context, Q0.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C2089o0.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f18507f = null;
                    this.f18506e = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f18507f = "fa";
        c(new C2039e0(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C2084n0(this));
        }
    }

    public static C2089o0 e(Context context, Bundle bundle) {
        y.h(context);
        if (f18501h == null) {
            synchronized (C2089o0.class) {
                try {
                    if (f18501h == null) {
                        f18501h = new C2089o0(context, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18501h;
    }

    public final Map a(String str, String str2, boolean z3) {
        G g6 = new G();
        c(new X(this, str, str2, z3, g6));
        Bundle R6 = g6.R(5000);
        if (R6 == null || R6.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(R6.size());
        for (String next : R6.keySet()) {
            Object obj = R6.get(next);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(next, obj);
            }
        }
        return hashMap;
    }

    public final int b(String str) {
        G g6 = new G();
        c(new C2039e0(this, str, g6));
        Integer num = (Integer) G.q1(g6.R(10000), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void c(C2069k0 k0Var) {
        this.f18502a.execute(k0Var);
    }

    public final void d(Exception exc, boolean z3, boolean z6) {
        this.f18506e |= z3;
        if (z3) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z6) {
            c(new C2039e0(this, "Error with data collection. Data lost.", exc));
        }
        Log.w("FA", "Error with data collection. Data lost.", exc);
    }

    public final List f(String str, String str2) {
        G g6 = new G();
        c(new Z(this, str, str2, g6));
        List list = (List) G.q1(g6.R(5000), List.class);
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public final long g() {
        G g6 = new G();
        c(new C2049g0(this, g6, 2));
        Long l5 = (Long) G.q1(g6.R(500), Long.class);
        if (l5 != null) {
            return l5.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i6 = this.f18505d + 1;
        this.f18505d = i6;
        return nextLong + ((long) i6);
    }
}

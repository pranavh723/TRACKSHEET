package com.google.firebase.messaging;

import B1.f;
import B2.C0024d1;
import G2.i;
import G2.r;
import L1.k;
import L5.c;
import M3.d;
import M4.n0;
import Q1.b;
import W1.l;
import a4.C0501b;
import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import b4.e;
import com.google.android.gms.internal.ads.C1739tl;
import e2.C2242b;
import e2.C2244d;
import e2.h;
import e2.m;
import f3.C2274g;
import i2.y;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o3.j;
import w4.C2801C;
import x3.u0;

public class FirebaseMessaging {

    /* renamed from: k  reason: collision with root package name */
    public static final long f18821k = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: l  reason: collision with root package name */
    public static l f18822l;

    /* renamed from: m  reason: collision with root package name */
    public static C0501b f18823m = new j(0);

    /* renamed from: n  reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f18824n;

    /* renamed from: a  reason: collision with root package name */
    public final C2274g f18825a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f18826b;

    /* renamed from: c  reason: collision with root package name */
    public final k f18827c;

    /* renamed from: d  reason: collision with root package name */
    public final i f18828d;

    /* renamed from: e  reason: collision with root package name */
    public final c f18829e;

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f18830f;

    /* renamed from: g  reason: collision with root package name */
    public final ThreadPoolExecutor f18831g;

    /* renamed from: h  reason: collision with root package name */
    public final r f18832h;

    /* renamed from: i  reason: collision with root package name */
    public final C1739tl f18833i;
    public boolean j = false;

    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, L5.c] */
    public FirebaseMessaging(C2274g gVar, C0501b bVar, C0501b bVar2, e eVar, C0501b bVar3, d dVar) {
        C2274g gVar2 = gVar;
        gVar2.a();
        Context context = gVar2.f19463a;
        C1739tl tlVar = new C1739tl(context, 1);
        k kVar = new k(gVar2, tlVar, bVar, bVar2, eVar);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new b("Firebase-Messaging-Task", 1));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new b("Firebase-Messaging-Init", 1));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b("Firebase-Messaging-File-Io", 1));
        f18823m = bVar3;
        this.f18825a = gVar2;
        ? obj = new Object();
        obj.f2780v = this;
        obj.f2777s = dVar;
        this.f18829e = obj;
        gVar2.a();
        Context context2 = gVar2.f19463a;
        this.f18826b = context2;
        C0024d1 d1Var = new C0024d1();
        this.f18833i = tlVar;
        this.f18827c = kVar;
        this.f18828d = new i(newSingleThreadExecutor);
        this.f18830f = scheduledThreadPoolExecutor;
        this.f18831g = threadPoolExecutor;
        gVar2.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(d1Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        scheduledThreadPoolExecutor.execute(new l(this, 0));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new b("Firebase-Messaging-Topics-Io", 1));
        int i6 = A.j;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
        Context context3 = context2;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor4 = scheduledThreadPoolExecutor3;
        r g6 = W5.b.g(scheduledThreadPoolExecutor4, new z(context3, scheduledThreadPoolExecutor3, this, tlVar, kVar));
        this.f18832h = g6;
        g6.e(scheduledThreadPoolExecutor, new m(this, 0));
        scheduledThreadPoolExecutor.execute(new l(this, 1));
    }

    public static void b(Runnable runnable, long j5) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f18824n == null) {
                    f18824n = new ScheduledThreadPoolExecutor(1, new b("TAG", 1));
                }
                f18824n.schedule(runnable, j5, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized FirebaseMessaging c() {
        FirebaseMessaging instance;
        synchronized (FirebaseMessaging.class) {
            instance = getInstance(C2274g.e());
        }
        return instance;
    }

    public static synchronized l d(Context context) {
        l lVar;
        synchronized (FirebaseMessaging.class) {
            try {
                if (f18822l == null) {
                    f18822l = new l(context);
                }
                lVar = f18822l;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return lVar;
    }

    public static synchronized FirebaseMessaging getInstance(C2274g gVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) gVar.c(FirebaseMessaging.class);
            y.i("Firebase Messaging component is not present", firebaseMessaging);
        }
        return firebaseMessaging;
    }

    public final String a() {
        i iVar;
        v f6 = f();
        if (!m(f6)) {
            return f6.f18913a;
        }
        String b6 = C1739tl.b(this.f18825a);
        i iVar2 = this.f18828d;
        synchronized (iVar2) {
            iVar = (i) ((s.e) iVar2.f18866b).get(b6);
            if (iVar == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b6);
                }
                k kVar = this.f18827c;
                iVar = kVar.f(kVar.s(C1739tl.b((C2274g) kVar.f2692t), "*", new Bundle())).n(this.f18831g, new f(this, b6, f6, 12)).g((ExecutorService) iVar2.f18865a, new A1.l(17, iVar2, b6));
                ((s.e) iVar2.f18866b).put(b6, iVar);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + b6);
            }
        }
        try {
            return (String) W5.b.e(iVar);
        } catch (InterruptedException | ExecutionException e4) {
            throw new IOException(e4);
        }
    }

    public final String e() {
        C2274g gVar = this.f18825a;
        gVar.a();
        if ("[DEFAULT]".equals(gVar.f19464b)) {
            return "";
        }
        return gVar.g();
    }

    public final v f() {
        v b6;
        l d6 = d(this.f18826b);
        String e4 = e();
        String b7 = C1739tl.b(this.f18825a);
        synchronized (d6) {
            b6 = v.b(((SharedPreferences) d6.f6343s).getString(l.n(e4, b7), (String) null));
        }
        return b6;
    }

    public final void g() {
        i iVar;
        int i6;
        C2242b bVar = (C2242b) this.f18827c.f2693u;
        if (bVar.f19339c.a() >= 241100000) {
            m g6 = m.g(bVar.f19338b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (g6) {
                i6 = g6.f19369a;
                g6.f19369a = i6 + 1;
            }
            iVar = g6.h(new e2.l(i6, 5, bundle, 1)).f(h.f19352t, C2244d.f19346t);
        } else {
            iVar = W5.b.o(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        iVar.e(this.f18830f, new m(this, 1));
    }

    public final void h(t tVar) {
        if (!TextUtils.isEmpty(tVar.f18903r.getString("google.to"))) {
            Intent intent = new Intent("com.google.android.gcm.intent.SEND");
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            Context context = this.f18826b;
            intent.putExtra("app", PendingIntent.getBroadcast(context, 0, intent2, 67108864));
            intent.setPackage("com.google.android.gms");
            intent.putExtras(tVar.f18903r);
            context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
            return;
        }
        throw new IllegalArgumentException("Missing 'to'");
    }

    public final void i(boolean z3) {
        c cVar = this.f18829e;
        synchronized (cVar) {
            cVar.h();
            n nVar = (n) cVar.f2778t;
            if (nVar != null) {
                ((j) ((d) cVar.f2777s)).c(nVar);
                cVar.f2778t = null;
            }
            C2274g gVar = ((FirebaseMessaging) cVar.f2780v).f18825a;
            gVar.a();
            SharedPreferences.Editor edit = gVar.f19463a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
            edit.putBoolean("auto_init", z3);
            edit.apply();
            if (z3) {
                ((FirebaseMessaging) cVar.f2780v).k();
            }
            cVar.f2779u = Boolean.valueOf(z3);
        }
    }

    public final boolean j() {
        boolean z3;
        boolean z6;
        Context context = this.f18826b;
        u0.n(context);
        if (Build.VERSION.SDK_INT >= 29) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            } else if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "GMS core is set for proxying");
                }
                if (this.f18825a.c(j3.b.class) == null && (!C2801C.p() || f18823m == null)) {
                    return false;
                }
                return true;
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
            return false;
        }
        return false;
    }

    public final void k() {
        if (m(f())) {
            synchronized (this) {
                if (!this.j) {
                    l(0);
                }
            }
        }
    }

    public final synchronized void l(long j5) {
        b(new n0(this, Math.min(Math.max(30, 2 * j5), f18821k)), j5);
        this.j = true;
    }

    public final boolean m(v vVar) {
        if (vVar == null) {
            return true;
        }
        String a6 = this.f18833i.a();
        if (System.currentTimeMillis() > vVar.f18915c + v.f18912d || !a6.equals(vVar.f18914b)) {
            return true;
        }
        return false;
    }
}

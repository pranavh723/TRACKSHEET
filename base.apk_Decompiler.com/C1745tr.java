package com.google.android.gms.internal.ads;

import M1.C0171w0;
import M1.r;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.E1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.tr  reason: case insensitive filesystem */
public final class C1745tr implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f16800r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    public final C1789ur f16801s;

    /* renamed from: t  reason: collision with root package name */
    public String f16802t;

    /* renamed from: u  reason: collision with root package name */
    public int f16803u = 2;

    /* renamed from: v  reason: collision with root package name */
    public String f16804v;

    /* renamed from: w  reason: collision with root package name */
    public C0986cd f16805w;

    /* renamed from: x  reason: collision with root package name */
    public C0171w0 f16806x;

    /* renamed from: y  reason: collision with root package name */
    public ScheduledFuture f16807y;

    /* renamed from: z  reason: collision with root package name */
    public int f16808z = 2;

    public C1745tr(C1789ur urVar) {
        this.f16801s = urVar;
    }

    public final synchronized void a(C1570pr prVar) {
        try {
            if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
                ArrayList arrayList = this.f16800r;
                prVar.i();
                arrayList.add(prVar);
                ScheduledFuture scheduledFuture = this.f16807y;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f16807y = C0724Ed.f9484d.schedule(this, (long) ((Integer) r.f3035d.f3038c.a(H7.z8)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void b(String str) {
        boolean z3;
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                z3 = false;
            } else {
                z3 = Pattern.matches((String) r.f3035d.f3038c.a(H7.A8), str);
            }
            if (z3) {
                this.f16802t = str;
            }
        }
    }

    public final synchronized void c(C0171w0 w0Var) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            this.f16806x = w0Var;
        }
    }

    public final synchronized void d(ArrayList arrayList) {
        try {
            if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
                if (!arrayList.contains("banner")) {
                    if (!arrayList.contains("BANNER")) {
                        if (!arrayList.contains("interstitial")) {
                            if (!arrayList.contains("INTERSTITIAL")) {
                                if (!arrayList.contains("native")) {
                                    if (!arrayList.contains("NATIVE")) {
                                        if (!arrayList.contains("rewarded")) {
                                            if (!arrayList.contains("REWARDED")) {
                                                if (arrayList.contains("app_open_ad")) {
                                                    this.f16808z = 7;
                                                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains("REWARDED_INTERSTITIAL")) {
                                                    this.f16808z = 6;
                                                }
                                            }
                                        }
                                        this.f16808z = 5;
                                    }
                                }
                                this.f16808z = 8;
                            }
                        }
                        this.f16808z = 4;
                    }
                }
                this.f16808z = 3;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void e(String str) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            this.f16804v = str;
        }
    }

    public final synchronized void f(Bundle bundle) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            this.f16803u = E1.Q(bundle);
        }
    }

    public final synchronized void g(C0986cd cdVar) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            this.f16805w = cdVar;
        }
    }

    public final synchronized void h() {
        try {
            if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
                ScheduledFuture scheduledFuture = this.f16807y;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                Iterator it = this.f16800r.iterator();
                while (it.hasNext()) {
                    C1570pr prVar = (C1570pr) it.next();
                    int i6 = this.f16808z;
                    if (i6 != 2) {
                        prVar.f(i6);
                    }
                    if (!TextUtils.isEmpty(this.f16802t)) {
                        prVar.Z(this.f16802t);
                    }
                    if (!TextUtils.isEmpty(this.f16804v) && !prVar.l()) {
                        prVar.H(this.f16804v);
                    }
                    C0986cd cdVar = this.f16805w;
                    if (cdVar != null) {
                        prVar.h(cdVar);
                    } else {
                        C0171w0 w0Var = this.f16806x;
                        if (w0Var != null) {
                            prVar.j(w0Var);
                        }
                    }
                    prVar.e(this.f16803u);
                    this.f16801s.b(prVar.m());
                }
                this.f16800r.clear();
            }
        } finally {
            while (true) {
            }
        }
    }

    public final synchronized void i(int i6) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            this.f16808z = i6;
        }
    }

    public final synchronized void run() {
        h();
    }
}

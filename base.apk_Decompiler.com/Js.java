package com.google.android.gms.internal.ads;

import B2.C0044k0;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import f2.C2267b;
import i2.C2338b;
import i2.C2339c;
import java.util.concurrent.LinkedBlockingQueue;

public final class Js implements C2338b, C2339c {

    /* renamed from: r  reason: collision with root package name */
    public final Ts f10455r;

    /* renamed from: s  reason: collision with root package name */
    public final String f10456s;

    /* renamed from: t  reason: collision with root package name */
    public final String f10457t;

    /* renamed from: u  reason: collision with root package name */
    public final LinkedBlockingQueue f10458u;

    /* renamed from: v  reason: collision with root package name */
    public final HandlerThread f10459v;

    /* renamed from: w  reason: collision with root package name */
    public final C0044k0 f10460w;

    /* renamed from: x  reason: collision with root package name */
    public final long f10461x = System.currentTimeMillis();

    /* renamed from: y  reason: collision with root package name */
    public final int f10462y;

    public Js(Context context, int i6, String str, String str2, C0044k0 k0Var) {
        this.f10456s = str;
        this.f10462y = i6;
        this.f10457t = str2;
        this.f10460w = k0Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.f10459v = handlerThread;
        handlerThread.start();
        Ts ts = new Ts(19621000, context, handlerThread.getLooper(), this, this);
        this.f10455r = ts;
        this.f10458u = new LinkedBlockingQueue();
        ts.n();
    }

    public final void N(C2267b bVar) {
        try {
            b(4012, this.f10461x, (Exception) null);
            this.f10458u.put(new Zs());
        } catch (InterruptedException unused) {
        }
    }

    public final void O(int i6) {
        try {
            b(4011, this.f10461x, (Exception) null);
            this.f10458u.put(new Zs());
        } catch (InterruptedException unused) {
        }
    }

    public final void R() {
        Ws ws;
        long j = this.f10461x;
        HandlerThread handlerThread = this.f10459v;
        try {
            ws = (Ws) this.f10455r.t();
        } catch (DeadObjectException | IllegalStateException unused) {
            ws = null;
        }
        if (ws != null) {
            try {
                Ys ys = new Ys(1, 1, this.f10462y - 1, this.f10456s, this.f10457t);
                Parcel R6 = ws.R();
                F5.c(R6, ys);
                Parcel L12 = ws.L1(R6, 3);
                L12.recycle();
                b(5011, j, (Exception) null);
                this.f10458u.put((Zs) F5.a(L12, Zs.CREATOR));
            } catch (Throwable th) {
                a();
                handlerThread.quit();
                throw th;
            }
            a();
            handlerThread.quit();
        }
    }

    public final void a() {
        Ts ts = this.f10455r;
        if (ts == null) {
            return;
        }
        if (ts.a() || ts.g()) {
            ts.l();
        }
    }

    public final void b(int i6, long j, Exception exc) {
        this.f10460w.m(i6, System.currentTimeMillis() - j, exc);
    }
}

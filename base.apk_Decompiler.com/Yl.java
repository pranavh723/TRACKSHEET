package com.google.android.gms.internal.ads;

import Q1.j;
import android.content.Context;
import android.os.Binder;
import f2.C2267b;
import i2.C2338b;
import i2.C2339c;

public abstract class Yl implements C2338b, C2339c {

    /* renamed from: r  reason: collision with root package name */
    public final C0731Fd f12932r = new C0731Fd();

    /* renamed from: s  reason: collision with root package name */
    public final Object f12933s = new Object();

    /* renamed from: t  reason: collision with root package name */
    public boolean f12934t = false;

    /* renamed from: u  reason: collision with root package name */
    public boolean f12935u = false;

    /* renamed from: v  reason: collision with root package name */
    public C1423mc f12936v;

    /* renamed from: w  reason: collision with root package name */
    public C1629r6 f12937w;

    public static void b(Context context, C0731Fd fd, C1838vw vwVar) {
        if (((Boolean) C1018d8.j.p()).booleanValue() || ((Boolean) C1018d8.f13845h.p()).booleanValue()) {
            fd.a(new C1575pw(0, fd, new B7(context, false)), vwVar);
        }
    }

    public void N(C2267b bVar) {
        j.d("Disconnected from remote ad request service.");
        this.f12932r.c(new Ll(1));
    }

    public final void O(int i6) {
        j.d("Cannot connect to remote service, fallback to local instance.");
    }

    public final void a() {
        synchronized (this.f12933s) {
            try {
                this.f12935u = true;
                if (!this.f12937w.a()) {
                    if (this.f12937w.g()) {
                    }
                    Binder.flushPendingCommands();
                }
                this.f12937w.l();
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

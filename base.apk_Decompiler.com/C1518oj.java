package com.google.android.gms.internal.ads;

import M1.C0169v0;
import M1.C0173x0;
import M1.C0175y0;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.oj  reason: case insensitive filesystem */
public final class C1518oj extends C0169v0 {

    /* renamed from: r  reason: collision with root package name */
    public final Object f15698r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public final C0173x0 f15699s;

    /* renamed from: t  reason: collision with root package name */
    public final C0826Ta f15700t;

    public C1518oj(C0173x0 x0Var, C0826Ta ta) {
        this.f15699s = x0Var;
        this.f15700t = ta;
    }

    public final void V(boolean z3) {
        throw new RemoteException();
    }

    public final boolean a() {
        throw new RemoteException();
    }

    public final float b() {
        throw new RemoteException();
    }

    public final float c() {
        C0826Ta ta = this.f15700t;
        if (ta != null) {
            return ta.f();
        }
        return 0.0f;
    }

    public final void c3(C0175y0 y0Var) {
        synchronized (this.f15698r) {
            try {
                C0173x0 x0Var = this.f15699s;
                if (x0Var != null) {
                    x0Var.c3(y0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0175y0 d() {
        synchronized (this.f15698r) {
            try {
                C0173x0 x0Var = this.f15699s;
                if (x0Var == null) {
                    return null;
                }
                C0175y0 d6 = x0Var.d();
                return d6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final float f() {
        C0826Ta ta = this.f15700t;
        if (ta != null) {
            return ta.g();
        }
        return 0.0f;
    }

    public final int g() {
        throw new RemoteException();
    }

    public final void k() {
        throw new RemoteException();
    }

    public final void l() {
        throw new RemoteException();
    }

    public final void n() {
        throw new RemoteException();
    }

    public final boolean o() {
        throw new RemoteException();
    }

    public final boolean s() {
        throw new RemoteException();
    }
}

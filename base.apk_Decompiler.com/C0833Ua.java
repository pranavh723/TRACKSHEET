package com.google.android.gms.internal.ads;

import M1.C0169v0;
import M1.C0175y0;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.Ua  reason: case insensitive filesystem */
public final class C0833Ua extends C0169v0 {

    /* renamed from: r  reason: collision with root package name */
    public final Object f12170r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public volatile C0175y0 f12171s;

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
        throw new RemoteException();
    }

    public final void c3(C0175y0 y0Var) {
        synchronized (this.f12170r) {
            this.f12171s = y0Var;
        }
    }

    public final C0175y0 d() {
        C0175y0 y0Var;
        synchronized (this.f12170r) {
            y0Var = this.f12171s;
        }
        return y0Var;
    }

    public final float f() {
        throw new RemoteException();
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

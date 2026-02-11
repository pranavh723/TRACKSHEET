package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import b.b;
import com.google.android.gms.internal.measurement.D0;
import java.util.concurrent.atomic.AtomicBoolean;
import r.g;
import r.h;

public final class R7 extends h {

    /* renamed from: s  reason: collision with root package name */
    public final AtomicBoolean f11612s = new AtomicBoolean(false);

    /* renamed from: t  reason: collision with root package name */
    public Context f11613t;

    /* renamed from: u  reason: collision with root package name */
    public Yk f11614u;

    /* renamed from: v  reason: collision with root package name */
    public D0 f11615v;

    /* renamed from: w  reason: collision with root package name */
    public g f11616w;

    public final void a(g gVar) {
        this.f11616w = gVar;
        try {
            ((b) gVar.f21235a).L1();
        } catch (RemoteException unused) {
        }
        this.f11615v = gVar.c(new Q7(this));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        this.f11616w = null;
        this.f11615v = null;
    }
}

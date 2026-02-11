package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

public final class Cy {

    /* renamed from: b  reason: collision with root package name */
    public static final Cy f9244b = new Cy();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f9245a = new AtomicReference(new Qy(new Xr(4)));

    public final synchronized void a(Ny ny) {
        Xr xr = new Xr((Qy) this.f9245a.get());
        xr.b(ny);
        this.f9245a.set(new Qy(xr));
    }

    public final synchronized void b(Sy sy) {
        Xr xr = new Xr((Qy) this.f9245a.get());
        xr.d(sy);
        this.f9245a.set(new Qy(xr));
    }
}

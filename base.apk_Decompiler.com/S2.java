package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

public abstract class S2 {

    /* renamed from: a  reason: collision with root package name */
    public final Unsafe f18231a;

    public S2(Unsafe unsafe) {
        this.f18231a = unsafe;
    }

    public abstract void a(Object obj, long j, byte b6);

    public abstract boolean b(Object obj, long j);

    public abstract void c(Object obj, long j, boolean z3);

    public abstract float d(Object obj, long j);

    public abstract void e(Object obj, long j, float f6);

    public abstract double f(Object obj, long j);

    public abstract void g(Object obj, long j, double d6);
}

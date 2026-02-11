package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class Hv extends C7 {

    /* renamed from: s  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10228s;

    /* renamed from: t  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10229t;

    /* renamed from: u  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10230u;

    /* renamed from: v  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10231v;

    /* renamed from: w  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10232w;

    static {
        Class<Rv> cls = Rv.class;
        f10228s = AtomicReferenceFieldUpdater.newUpdater(cls, Thread.class, "a");
        f10229t = AtomicReferenceFieldUpdater.newUpdater(cls, cls, "b");
        boolean z3 = Sv.f11911u;
        Class<Sv> cls2 = Sv.class;
        f10230u = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "t");
        f10231v = AtomicReferenceFieldUpdater.newUpdater(cls2, Lv.class, "s");
        f10232w = AtomicReferenceFieldUpdater.newUpdater(cls2, Object.class, "r");
    }

    public final Rv C(Sv sv) {
        return (Rv) f10230u.getAndSet(sv, Rv.f11686c);
    }

    public final void Q(Rv rv, Rv rv2) {
        f10229t.lazySet(rv, rv2);
    }

    public final void U(Rv rv, Thread thread) {
        f10228s.lazySet(rv, thread);
    }

    public final boolean e0(Sv sv, Lv lv, Lv lv2) {
        return I7.r(f10231v, sv, lv, lv2);
    }

    public final Lv j(Sv sv) {
        return (Lv) f10231v.getAndSet(sv, Lv.f10749d);
    }

    public final boolean l0(Sv sv, Object obj, Object obj2) {
        return I7.r(f10232w, sv, obj, obj2);
    }

    public final boolean r0(Sv sv, Rv rv, Rv rv2) {
        return I7.r(f10230u, sv, rv, rv2);
    }
}

package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.gms.internal.ads.aw  reason: case insensitive filesystem */
public final class C0916aw extends J7 {

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f13326c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f13327d;

    static {
        J7 j7 = C1005cw.f13756A;
        Class<C1005cw> cls = C1005cw.class;
        f13326c = AtomicReferenceFieldUpdater.newUpdater(cls, Set.class, "y");
        f13327d = AtomicIntegerFieldUpdater.newUpdater(cls, "z");
    }

    public final void E(Zv zv, Set set) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13326c;
            if (!atomicReferenceFieldUpdater.compareAndSet(zv, (Object) null, set)) {
                if (atomicReferenceFieldUpdater.get(zv) != null && atomicReferenceFieldUpdater.get(zv) != null) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final int b(Zv zv) {
        return f13327d.decrementAndGet(zv);
    }
}

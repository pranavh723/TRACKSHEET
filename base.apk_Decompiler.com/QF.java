package com.google.android.gms.internal.ads;

import java.util.Objects;

public final class QF extends MF {

    /* renamed from: e  reason: collision with root package name */
    public static final Object f11495e = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final Object f11496c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f11497d;

    public QF(C1597qa qaVar, Object obj, Object obj2) {
        super(qaVar);
        this.f11496c = obj;
        this.f11497d = obj2;
    }

    public final int a(Object obj) {
        Object obj2;
        if (f11495e.equals(obj) && (obj2 = this.f11497d) != null) {
            obj = obj2;
        }
        return this.f10804b.a(obj);
    }

    public final Q9 d(int i6, Q9 q9, boolean z3) {
        this.f10804b.d(i6, q9, z3);
        Object obj = q9.f11487b;
        int i7 = So.f11890a;
        if (Objects.equals(obj, this.f11497d) && z3) {
            q9.f11487b = f11495e;
        }
        return q9;
    }

    public final C1115fa e(int i6, C1115fa faVar, long j) {
        this.f10804b.e(i6, faVar, j);
        Object obj = faVar.f14142a;
        int i7 = So.f11890a;
        if (Objects.equals(obj, this.f11496c)) {
            faVar.f14142a = C1115fa.f14140m;
        }
        return faVar;
    }

    public final Object f(int i6) {
        Object f6 = this.f10804b.f(i6);
        int i7 = So.f11890a;
        if (Objects.equals(f6, this.f11497d)) {
            return f11495e;
        }
        return f6;
    }
}

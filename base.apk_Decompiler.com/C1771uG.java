package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.uG  reason: case insensitive filesystem */
public final class C1771uG extends C1597qa {

    /* renamed from: g  reason: collision with root package name */
    public static final Object f16918g = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final long f16919b;

    /* renamed from: c  reason: collision with root package name */
    public final long f16920c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f16921d;

    /* renamed from: e  reason: collision with root package name */
    public final B3 f16922e;

    /* renamed from: f  reason: collision with root package name */
    public final H1 f16923f;

    static {
        Ku ku = Mu.f10874s;
        C0960bv bvVar = C0960bv.f13573v;
        List list = Collections.EMPTY_LIST;
        C0960bv bvVar2 = C0960bv.f13573v;
        J2 j22 = J2.f10385a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new X1(uri, bvVar2);
        }
        new C1623r0();
        C1979z4 z4Var = C1979z4.f17939B;
    }

    public C1771uG(long j, long j5, boolean z3, B3 b32, H1 h12) {
        this.f16919b = j;
        this.f16920c = j5;
        this.f16921d = z3;
        b32.getClass();
        this.f16922e = b32;
        this.f16923f = h12;
    }

    public final int a(Object obj) {
        if (f16918g.equals(obj)) {
            return 0;
        }
        return -1;
    }

    public final int b() {
        return 1;
    }

    public final int c() {
        return 1;
    }

    public final Q9 d(int i6, Q9 q9, boolean z3) {
        Object obj;
        C7.m(i6, 1);
        if (z3) {
            obj = f16918g;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        C1410m6 m6Var = C1410m6.f15174b;
        Q9 q92 = q9;
        q92.b((Integer) null, obj2, 0, this.f16919b, false);
        return q92;
    }

    public final C1115fa e(int i6, C1115fa faVar, long j) {
        C7.m(i6, 1);
        Object obj = C1115fa.f14140m;
        C1115fa faVar2 = faVar;
        faVar2.a(this.f16922e, this.f16921d, false, this.f16923f, this.f16920c);
        return faVar2;
    }

    public final Object f(int i6) {
        C7.m(i6, 1);
        return f16918g;
    }
}

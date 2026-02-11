package com.google.android.gms.internal.measurement;

import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;

public final class E2 implements K2 {

    /* renamed from: a  reason: collision with root package name */
    public final V1 f18131a;

    /* renamed from: b  reason: collision with root package name */
    public final C2056h2 f18132b;

    public E2(C2056h2 h2Var, V1 v12) {
        C2056h2 h2Var2 = C2036d2.f18344a;
        this.f18132b = h2Var;
        this.f18131a = v12;
    }

    public final C2066j2 a() {
        V1 v12 = this.f18131a;
        if (v12 instanceof C2066j2) {
            return (C2066j2) ((C2066j2) v12).o(4);
        }
        return ((C2061i2) ((C2066j2) v12).o(5)).d();
    }

    public final void b(Object obj, byte[] bArr, int i6, int i7, C0571d dVar) {
        C2066j2 j2Var = (C2066j2) obj;
        if (j2Var.zzc == O2.f18199f) {
            j2Var.zzc = O2.a();
        }
        throw C0564w.l(obj);
    }

    public final void c(Object obj) {
        this.f18132b.getClass();
        O2 o22 = ((C2066j2) obj).zzc;
        if (o22.f18204e) {
            o22.f18204e = false;
        }
        C2056h2 h2Var = C2036d2.f18344a;
        throw C0564w.l(obj);
    }

    public final int d(C2066j2 j2Var) {
        O2 o22 = j2Var.zzc;
        int i6 = o22.f18203d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < o22.f18200a; i8++) {
            int e02 = C2026b2.e0(8);
            int e03 = C2026b2.e0(o22.f18201b[i8] >>> 3) + C2026b2.e0(16);
            int e04 = C2026b2.e0(24);
            int f6 = ((C2021a2) o22.f18202c[i8]).f();
            i7 += e02 + e02 + e03 + C0564w.u(f6, f6, e04);
        }
        o22.f18203d = i7;
        return i7;
    }

    public final boolean e(C2066j2 j2Var, C2066j2 j2Var2) {
        if (!j2Var.zzc.equals(j2Var2.zzc)) {
            return false;
        }
        return true;
    }

    public final void f(Object obj, Object obj2) {
        L2.b(obj, obj2);
    }

    public final void g(Object obj, C2135x2 x2Var) {
        throw C0564w.l(obj);
    }

    public final int h(C2066j2 j2Var) {
        return j2Var.zzc.hashCode();
    }

    public final boolean i(Object obj) {
        throw C0564w.l(obj);
    }
}

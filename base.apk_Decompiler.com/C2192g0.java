package com.google.protobuf;

import A.d;
import androidx.datastore.preferences.protobuf.C0521k;
import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;

/* renamed from: com.google.protobuf.g0  reason: case insensitive filesystem */
public final class C2192g0 implements C2213r0 {

    /* renamed from: a  reason: collision with root package name */
    public final C2179a f19046a;

    /* renamed from: b  reason: collision with root package name */
    public final C0 f19047b;

    /* renamed from: c  reason: collision with root package name */
    public final C2219v f19048c;

    public C2192g0(C0 c02, C2219v vVar, C2179a aVar) {
        this.f19047b = c02;
        vVar.getClass();
        this.f19048c = vVar;
        this.f19046a = aVar;
    }

    public final void a(Object obj, Object obj2) {
        C2215s0.k(this.f19047b, obj, obj2);
    }

    public final void b(Object obj) {
        this.f19047b.getClass();
        B0 b02 = ((D) obj).unknownFields;
        if (b02.f18958e) {
            b02.f18958e = false;
        }
        this.f19048c.getClass();
        d.o(obj);
        throw null;
    }

    public final boolean c(Object obj) {
        this.f19048c.getClass();
        d.o(obj);
        throw null;
    }

    public final D d() {
        C2179a aVar = this.f19046a;
        if (aVar instanceof D) {
            return ((D) aVar).o();
        }
        return ((B) ((D) aVar).h(5)).c();
    }

    public final int e(D d6) {
        this.f19047b.getClass();
        B0 b02 = d6.unknownFields;
        int i6 = b02.f18957d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < b02.f18954a; i8++) {
            i7 += r.y(3, (C2201l) b02.f18956c[i8]) + r.D(b02.f18955b[i8] >>> 3) + r.C(2) + (r.C(1) * 2);
        }
        b02.f18957d = i7;
        return i7;
    }

    public final void f(Object obj, X x6) {
        this.f19048c.getClass();
        d.o(obj);
        throw null;
    }

    public final boolean g(D d6, D d7) {
        this.f19047b.getClass();
        if (!d6.unknownFields.equals(d7.unknownFields)) {
            return false;
        }
        return true;
    }

    public final void h(Object obj, byte[] bArr, int i6, int i7, C0571d dVar) {
        D d6 = (D) obj;
        if (d6.unknownFields == B0.f18953f) {
            d6.unknownFields = B0.c();
        }
        throw C0564w.l(obj);
    }

    public final int i(D d6) {
        this.f19047b.getClass();
        return d6.unknownFields.hashCode();
    }

    public final void j(Object obj, C0521k kVar, C2218u uVar) {
        this.f19047b.getClass();
        C0.a(obj);
        this.f19048c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}

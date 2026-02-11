package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0521k;
import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;

public final class TB implements C1066eC {

    /* renamed from: a  reason: collision with root package name */
    public final C0976cB f11953a;

    /* renamed from: b  reason: collision with root package name */
    public final C1712t1 f11954b;

    public TB(C1712t1 t1Var, C0976cB cBVar) {
        C1578pz pzVar = C1678sB.f16434a;
        this.f11954b = t1Var;
        this.f11953a = cBVar;
    }

    public final void a(Object obj) {
        this.f11954b.getClass();
        C1198hC hCVar = ((C1942yB) obj).zzt;
        if (hCVar.f14398e) {
            hCVar.f14398e = false;
        }
        C1578pz pzVar = C1678sB.f16434a;
        throw C0564w.l(obj);
    }

    public final C1942yB b() {
        C0976cB cBVar = this.f11953a;
        if (cBVar instanceof C1942yB) {
            return ((C1942yB) cBVar).n();
        }
        return ((C1854wB) ((C1942yB) cBVar).s(5, (C1942yB) null)).c();
    }

    public final void c(Object obj, Object obj2) {
        C1110fC.s(obj, obj2);
    }

    public final int d(C1942yB yBVar) {
        C1198hC hCVar = yBVar.zzt;
        int i6 = hCVar.f14397d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < hCVar.f14394a; i8++) {
            int V6 = C1591qB.V(8);
            int V7 = C1591qB.V(hCVar.f14395b[i8] >>> 3) + C1591qB.V(16);
            int V8 = C1591qB.V(24);
            int h6 = ((C1283jB) hCVar.f14396c[i8]).h();
            i7 += V6 + V6 + V7 + C0564w.h(h6, h6, V8);
        }
        hCVar.f14397d = i7;
        return i7;
    }

    public final int e(C1942yB yBVar) {
        return yBVar.zzt.hashCode();
    }

    public final boolean f(C1942yB yBVar, C1942yB yBVar2) {
        if (!yBVar.zzt.equals(yBVar2.zzt)) {
            return false;
        }
        return true;
    }

    public final boolean g(Object obj) {
        throw C0564w.l(obj);
    }

    public final void h(Object obj, byte[] bArr, int i6, int i7, C0571d dVar) {
        C1942yB yBVar = (C1942yB) obj;
        if (yBVar.zzt == C1198hC.f14393f) {
            yBVar.zzt = C1198hC.b();
        }
        throw C0564w.l(obj);
    }

    public final void i(Object obj, C0521k kVar, C1634rB rBVar) {
        this.f11954b.getClass();
        C1712t1.p(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    public final void j(Object obj, Wt wt) {
        throw C0564w.l(obj);
    }
}

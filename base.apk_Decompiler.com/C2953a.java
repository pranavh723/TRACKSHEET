package z2;

import B2.A;
import B2.C0033g1;
import B2.C0057o1;
import B2.C0068s1;
import B2.C0076v0;
import B2.C0088z0;
import B2.H0;
import B2.Y0;
import B2.Z;
import B2.c2;
import B2.f2;
import N3.W;
import android.os.Bundle;
import android.os.SystemClock;
import i2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import s.j;

/* renamed from: z2.a  reason: case insensitive filesystem */
public final class C2953a extends C2955c {

    /* renamed from: a  reason: collision with root package name */
    public final C0088z0 f23150a;

    /* renamed from: b  reason: collision with root package name */
    public final C0033g1 f23151b;

    public C2953a(C0088z0 z0Var) {
        y.h(z0Var);
        this.f23150a = z0Var;
        C0033g1 g1Var = z0Var.f1394D;
        C0088z0.k(g1Var);
        this.f23151b = g1Var;
    }

    public final List T(String str, String str2) {
        C0033g1 g1Var = this.f23151b;
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        boolean x6 = v0Var.x();
        Z z3 = z0Var.f1414w;
        if (x6) {
            C0088z0.l(z3);
            z3.f910x.f("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        } else if (W.b()) {
            C0088z0.l(z3);
            z3.f910x.f("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            C0076v0 v0Var2 = z0Var.f1415x;
            C0088z0.l(v0Var2);
            v0Var2.B(atomicReference, 5000, "get conditional user properties", new H0(g1Var, atomicReference, str, str2));
            List list = (List) atomicReference.get();
            if (list != null) {
                return f2.f0(list);
            }
            C0088z0.l(z3);
            z3.f910x.g("Timed out waiting for get conditional user properties", (Object) null);
            return new ArrayList();
        }
    }

    public final int W(String str) {
        C0033g1 g1Var = this.f23151b;
        g1Var.getClass();
        y.e(str);
        ((C0088z0) g1Var.f768s).getClass();
        return 25;
    }

    public final void X(String str, String str2, Bundle bundle) {
        C0033g1 g1Var = this.f23151b;
        ((C0088z0) g1Var.f768s).f1392B.getClass();
        g1Var.w(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    public final void Y(String str) {
        C0088z0 z0Var = this.f23150a;
        A a6 = z0Var.E;
        C0088z0.i(a6);
        z0Var.f1392B.getClass();
        a6.s(str, SystemClock.elapsedRealtime());
    }

    public final void Z(String str, String str2, Bundle bundle) {
        C0033g1 g1Var = this.f23150a.f1394D;
        C0088z0.k(g1Var);
        g1Var.F(str, str2, bundle);
    }

    public final void a0(Bundle bundle) {
        C0033g1 g1Var = this.f23151b;
        ((C0088z0) g1Var.f768s).f1392B.getClass();
        g1Var.E(bundle, System.currentTimeMillis());
    }

    public final void b0(String str) {
        C0088z0 z0Var = this.f23150a;
        A a6 = z0Var.E;
        C0088z0.i(a6);
        z0Var.f1392B.getClass();
        a6.t(str, SystemClock.elapsedRealtime());
    }

    /* JADX WARNING: type inference failed for: r9v2, types: [java.util.Map, s.j] */
    public final Map c0(String str, String str2, boolean z3) {
        C0033g1 g1Var = this.f23151b;
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        boolean x6 = v0Var.x();
        Z z6 = z0Var.f1414w;
        if (x6) {
            C0088z0.l(z6);
            z6.f910x.f("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        } else if (W.b()) {
            C0088z0.l(z6);
            z6.f910x.f("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        } else {
            AtomicReference atomicReference = new AtomicReference();
            C0076v0 v0Var2 = z0Var.f1415x;
            C0088z0.l(v0Var2);
            boolean z7 = z3;
            Y0 y02 = new Y0(g1Var, atomicReference, str, str2, z7);
            AtomicReference atomicReference2 = atomicReference;
            boolean z8 = z7;
            v0Var2.B(atomicReference2, 5000, "get user properties", y02);
            List<c2> list = (List) atomicReference2.get();
            if (list == null) {
                C0088z0.l(z6);
                z6.f910x.g("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z8));
                return Collections.EMPTY_MAP;
            }
            ? jVar = new j(list.size());
            for (c2 c2Var : list) {
                Object b6 = c2Var.b();
                if (b6 != null) {
                    jVar.put(c2Var.f1007s, b6);
                }
            }
            return jVar;
        }
    }

    public final String d() {
        C0068s1 s1Var = ((C0088z0) this.f23151b.f768s).f1393C;
        C0088z0.k(s1Var);
        C0057o1 o1Var = s1Var.f1317u;
        if (o1Var != null) {
            return o1Var.f1265b;
        }
        return null;
    }

    public final String g() {
        C0068s1 s1Var = ((C0088z0) this.f23151b.f768s).f1393C;
        C0088z0.k(s1Var);
        C0057o1 o1Var = s1Var.f1317u;
        if (o1Var != null) {
            return o1Var.f1264a;
        }
        return null;
    }

    public final String i() {
        return (String) this.f23151b.f1110y.get();
    }

    public final String k() {
        return (String) this.f23151b.f1110y.get();
    }

    public final long l() {
        f2 f2Var = this.f23150a.f1417z;
        C0088z0.j(f2Var);
        return f2Var.m0();
    }
}

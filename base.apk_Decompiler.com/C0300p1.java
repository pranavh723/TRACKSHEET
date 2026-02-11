package O4;

import M4.C0181d;
import M4.C0188k;
import M4.C0199w;
import M4.H;
import M4.I;
import M4.J;
import M4.M;
import M4.k0;
import V4.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* renamed from: O4.p1  reason: case insensitive filesystem */
public final class C0300p1 extends M {

    /* renamed from: f  reason: collision with root package name */
    public final C0181d f4209f;

    /* renamed from: g  reason: collision with root package name */
    public C0199w f4210g;

    /* renamed from: h  reason: collision with root package name */
    public C0188k f4211h = C0188k.f3167u;

    public C0300p1(C0181d dVar) {
        this.f4209f = dVar;
    }

    public final k0 a(J j) {
        Boolean bool;
        List list = j.f3071a;
        if (list.isEmpty()) {
            k0 k0Var = k0.f3179n;
            k0 g6 = k0Var.g("NameResolver returned no usable address. addrs=" + list + ", attrs=" + j.f3072b);
            c(g6);
            return g6;
        }
        Object obj = j.f3073c;
        if ((obj instanceof C0294n1) && (bool = ((C0294n1) obj).f4195a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, new Random());
            list = arrayList;
        }
        C0199w wVar = this.f4210g;
        if (wVar == null) {
            H c2 = H.c();
            c2.d(list);
            H h6 = new H(c2.f3063b, c2.f3064c, c2.f3065d);
            C0181d dVar = this.f4209f;
            C0199w h7 = dVar.h(h6);
            h7.o(new C0291m1(this, h7));
            this.f4210g = h7;
            C0188k kVar = C0188k.f3164r;
            C0297o1 o1Var = new C0297o1(I.b(h7, (r) null));
            this.f4211h = kVar;
            dVar.t(kVar, o1Var);
            h7.m();
        } else {
            wVar.p(list);
        }
        return k0.f3171e;
    }

    public final void c(k0 k0Var) {
        C0199w wVar = this.f4210g;
        if (wVar != null) {
            wVar.n();
            this.f4210g = null;
        }
        C0188k kVar = C0188k.f3166t;
        C0297o1 o1Var = new C0297o1(I.a(k0Var));
        this.f4211h = kVar;
        this.f4209f.t(kVar, o1Var);
    }

    public final void e() {
        C0199w wVar = this.f4210g;
        if (wVar != null) {
            wVar.m();
        }
    }

    public final void f() {
        C0199w wVar = this.f4210g;
        if (wVar != null) {
            wVar.n();
        }
    }
}

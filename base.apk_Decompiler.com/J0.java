package B2;

import N2.c;
import N3.W;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.google.android.gms.internal.ads.C0724Ed;
import i2.y;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import m2.C2399a;
import u0.k;
import u0.q;

public abstract class J0 implements L0 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f767r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f768s;

    public J0(C0088z0 z0Var) {
        this.f767r = 0;
        y.h(z0Var);
        this.f768s = z0Var;
    }

    public static J0 g(q qVar, int i6) {
        if (i6 == 0) {
            return new k(qVar, 0);
        }
        if (i6 == 1) {
            return new k(qVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public Z a() {
        throw null;
    }

    public C0076v0 c() {
        throw null;
    }

    public Context d() {
        throw null;
    }

    public C2399a e() {
        throw null;
    }

    public W f() {
        throw null;
    }

    public abstract int h(View view);

    public abstract int i(View view);

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract void m();

    public abstract void n();

    public void o(Object obj, boolean z3) {
        Set set = (Set) this.f768s;
        int size = set.size();
        if (z3) {
            set.add(obj);
            if (size == 0) {
                m();
            }
        } else if (set.remove(obj) && size == 1) {
            n();
        }
    }

    public abstract void p();

    public c q() {
        return C0724Ed.f9481a.a((C0026e0) this.f768s);
    }

    public void r() {
        C0076v0 v0Var = ((C0088z0) this.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
    }

    public String toString() {
        switch (this.f767r) {
            case 1:
                return (String) this.f768s;
            default:
                return super.toString();
        }
    }

    public J0(int i6) {
        this.f767r = i6;
        switch (i6) {
            case 3:
                this.f768s = new C0026e0(27, (Object) this);
                return;
            default:
                this.f768s = Collections.newSetFromMap(new IdentityHashMap());
                return;
        }
    }

    public J0(q qVar) {
        this.f767r = 4;
        new Rect();
        this.f768s = qVar;
    }

    public J0(String str) {
        this.f767r = 1;
        this.f768s = str;
    }
}

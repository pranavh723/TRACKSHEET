package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.st  reason: case insensitive filesystem */
public abstract class C1703st implements Xu {

    /* renamed from: r  reason: collision with root package name */
    public final boolean f16648r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f16649s = new ArrayList(1);

    /* renamed from: t  reason: collision with root package name */
    public int f16650t;

    /* renamed from: u  reason: collision with root package name */
    public Dw f16651u;

    public C1703st(boolean z3) {
        this.f16648r = z3;
    }

    public /* synthetic */ Map b() {
        return Collections.EMPTY_MAP;
    }

    public final void d(C1810vB vBVar) {
        vBVar.getClass();
        ArrayList arrayList = this.f16649s;
        if (!arrayList.contains(vBVar)) {
            arrayList.add(vBVar);
            this.f16650t++;
        }
    }

    public final void f() {
        Dw dw = this.f16651u;
        int i6 = So.f11890a;
        for (int i7 = 0; i7 < this.f16650t; i7++) {
            ((C1810vB) this.f16649s.get(i7)).e(dw, this.f16648r);
        }
        this.f16651u = null;
    }

    public final void g(Dw dw) {
        for (int i6 = 0; i6 < this.f16650t; i6++) {
            ((C1810vB) this.f16649s.get(i6)).getClass();
        }
    }

    public final void k(Dw dw) {
        this.f16651u = dw;
        for (int i6 = 0; i6 < this.f16650t; i6++) {
            ((C1810vB) this.f16649s.get(i6)).g(this, dw, this.f16648r);
        }
    }

    public final void w(int i6) {
        Dw dw = this.f16651u;
        int i7 = So.f11890a;
        for (int i8 = 0; i8 < this.f16650t; i8++) {
            ((C1810vB) this.f16649s.get(i8)).j(dw, this.f16648r, i6);
        }
    }
}

package x;

import java.util.ArrayList;
import v.C2714b;
import v.C2715c;
import v.C2717e;
import v.C2718f;

/* renamed from: x.f  reason: case insensitive filesystem */
public final class C2850f extends C2848d {

    /* renamed from: p0  reason: collision with root package name */
    public float f22494p0 = -1.0f;

    /* renamed from: q0  reason: collision with root package name */
    public int f22495q0 = -1;

    /* renamed from: r0  reason: collision with root package name */
    public int f22496r0 = -1;

    /* renamed from: s0  reason: collision with root package name */
    public C2847c f22497s0 = this.I;

    /* renamed from: t0  reason: collision with root package name */
    public int f22498t0;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f22499u0;

    public C2850f() {
        this.f22498t0 = 0;
        this.f22425Q.clear();
        this.f22425Q.add(this.f22497s0);
        int length = this.f22424P.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f22424P[i6] = this.f22497s0;
        }
    }

    public final void M(C2715c cVar, boolean z3) {
        if (this.f22427S != null) {
            C2847c cVar2 = this.f22497s0;
            cVar.getClass();
            int n6 = C2715c.n(cVar2);
            if (this.f22498t0 == 1) {
                this.f22431X = n6;
                this.f22432Y = 0;
                H(this.f22427S.i());
                K(0);
                return;
            }
            this.f22431X = 0;
            this.f22432Y = n6;
            K(this.f22427S.o());
            H(0);
        }
    }

    public final void N(int i6) {
        this.f22497s0.i(i6);
        this.f22499u0 = true;
    }

    public final void O(int i6) {
        if (this.f22498t0 != i6) {
            this.f22498t0 = i6;
            ArrayList arrayList = this.f22425Q;
            arrayList.clear();
            if (this.f22498t0 == 1) {
                this.f22497s0 = this.f22417H;
            } else {
                this.f22497s0 = this.I;
            }
            arrayList.add(this.f22497s0);
            C2847c[] cVarArr = this.f22424P;
            int length = cVarArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                cVarArr[i7] = this.f22497s0;
            }
        }
    }

    public final void b(C2715c cVar, boolean z3) {
        boolean z6;
        C2849e eVar = (C2849e) this.f22427S;
        if (eVar != null) {
            C2847c g6 = eVar.g(2);
            C2847c g7 = eVar.g(4);
            C2848d dVar = this.f22427S;
            boolean z7 = true;
            if (dVar == null || dVar.f22460o0[0] != 2) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (this.f22498t0 == 0) {
                g6 = eVar.g(3);
                g7 = eVar.g(5);
                C2848d dVar2 = this.f22427S;
                if (dVar2 == null || dVar2.f22460o0[1] != 2) {
                    z7 = false;
                }
                z6 = z7;
            }
            if (this.f22499u0) {
                C2847c cVar2 = this.f22497s0;
                if (cVar2.f22404c) {
                    C2718f k5 = cVar.k(cVar2);
                    cVar.d(k5, this.f22497s0.c());
                    if (this.f22495q0 != -1) {
                        if (z6) {
                            cVar.f(cVar.k(g7), k5, 0, 5);
                        }
                    } else if (this.f22496r0 != -1 && z6) {
                        C2718f k6 = cVar.k(g7);
                        cVar.f(k5, cVar.k(g6), 0, 5);
                        cVar.f(k6, k5, 0, 5);
                    }
                    this.f22499u0 = false;
                    return;
                }
            }
            if (this.f22495q0 != -1) {
                C2718f k7 = cVar.k(this.f22497s0);
                cVar.e(k7, cVar.k(g6), this.f22495q0, 8);
                if (z6) {
                    cVar.f(cVar.k(g7), k7, 0, 5);
                }
            } else if (this.f22496r0 != -1) {
                C2718f k8 = cVar.k(this.f22497s0);
                C2718f k9 = cVar.k(g7);
                cVar.e(k8, k9, -this.f22496r0, 8);
                if (z6) {
                    cVar.f(k8, cVar.k(g6), 0, 5);
                    cVar.f(k9, k8, 0, 5);
                }
            } else if (this.f22494p0 != -1.0f) {
                C2718f k10 = cVar.k(this.f22497s0);
                C2718f k11 = cVar.k(g7);
                float f6 = this.f22494p0;
                C2714b l5 = cVar.l();
                l5.f21874d.g(k10, -1.0f);
                l5.f21874d.g(k11, f6);
                cVar.c(l5);
            }
        }
    }

    public final boolean c() {
        return true;
    }

    public final C2847c g(int i6) {
        int d6 = C2717e.d(i6);
        if (d6 != 1) {
            if (d6 != 2) {
                if (d6 != 3) {
                    if (d6 != 4) {
                        return null;
                    }
                }
            }
            if (this.f22498t0 == 0) {
                return this.f22497s0;
            }
            return null;
        }
        if (this.f22498t0 == 1) {
            return this.f22497s0;
        }
        return null;
    }

    public final boolean y() {
        return this.f22499u0;
    }

    public final boolean z() {
        return this.f22499u0;
    }
}

package x;

import java.util.ArrayList;
import n.C2477s;
import v.C2714b;
import v.C2715c;
import v.C2717e;
import v.C2718f;
import y.g;
import y.m;

/* renamed from: x.a  reason: case insensitive filesystem */
public final class C2845a extends C2848d {

    /* renamed from: p0  reason: collision with root package name */
    public C2848d[] f22380p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f22381q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f22382r0;

    /* renamed from: s0  reason: collision with root package name */
    public boolean f22383s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f22384t0;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f22385u0;

    public final void N(int i6, ArrayList arrayList, m mVar) {
        for (int i7 = 0; i7 < this.f22381q0; i7++) {
            C2848d dVar = this.f22380p0[i7];
            ArrayList arrayList2 = mVar.f23102a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i8 = 0; i8 < this.f22381q0; i8++) {
            g.b(this.f22380p0[i8], i6, arrayList, mVar);
        }
    }

    public final boolean O() {
        int i6;
        int i7;
        int i8;
        boolean z3 = true;
        int i9 = 0;
        while (true) {
            i6 = this.f22381q0;
            if (i9 >= i6) {
                break;
            }
            C2848d dVar = this.f22380p0[i9];
            if ((this.f22383s0 || dVar.c()) && ((((i7 = this.f22382r0) == 0 || i7 == 1) && !dVar.y()) || (((i8 = this.f22382r0) == 2 || i8 == 3) && !dVar.z()))) {
                z3 = false;
            }
            i9++;
        }
        if (!z3 || i6 <= 0) {
            return false;
        }
        int i10 = 0;
        boolean z6 = false;
        for (int i11 = 0; i11 < this.f22381q0; i11++) {
            C2848d dVar2 = this.f22380p0[i11];
            if (this.f22383s0 || dVar2.c()) {
                if (!z6) {
                    int i12 = this.f22382r0;
                    if (i12 == 0) {
                        i10 = dVar2.g(2).c();
                    } else if (i12 == 1) {
                        i10 = dVar2.g(4).c();
                    } else if (i12 == 2) {
                        i10 = dVar2.g(3).c();
                    } else if (i12 == 3) {
                        i10 = dVar2.g(5).c();
                    }
                    z6 = true;
                }
                int i13 = this.f22382r0;
                if (i13 == 0) {
                    i10 = Math.min(i10, dVar2.g(2).c());
                } else if (i13 == 1) {
                    i10 = Math.max(i10, dVar2.g(4).c());
                } else if (i13 == 2) {
                    i10 = Math.min(i10, dVar2.g(3).c());
                } else if (i13 == 3) {
                    i10 = Math.max(i10, dVar2.g(5).c());
                }
            }
        }
        int i14 = i10 + this.f22384t0;
        int i15 = this.f22382r0;
        if (i15 == 0 || i15 == 1) {
            F(i14, i14);
        } else {
            G(i14, i14);
        }
        this.f22385u0 = true;
        return true;
    }

    public final int P() {
        int i6 = this.f22382r0;
        if (i6 == 0 || i6 == 1) {
            return 0;
        }
        if (i6 == 2 || i6 == 3) {
            return 1;
        }
        return -1;
    }

    public final void b(C2715c cVar, boolean z3) {
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        int i7;
        int i8;
        int i9;
        C2715c cVar2 = cVar;
        C2847c[] cVarArr = this.f22424P;
        C2847c cVar3 = this.f22417H;
        cVarArr[0] = cVar3;
        C2847c cVar4 = this.I;
        int i10 = 2;
        cVarArr[2] = cVar4;
        C2847c cVar5 = this.f22418J;
        cVarArr[1] = cVar5;
        C2847c cVar6 = this.f22419K;
        cVarArr[3] = cVar6;
        for (C2847c cVar7 : cVarArr) {
            cVar7.f22410i = cVar2.k(cVar7);
        }
        int i11 = this.f22382r0;
        if (i11 >= 0 && i11 < 4) {
            C2847c cVar8 = cVarArr[i11];
            if (!this.f22385u0) {
                O();
            }
            if (this.f22385u0) {
                this.f22385u0 = false;
                int i12 = this.f22382r0;
                if (i12 == 0 || i12 == 1) {
                    cVar2.d(cVar3.f22410i, this.f22431X);
                    cVar2.d(cVar5.f22410i, this.f22431X);
                } else if (i12 == 2 || i12 == 3) {
                    cVar2.d(cVar4.f22410i, this.f22432Y);
                    cVar2.d(cVar6.f22410i, this.f22432Y);
                }
            } else {
                int i13 = 0;
                while (true) {
                    if (i13 >= this.f22381q0) {
                        z6 = false;
                        break;
                    }
                    C2848d dVar = this.f22380p0[i13];
                    if ((this.f22383s0 || dVar.c()) && ((((i9 = this.f22382r0) == 0 || i9 == 1) && dVar.f22460o0[0] == 3 && dVar.f22417H.f22407f != null && dVar.f22418J.f22407f != null) || ((i9 == 2 || i9 == 3) && dVar.f22460o0[1] == 3 && dVar.I.f22407f != null && dVar.f22419K.f22407f != null))) {
                        z6 = true;
                    } else {
                        i13++;
                    }
                }
                if (cVar3.e() || cVar5.e()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (cVar4.e() || cVar6.e()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z6 || (((i8 = this.f22382r0) != 0 || !z7) && ((i8 != 2 || !z8) && ((i8 != 1 || !z7) && (i8 != 3 || !z8))))) {
                    i6 = 4;
                } else {
                    i6 = 5;
                }
                int i14 = 0;
                while (i14 < this.f22381q0) {
                    C2848d dVar2 = this.f22380p0[i14];
                    if (this.f22383s0 || dVar2.c()) {
                        C2718f k5 = cVar2.k(dVar2.f22424P[this.f22382r0]);
                        int i15 = this.f22382r0;
                        C2847c cVar9 = dVar2.f22424P[i15];
                        cVar9.f22410i = k5;
                        C2847c cVar10 = cVar9.f22407f;
                        if (cVar10 == null || cVar10.f22405d != this) {
                            i7 = 0;
                        } else {
                            i7 = cVar9.f22408g;
                        }
                        if (i15 == 0 || i15 == i10) {
                            C2714b l5 = cVar2.l();
                            C2718f m6 = cVar2.m();
                            m6.f21903u = 0;
                            l5.c(cVar8.f22410i, k5, m6, this.f22384t0 - i7);
                            cVar2.c(l5);
                        } else {
                            C2714b l6 = cVar2.l();
                            C2718f m7 = cVar2.m();
                            m7.f21903u = 0;
                            l6.b(cVar8.f22410i, k5, m7, this.f22384t0 + i7);
                            cVar2.c(l6);
                        }
                        cVar2.e(cVar8.f22410i, k5, this.f22384t0 + i7, i6);
                    }
                    i14++;
                    i10 = 2;
                }
                int i16 = this.f22382r0;
                if (i16 == 0) {
                    cVar2.e(cVar5.f22410i, cVar3.f22410i, 0, 8);
                    cVar2.e(cVar3.f22410i, this.f22427S.f22418J.f22410i, 0, 4);
                    cVar2.e(cVar3.f22410i, this.f22427S.f22417H.f22410i, 0, 0);
                } else if (i16 == 1) {
                    cVar2.e(cVar3.f22410i, cVar5.f22410i, 0, 8);
                    cVar2.e(cVar3.f22410i, this.f22427S.f22417H.f22410i, 0, 4);
                    cVar2.e(cVar3.f22410i, this.f22427S.f22418J.f22410i, 0, 0);
                } else if (i16 == 2) {
                    cVar2.e(cVar6.f22410i, cVar4.f22410i, 0, 8);
                    cVar2.e(cVar4.f22410i, this.f22427S.f22419K.f22410i, 0, 4);
                    cVar2.e(cVar4.f22410i, this.f22427S.I.f22410i, 0, 0);
                } else if (i16 == 3) {
                    cVar2.e(cVar4.f22410i, cVar6.f22410i, 0, 8);
                    cVar2.e(cVar4.f22410i, this.f22427S.I.f22410i, 0, 4);
                    cVar2.e(cVar4.f22410i, this.f22427S.f22419K.f22410i, 0, 0);
                }
            }
        }
    }

    public final boolean c() {
        return true;
    }

    public final String toString() {
        String h6 = C2477s.h(new StringBuilder("[Barrier] "), this.f22447g0, " {");
        for (int i6 = 0; i6 < this.f22381q0; i6++) {
            C2848d dVar = this.f22380p0[i6];
            if (i6 > 0) {
                h6 = C2477s.d(h6, ", ");
            }
            StringBuilder c2 = C2717e.c(h6);
            c2.append(dVar.f22447g0);
            h6 = c2.toString();
        }
        return C2477s.d(h6, "}");
    }

    public final boolean y() {
        return this.f22385u0;
    }

    public final boolean z() {
        return this.f22385u0;
    }
}

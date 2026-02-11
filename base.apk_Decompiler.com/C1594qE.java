package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.qE  reason: case insensitive filesystem */
public final class C1594qE extends C1597qa {

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f16056k = 0;

    /* renamed from: b  reason: collision with root package name */
    public final int f16057b;

    /* renamed from: c  reason: collision with root package name */
    public final C1727tG f16058c;

    /* renamed from: d  reason: collision with root package name */
    public final int f16059d;

    /* renamed from: e  reason: collision with root package name */
    public final int f16060e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f16061f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f16062g;

    /* renamed from: h  reason: collision with root package name */
    public final C1597qa[] f16063h;

    /* renamed from: i  reason: collision with root package name */
    public final Object[] f16064i;
    public final HashMap j;

    public C1594qE(C1597qa[] qaVarArr, Object[] objArr, C1727tG tGVar) {
        this.f16058c = tGVar;
        this.f16057b = tGVar.f16713b.length;
        this.f16063h = qaVarArr;
        int length = qaVarArr.length;
        this.f16061f = new int[length];
        this.f16062g = new int[length];
        this.f16064i = objArr;
        this.j = new HashMap();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < qaVarArr.length) {
            C1597qa qaVar = qaVarArr[i6];
            this.f16063h[i9] = qaVar;
            this.f16062g[i9] = i7;
            this.f16061f[i9] = i8;
            i7 += qaVar.c();
            i8 += this.f16063h[i9].b();
            this.j.put(objArr[i9], Integer.valueOf(i9));
            i6++;
            i9++;
        }
        this.f16059d = i7;
        this.f16060e = i8;
    }

    public final int a(Object obj) {
        int i6;
        int a6;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            if (num == null) {
                i6 = -1;
            } else {
                i6 = num.intValue();
            }
            if (!(i6 == -1 || (a6 = this.f16063h[i6].a(obj3)) == -1)) {
                return this.f16061f[i6] + a6;
            }
        }
        return -1;
    }

    public final int b() {
        return this.f16060e;
    }

    public final int c() {
        return this.f16059d;
    }

    public final Q9 d(int i6, Q9 q9, boolean z3) {
        int[] iArr = this.f16061f;
        int j5 = So.j(iArr, i6 + 1, false, false);
        int i7 = this.f16062g[j5];
        this.f16063h[j5].d(i6 - iArr[j5], q9, z3);
        q9.f11488c += i7;
        if (z3) {
            Object obj = this.f16064i[j5];
            Object obj2 = q9.f11487b;
            obj2.getClass();
            q9.f11487b = Pair.create(obj, obj2);
        }
        return q9;
    }

    public final C1115fa e(int i6, C1115fa faVar, long j5) {
        int[] iArr = this.f16062g;
        int j6 = So.j(iArr, i6 + 1, false, false);
        int i7 = iArr[j6];
        int i8 = this.f16061f[j6];
        this.f16063h[j6].e(i6 - i7, faVar, j5);
        Object obj = this.f16064i[j6];
        if (!C1115fa.f14140m.equals(faVar.f14142a)) {
            obj = Pair.create(obj, faVar.f14142a);
        }
        faVar.f14142a = obj;
        faVar.f14151k += i8;
        faVar.f14152l += i8;
        return faVar;
    }

    public final Object f(int i6) {
        int[] iArr = this.f16061f;
        int j5 = So.j(iArr, i6 + 1, false, false);
        return Pair.create(this.f16064i[j5], this.f16063h[j5].f(i6 - iArr[j5]));
    }

    public final int g(boolean z3) {
        if (this.f16057b == 0) {
            return -1;
        }
        int i6 = 0;
        if (z3) {
            int[] iArr = this.f16058c.f16713b;
            if (iArr.length > 0) {
                i6 = iArr[0];
            } else {
                i6 = -1;
            }
        }
        do {
            C1597qa[] qaVarArr = this.f16063h;
            if (qaVarArr[i6].o()) {
                i6 = p(i6, z3);
            } else {
                return qaVarArr[i6].g(z3) + this.f16062g[i6];
            }
        } while (i6 != -1);
        return -1;
    }

    public final int h(boolean z3) {
        int i6;
        int i7 = this.f16057b;
        if (i7 != 0) {
            if (z3) {
                int[] iArr = this.f16058c.f16713b;
                int length = iArr.length;
                if (length > 0) {
                    i6 = iArr[length - 1];
                } else {
                    i6 = -1;
                }
            } else {
                i6 = i7 - 1;
            }
            do {
                C1597qa[] qaVarArr = this.f16063h;
                if (qaVarArr[i6].o()) {
                    i6 = q(i6, z3);
                } else {
                    return qaVarArr[i6].h(z3) + this.f16062g[i6];
                }
            } while (i6 != -1);
        }
        return -1;
    }

    public final int j(int i6, boolean z3, int i7) {
        int[] iArr = this.f16062g;
        int i8 = 0;
        int j5 = So.j(iArr, i6 + 1, false, false);
        int i9 = iArr[j5];
        C1597qa[] qaVarArr = this.f16063h;
        C1597qa qaVar = qaVarArr[j5];
        int i10 = i6 - i9;
        if (i7 != 2) {
            i8 = i7;
        }
        int j6 = qaVar.j(i10, z3, i8);
        if (j6 != -1) {
            return i9 + j6;
        }
        int p6 = p(j5, z3);
        while (p6 != -1 && qaVarArr[p6].o()) {
            p6 = p(p6, z3);
        }
        if (p6 != -1) {
            return qaVarArr[p6].g(z3) + iArr[p6];
        } else if (i7 == 2) {
            return g(z3);
        } else {
            return -1;
        }
    }

    public final int k(int i6) {
        int[] iArr = this.f16062g;
        int j5 = So.j(iArr, i6 + 1, false, false);
        int i7 = iArr[j5];
        C1597qa[] qaVarArr = this.f16063h;
        int k5 = qaVarArr[j5].k(i6 - i7);
        if (k5 != -1) {
            return i7 + k5;
        }
        int q6 = q(j5, false);
        while (q6 != -1 && qaVarArr[q6].o()) {
            q6 = q(q6, false);
        }
        if (q6 == -1) {
            return -1;
        }
        return qaVarArr[q6].h(false) + iArr[q6];
    }

    public final Q9 n(Object obj, Q9 q9) {
        int i6;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        if (num == null) {
            i6 = -1;
        } else {
            i6 = num.intValue();
        }
        int i7 = this.f16062g[i6];
        this.f16063h[i6].n(obj3, q9);
        q9.f11488c += i7;
        q9.f11487b = obj;
        return q9;
    }

    public final int p(int i6, boolean z3) {
        if (z3) {
            C1727tG tGVar = this.f16058c;
            int i7 = tGVar.f16714c[i6] + 1;
            int[] iArr = tGVar.f16713b;
            if (i7 < iArr.length) {
                return iArr[i7];
            }
            return -1;
        } else if (i6 >= this.f16057b - 1) {
            return -1;
        } else {
            return i6 + 1;
        }
    }

    public final int q(int i6, boolean z3) {
        if (z3) {
            C1727tG tGVar = this.f16058c;
            int i7 = tGVar.f16714c[i6] - 1;
            if (i7 >= 0) {
                return tGVar.f16713b[i7];
            }
            return -1;
        } else if (i6 <= 0) {
            return -1;
        } else {
            return i6 - 1;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1594qE(java.util.List r7, com.google.android.gms.internal.ads.C1727tG r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            com.google.android.gms.internal.ads.qa[] r0 = new com.google.android.gms.internal.ads.C1597qa[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        L_0x000c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0022
            java.lang.Object r4 = r1.next()
            com.google.android.gms.internal.ads.dE r4 = (com.google.android.gms.internal.ads.C1024dE) r4
            int r5 = r3 + 1
            com.google.android.gms.internal.ads.qa r4 = r4.a()
            r0[r3] = r4
            r3 = r5
            goto L_0x000c
        L_0x0022:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L_0x002c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r7.next()
            com.google.android.gms.internal.ads.dE r3 = (com.google.android.gms.internal.ads.C1024dE) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.e()
            r1[r2] = r3
            r2 = r4
            goto L_0x002c
        L_0x0042:
            r6.<init>(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1594qE.<init>(java.util.List, com.google.android.gms.internal.ads.tG):void");
    }
}

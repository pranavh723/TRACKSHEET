package com.google.android.gms.internal.measurement;

import androidx.fragment.app.C0564w;
import java.util.Arrays;

public final class O2 {

    /* renamed from: f  reason: collision with root package name */
    public static final O2 f18199f = new O2(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f18200a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f18201b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f18202c;

    /* renamed from: d  reason: collision with root package name */
    public int f18203d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f18204e;

    public O2(int i6, int[] iArr, Object[] objArr, boolean z3) {
        this.f18200a = i6;
        this.f18201b = iArr;
        this.f18202c = objArr;
        this.f18204e = z3;
    }

    public static O2 a() {
        return new O2(0, new int[8], new Object[8], true);
    }

    public final void b(C2135x2 x2Var) {
        if (this.f18200a != 0) {
            for (int i6 = 0; i6 < this.f18200a; i6++) {
                int i7 = this.f18201b[i6];
                Object obj = this.f18202c[i6];
                int i8 = i7 & 7;
                int i9 = i7 >>> 3;
                if (i8 == 0) {
                    ((C2026b2) x2Var.f18634r).T(((Long) obj).longValue(), i9);
                } else if (i8 == 1) {
                    ((C2026b2) x2Var.f18634r).U(((Long) obj).longValue(), i9);
                } else if (i8 == 2) {
                    C2026b2 b2Var = (C2026b2) x2Var.f18634r;
                    b2Var.Y((i9 << 3) | 2);
                    b2Var.V((C2021a2) obj);
                } else if (i8 == 3) {
                    ((C2026b2) x2Var.f18634r).P(i9, 3);
                    ((O2) obj).b(x2Var);
                    ((C2026b2) x2Var.f18634r).P(i9, 4);
                } else if (i8 == 5) {
                    ((C2026b2) x2Var.f18634r).S(i9, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new C2105r2());
                }
            }
        }
    }

    public final int c() {
        int e02;
        int N6;
        int e03;
        int i6 = this.f18203d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f18200a; i8++) {
            int i9 = this.f18201b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 == 1) {
                    ((Long) this.f18202c[i8]).getClass();
                    e03 = C2026b2.e0(i10 << 3) + 8;
                } else if (i11 == 2) {
                    int e04 = C2026b2.e0(i10 << 3);
                    int f6 = ((C2021a2) this.f18202c[i8]).f();
                    i7 = C0564w.v(f6, f6, e04, i7);
                } else if (i11 == 3) {
                    int e05 = C2026b2.e0(i10 << 3);
                    e02 = e05 + e05;
                    N6 = ((O2) this.f18202c[i8]).c();
                } else if (i11 == 5) {
                    ((Integer) this.f18202c[i8]).getClass();
                    e03 = C2026b2.e0(i10 << 3) + 4;
                } else {
                    throw new IllegalStateException(new C2105r2());
                }
                i7 = e03 + i7;
            } else {
                int i12 = i10 << 3;
                long longValue = ((Long) this.f18202c[i8]).longValue();
                e02 = C2026b2.e0(i12);
                N6 = C2026b2.N(longValue);
            }
            i7 = N6 + e02 + i7;
        }
        this.f18203d = i7;
        return i7;
    }

    public final void d(int i6, Object obj) {
        if (this.f18204e) {
            e(this.f18200a + 1);
            int[] iArr = this.f18201b;
            int i7 = this.f18200a;
            iArr[i7] = i6;
            this.f18202c[i7] = obj;
            this.f18200a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void e(int i6) {
        int[] iArr = this.f18201b;
        if (i6 > iArr.length) {
            int i7 = this.f18200a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f18201b = Arrays.copyOf(iArr, i6);
            this.f18202c = Arrays.copyOf(this.f18202c, i6);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof O2)) {
            return false;
        }
        O2 o22 = (O2) obj;
        int i6 = this.f18200a;
        if (i6 == o22.f18200a) {
            int[] iArr = this.f18201b;
            int[] iArr2 = o22.f18201b;
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    Object[] objArr = this.f18202c;
                    Object[] objArr2 = o22.f18202c;
                    int i8 = this.f18200a;
                    int i9 = 0;
                    while (i9 < i8) {
                        if (objArr[i9].equals(objArr2[i9])) {
                            i9++;
                        }
                    }
                    return true;
                } else if (iArr[i7] != iArr2[i7]) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f18200a;
        int i7 = i6 + 527;
        int[] iArr = this.f18201b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = ((i7 * 31) + i9) * 31;
        Object[] objArr = this.f18202c;
        int i12 = this.f18200a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }
}

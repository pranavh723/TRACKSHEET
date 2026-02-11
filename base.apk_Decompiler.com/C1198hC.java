package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.hC  reason: case insensitive filesystem */
public final class C1198hC {

    /* renamed from: f  reason: collision with root package name */
    public static final C1198hC f14393f = new C1198hC(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f14394a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f14395b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f14396c;

    /* renamed from: d  reason: collision with root package name */
    public int f14397d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14398e;

    public C1198hC(int i6, int[] iArr, Object[] objArr, boolean z3) {
        this.f14394a = i6;
        this.f14395b = iArr;
        this.f14396c = objArr;
        this.f14398e = z3;
    }

    public static C1198hC b() {
        return new C1198hC(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int V6;
        int W6;
        int V7;
        int i6 = this.f14397d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f14394a; i8++) {
            int i9 = this.f14395b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 == 1) {
                    ((Long) this.f14396c[i8]).getClass();
                    V7 = C1591qB.V(i10 << 3) + 8;
                } else if (i11 == 2) {
                    int V8 = C1591qB.V(i10 << 3);
                    int h6 = ((C1283jB) this.f14396c[i8]).h();
                    i7 = C0564w.i(h6, h6, V8, i7);
                } else if (i11 == 3) {
                    int V9 = C1591qB.V(i10 << 3);
                    V6 = V9 + V9;
                    W6 = ((C1198hC) this.f14396c[i8]).a();
                } else if (i11 == 5) {
                    ((Integer) this.f14396c[i8]).getClass();
                    V7 = C1591qB.V(i10 << 3) + 4;
                } else {
                    throw new IllegalStateException(new HB());
                }
                i7 = V7 + i7;
            } else {
                int i12 = i10 << 3;
                long longValue = ((Long) this.f14396c[i8]).longValue();
                V6 = C1591qB.V(i12);
                W6 = C1591qB.W(longValue);
            }
            i7 = W6 + V6 + i7;
        }
        this.f14397d = i7;
        return i7;
    }

    public final void c(int i6, Object obj) {
        if (this.f14398e) {
            e(this.f14394a + 1);
            int[] iArr = this.f14395b;
            int i7 = this.f14394a;
            iArr[i7] = i6;
            this.f14396c[i7] = obj;
            this.f14394a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(Wt wt) {
        if (this.f14394a != 0) {
            for (int i6 = 0; i6 < this.f14394a; i6++) {
                int i7 = this.f14395b[i6];
                Object obj = this.f14396c[i6];
                int i8 = i7 & 7;
                int i9 = i7 >>> 3;
                if (i8 == 0) {
                    ((C1591qB) wt.f12653r).m0(((Long) obj).longValue(), i9);
                } else if (i8 == 1) {
                    ((C1591qB) wt.f12653r).d0(((Long) obj).longValue(), i9);
                } else if (i8 == 2) {
                    ((C1591qB) wt.f12653r).a0(i9, (C1283jB) obj);
                } else if (i8 == 3) {
                    ((C1591qB) wt.f12653r).j0(i9, 3);
                    ((C1198hC) obj).d(wt);
                    ((C1591qB) wt.f12653r).j0(i9, 4);
                } else if (i8 == 5) {
                    ((C1591qB) wt.f12653r).b0(i9, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new HB());
                }
            }
        }
    }

    public final void e(int i6) {
        int[] iArr = this.f14395b;
        if (i6 > iArr.length) {
            int i7 = this.f14394a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f14395b = Arrays.copyOf(iArr, i6);
            this.f14396c = Arrays.copyOf(this.f14396c, i6);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1198hC)) {
            return false;
        }
        C1198hC hCVar = (C1198hC) obj;
        int i6 = this.f14394a;
        if (i6 == hCVar.f14394a) {
            int[] iArr = this.f14395b;
            int[] iArr2 = hCVar.f14395b;
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    Object[] objArr = this.f14396c;
                    Object[] objArr2 = hCVar.f14396c;
                    int i8 = this.f14394a;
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
        int i6 = this.f14394a;
        int i7 = i6 + 527;
        int[] iArr = this.f14395b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = ((i7 * 31) + i9) * 31;
        Object[] objArr = this.f14396c;
        int i12 = this.f14394a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }
}

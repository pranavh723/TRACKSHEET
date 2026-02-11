package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

public final class AG implements OG {

    /* renamed from: a  reason: collision with root package name */
    public final C0707Ca f8745a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8746b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f8747c;

    /* renamed from: d  reason: collision with root package name */
    public final WG[] f8748d;

    /* renamed from: e  reason: collision with root package name */
    public int f8749e;

    public AG(C0707Ca ca, int[] iArr) {
        boolean z3;
        WG[] wgArr;
        int length = iArr.length;
        if (length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        ca.getClass();
        this.f8745a = ca;
        this.f8746b = length;
        this.f8748d = new WG[length];
        int i6 = 0;
        while (true) {
            int length2 = iArr.length;
            wgArr = ca.f9130d;
            if (i6 >= length2) {
                break;
            }
            this.f8748d[i6] = wgArr[iArr[i6]];
            i6++;
        }
        Arrays.sort(this.f8748d, new C1845w2(5));
        this.f8747c = new int[this.f8746b];
        for (int i7 = 0; i7 < this.f8746b; i7++) {
            int[] iArr2 = this.f8747c;
            WG wg = this.f8748d[i7];
            int i8 = 0;
            while (true) {
                if (i8 >= wgArr.length) {
                    i8 = -1;
                    break;
                } else if (wg == wgArr[i8]) {
                    break;
                } else {
                    i8++;
                }
            }
            iArr2[i7] = i8;
        }
    }

    public static void d(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (int i6 = 0; i6 < 2; i6++) {
            j += jArr[i6];
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            Ju ju = (Ju) arrayList.get(i7);
            if (ju != null) {
                ju.a(new C1991zG(j, jArr[i7]));
            }
        }
    }

    public final int a(int i6) {
        return this.f8747c[i6];
    }

    public final int b(int i6) {
        for (int i7 = 0; i7 < this.f8746b; i7++) {
            if (this.f8747c[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    public final WG c() {
        return this.f8748d[0];
    }

    public final int e() {
        return this.f8747c[0];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AG ag = (AG) obj;
            if (!this.f8745a.equals(ag.f8745a) || !Arrays.equals(this.f8747c, ag.f8747c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final C0707Ca f() {
        return this.f8745a;
    }

    public final int h() {
        return this.f8747c.length;
    }

    public final int hashCode() {
        int i6 = this.f8749e;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = Arrays.hashCode(this.f8747c) + (System.identityHashCode(this.f8745a) * 31);
        this.f8749e = hashCode;
        return hashCode;
    }

    public final WG y(int i6) {
        return this.f8748d[i6];
    }
}

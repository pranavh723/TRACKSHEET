package com.google.android.gms.internal.ads;

import A.d;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.m6  reason: case insensitive filesystem */
public final class C1410m6 {

    /* renamed from: b  reason: collision with root package name */
    public static final C1410m6 f15174b = new C1410m6(new C0875a[0]);

    /* renamed from: c  reason: collision with root package name */
    public static final C0875a f15175c;

    /* renamed from: a  reason: collision with root package name */
    public final C0875a[] f15176a;

    static {
        C0875a aVar = new C0875a(-1, new int[0], new B3[0], new long[0], new String[0]);
        int[] iArr = aVar.f13130d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = aVar.f13131e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        f15175c = new C0875a(0, copyOf, (B3[]) Arrays.copyOf(aVar.f13129c, 0), copyOf2, (String[]) Arrays.copyOf(aVar.f13132f, 0));
        int i6 = So.f11890a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public C1410m6(C0875a[] aVarArr) {
        this.f15176a = aVarArr;
    }

    public final C0875a a(int i6) {
        if (i6 < 0) {
            return f15175c;
        }
        return this.f15176a[i6];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1410m6.class == obj.getClass()) {
            int i6 = So.f11890a;
            if (Arrays.equals(this.f15176a, ((C1410m6) obj).f15176a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15176a) + (((int) -9223372036854775807L) * 961);
    }

    public final String toString() {
        return d.j("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }
}

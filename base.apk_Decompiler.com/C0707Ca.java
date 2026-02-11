package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.Ca  reason: case insensitive filesystem */
public final class C0707Ca {

    /* renamed from: a  reason: collision with root package name */
    public final int f9127a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9128b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9129c;

    /* renamed from: d  reason: collision with root package name */
    public final WG[] f9130d;

    /* renamed from: e  reason: collision with root package name */
    public int f9131e;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C0707Ca(String str, WG... wgArr) {
        boolean z3;
        int length = wgArr.length;
        int i6 = 1;
        if (length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        this.f9128b = str;
        this.f9130d = wgArr;
        this.f9127a = length;
        int b6 = O5.b(wgArr[0].f12553m);
        this.f9129c = b6 == -1 ? O5.b(wgArr[0].f12552l) : b6;
        String str2 = wgArr[0].f12545d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i7 = wgArr[0].f12547f | 16384;
        while (true) {
            WG[] wgArr2 = this.f9130d;
            if (i6 < wgArr2.length) {
                String str3 = wgArr2[i6].f12545d;
                if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                    WG[] wgArr3 = this.f9130d;
                    a("languages", wgArr3[0].f12545d, wgArr3[i6].f12545d, i6);
                    return;
                }
                WG[] wgArr4 = this.f9130d;
                if (i7 != (wgArr4[i6].f12547f | 16384)) {
                    a("role flags", Integer.toBinaryString(wgArr4[0].f12547f), Integer.toBinaryString(this.f9130d[i6].f12547f), i6);
                    return;
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public static void a(String str, String str2, String str3, int i6) {
        Ih.B("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i6 + ")"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0707Ca.class == obj.getClass()) {
            C0707Ca ca = (C0707Ca) obj;
            if (!this.f9128b.equals(ca.f9128b) || !Arrays.equals(this.f9130d, ca.f9130d)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f9131e;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = Arrays.hashCode(this.f9130d) + ((this.f9128b.hashCode() + 527) * 31);
        this.f9131e = hashCode;
        return hashCode;
    }
}

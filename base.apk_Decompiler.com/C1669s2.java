package com.google.android.gms.internal.ads;

import android.graphics.Rect;

/* renamed from: com.google.android.gms.internal.ads.s2  reason: case insensitive filesystem */
public final class C1669s2 {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f16400a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    public boolean f16401b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f16402c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f16403d;

    /* renamed from: e  reason: collision with root package name */
    public int f16404e;

    /* renamed from: f  reason: collision with root package name */
    public int f16405f;

    /* renamed from: g  reason: collision with root package name */
    public Rect f16406g;

    /* renamed from: h  reason: collision with root package name */
    public int f16407h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f16408i = -1;

    public static int a(int i6, int i7) {
        return (i6 & 16777215) | ((i7 * 17) << 24);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r5 >= 4) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        r5 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0031, code lost:
        r5 = r5 >> 2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.google.android.gms.internal.ads.C1054e0 r10, boolean r11, android.graphics.Rect r12, int[] r13) {
        /*
            r9 = this;
            r0 = 1
            r11 = r11 ^ r0
            int r1 = r12.width()
            int r2 = r11 * r1
            int r12 = r12.height()
            r3 = 0
        L_0x000d:
            r4 = r3
        L_0x000e:
            r6 = r0
            r5 = r3
        L_0x0010:
            r7 = 4
            if (r5 >= r6) goto L_0x002b
            r8 = 64
            if (r6 > r8) goto L_0x002b
            int r8 = r10.a()
            if (r8 >= r7) goto L_0x0021
            r5 = -1
            r6 = r5
            r5 = r3
            goto L_0x0033
        L_0x0021:
            int r5 = r5 << 4
            int r7 = r10.f(r7)
            r5 = r5 | r7
            int r6 = r6 << 2
            goto L_0x0010
        L_0x002b:
            r6 = r5 & 3
            if (r5 >= r7) goto L_0x0031
            r5 = r1
            goto L_0x0033
        L_0x0031:
            int r5 = r5 >> 2
        L_0x0033:
            int r7 = r1 - r4
            int r5 = java.lang.Math.min(r5, r7)
            if (r5 <= 0) goto L_0x0046
            int r7 = r2 + r5
            int[] r8 = r9.f16400a
            r6 = r8[r6]
            java.util.Arrays.fill(r13, r2, r7, r6)
            int r4 = r4 + r5
            r2 = r7
        L_0x0046:
            if (r4 < r1) goto L_0x000e
            int r11 = r11 + 2
            if (r11 < r12) goto L_0x004d
            return
        L_0x004d:
            int r2 = r11 * r1
            r10.j()
            goto L_0x000d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1669s2.b(com.google.android.gms.internal.ads.e0, boolean, android.graphics.Rect, int[]):void");
    }
}

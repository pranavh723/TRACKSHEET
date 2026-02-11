package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.aH  reason: case insensitive filesystem */
public final class C0893aH {

    /* renamed from: g  reason: collision with root package name */
    public static final C1845w2 f13237g = new C1845w2(13);

    /* renamed from: h  reason: collision with root package name */
    public static final C1845w2 f13238h = new C1845w2(14);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13239a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ZG[] f13240b = new ZG[5];

    /* renamed from: c  reason: collision with root package name */
    public int f13241c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f13242d;

    /* renamed from: e  reason: collision with root package name */
    public int f13243e;

    /* renamed from: f  reason: collision with root package name */
    public int f13244f;

    public final float a() {
        int i6 = this.f13241c;
        ArrayList arrayList = this.f13239a;
        if (i6 != 0) {
            Collections.sort(arrayList, f13238h);
            this.f13241c = 0;
        }
        float f6 = (float) this.f13243e;
        int i7 = 0;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            ZG zg = (ZG) arrayList.get(i8);
            i7 += zg.f13061b;
            if (((float) i7) >= 0.5f * f6) {
                return zg.f13062c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((ZG) arrayList.get(arrayList.size() - 1)).f13062c;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.google.android.gms.internal.ads.ZG} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: com.google.android.gms.internal.ads.ZG} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: com.google.android.gms.internal.ads.ZG} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(float r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.f13241c
            java.util.ArrayList r1 = r5.f13239a
            r2 = 1
            if (r0 == r2) goto L_0x000e
            com.google.android.gms.internal.ads.w2 r0 = f13237g
            java.util.Collections.sort(r1, r0)
            r5.f13241c = r2
        L_0x000e:
            int r0 = r5.f13244f
            com.google.android.gms.internal.ads.ZG[] r2 = r5.f13240b
            if (r0 <= 0) goto L_0x001b
            int r0 = r0 + -1
            r5.f13244f = r0
            r0 = r2[r0]
            goto L_0x0020
        L_0x001b:
            com.google.android.gms.internal.ads.ZG r0 = new com.google.android.gms.internal.ads.ZG
            r0.<init>()
        L_0x0020:
            int r3 = r5.f13242d
            int r4 = r3 + 1
            r5.f13242d = r4
            r0.f13060a = r3
            r0.f13061b = r7
            r0.f13062c = r6
            r1.add(r0)
            int r6 = r5.f13243e
            int r6 = r6 + r7
            r5.f13243e = r6
        L_0x0034:
            int r6 = r5.f13243e
            r7 = 2000(0x7d0, float:2.803E-42)
            if (r6 <= r7) goto L_0x0064
            int r6 = r6 + -2000
            r7 = 0
            java.lang.Object r0 = r1.get(r7)
            com.google.android.gms.internal.ads.ZG r0 = (com.google.android.gms.internal.ads.ZG) r0
            int r3 = r0.f13061b
            if (r3 > r6) goto L_0x005b
            int r6 = r5.f13243e
            int r6 = r6 - r3
            r5.f13243e = r6
            r1.remove(r7)
            int r6 = r5.f13244f
            r7 = 5
            if (r6 >= r7) goto L_0x0034
            int r7 = r6 + 1
            r5.f13244f = r7
            r2[r6] = r0
            goto L_0x0034
        L_0x005b:
            int r3 = r3 - r6
            r0.f13061b = r3
            int r7 = r5.f13243e
            int r7 = r7 - r6
            r5.f13243e = r7
            goto L_0x0034
        L_0x0064:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0893aH.b(float, int):void");
    }
}

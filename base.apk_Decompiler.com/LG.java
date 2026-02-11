package com.google.android.gms.internal.ads;

import java.util.Objects;

public final class LG extends KG {

    /* renamed from: A  reason: collision with root package name */
    public final int f10671A;

    /* renamed from: B  reason: collision with root package name */
    public final int f10672B;

    /* renamed from: C  reason: collision with root package name */
    public final int f10673C;

    /* renamed from: D  reason: collision with root package name */
    public final int f10674D;
    public final int E;

    /* renamed from: F  reason: collision with root package name */
    public final int f10675F;

    /* renamed from: G  reason: collision with root package name */
    public final boolean f10676G;

    /* renamed from: H  reason: collision with root package name */
    public final int f10677H;
    public final int I;

    /* renamed from: J  reason: collision with root package name */
    public final boolean f10678J;

    /* renamed from: K  reason: collision with root package name */
    public final boolean f10679K;

    /* renamed from: L  reason: collision with root package name */
    public final int f10680L;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f10681v;

    /* renamed from: w  reason: collision with root package name */
    public final GG f10682w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f10683x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f10684y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f10685z;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x00b0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0101 A[EDGE_INSN: B:145:0x0101->B:84:0x0101 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LG(int r6, com.google.android.gms.internal.ads.C0707Ca r7, int r8, com.google.android.gms.internal.ads.GG r9, int r10, java.lang.String r11, boolean r12) {
        /*
            r5 = this;
            r5.<init>(r6, r7, r8)
            r5.f10682w = r9
            boolean r6 = r9.f9736u
            r7 = 1
            if (r7 == r6) goto L_0x000d
            r6 = 16
            goto L_0x000f
        L_0x000d:
            r6 = 24
        L_0x000f:
            r8 = 0
            r0 = -1
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r12 == 0) goto L_0x0020
            com.google.android.gms.internal.ads.WG r2 = r5.f10543u
            int r3 = r2.f12560t
            if (r3 == r0) goto L_0x0022
            int r4 = r9.f11371a
            if (r3 > r4) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r2 = r8
            goto L_0x0040
        L_0x0022:
            int r3 = r2.f12561u
            if (r3 == r0) goto L_0x002a
            int r4 = r9.f11372b
            if (r3 > r4) goto L_0x0020
        L_0x002a:
            float r3 = r2.f12562v
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0037
            int r4 = r9.f11373c
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x0020
        L_0x0037:
            int r2 = r2.f12550i
            if (r2 == r0) goto L_0x003f
            int r3 = r9.f11374d
            if (r2 > r3) goto L_0x0020
        L_0x003f:
            r2 = r7
        L_0x0040:
            r5.f10681v = r2
            if (r12 == 0) goto L_0x004d
            com.google.android.gms.internal.ads.WG r12 = r5.f10543u
            int r2 = r12.f12560t
            if (r2 == r0) goto L_0x004f
            if (r2 < 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r12 = r8
            goto L_0x0067
        L_0x004f:
            int r2 = r12.f12561u
            if (r2 == r0) goto L_0x0055
            if (r2 < 0) goto L_0x004d
        L_0x0055:
            float r2 = r12.f12562v
            int r3 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r3 == 0) goto L_0x0060
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L_0x004d
        L_0x0060:
            int r12 = r12.f12550i
            if (r12 == r0) goto L_0x0066
            if (r12 < 0) goto L_0x004d
        L_0x0066:
            r12 = r7
        L_0x0067:
            r5.f10683x = r12
            boolean r12 = com.google.android.gms.internal.ads.C7.v(r10, r8)
            r5.f10684y = r12
            com.google.android.gms.internal.ads.WG r12 = r5.f10543u
            float r2 = r12.f12562v
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x007f
            r1 = 1092616192(0x41200000, float:10.0)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x007f
            r1 = r7
            goto L_0x0080
        L_0x007f:
            r1 = r8
        L_0x0080:
            r5.f10685z = r1
            int r1 = r12.f12550i
            r5.f10671A = r1
            int r1 = r12.f12560t
            if (r1 == r0) goto L_0x0091
            int r12 = r12.f12561u
            if (r12 != r0) goto L_0x008f
            goto L_0x0091
        L_0x008f:
            int r1 = r1 * r12
            goto L_0x0092
        L_0x0091:
            r1 = r0
        L_0x0092:
            r5.f10672B = r1
            r12 = r8
        L_0x0095:
            com.google.android.gms.internal.ads.bv r1 = r9.j
            int r2 = r1.f13575u
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r12 >= r2) goto L_0x00b0
            com.google.android.gms.internal.ads.WG r2 = r5.f10543u
            java.lang.Object r1 = r1.get(r12)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = com.google.android.gms.internal.ads.MG.a(r2, r1, r8)
            if (r1 <= 0) goto L_0x00ad
            goto L_0x00b2
        L_0x00ad:
            int r12 = r12 + 1
            goto L_0x0095
        L_0x00b0:
            r1 = r8
            r12 = r3
        L_0x00b2:
            r5.f10674D = r12
            r5.E = r1
            com.google.android.gms.internal.ads.WG r12 = r5.f10543u
            int r12 = r12.f12547f
            if (r12 == 0) goto L_0x00c0
            if (r12 != 0) goto L_0x00c0
            r12 = r3
            goto L_0x00c4
        L_0x00c0:
            int r12 = java.lang.Integer.bitCount(r8)
        L_0x00c4:
            r5.f10675F = r12
            com.google.android.gms.internal.ads.WG r12 = r5.f10543u
            int r12 = r12.f12547f
            if (r12 == 0) goto L_0x00cf
            r12 = r12 & r7
            if (r12 == 0) goto L_0x00d1
        L_0x00cf:
            r12 = r7
            goto L_0x00d2
        L_0x00d1:
            r12 = r8
        L_0x00d2:
            r5.f10676G = r12
            java.lang.String r12 = com.google.android.gms.internal.ads.MG.b(r11)
            if (r12 != 0) goto L_0x00dc
            r12 = r7
            goto L_0x00dd
        L_0x00dc:
            r12 = r8
        L_0x00dd:
            com.google.android.gms.internal.ads.WG r1 = r5.f10543u
            int r11 = com.google.android.gms.internal.ads.MG.a(r1, r11, r12)
            r5.f10677H = r11
            r11 = r8
        L_0x00e6:
            com.google.android.gms.internal.ads.bv r12 = r9.f11379i
            int r1 = r12.f13575u
            if (r11 >= r1) goto L_0x0101
            com.google.android.gms.internal.ads.WG r1 = r5.f10543u
            java.lang.String r1 = r1.f12553m
            if (r1 == 0) goto L_0x00fe
            java.lang.Object r12 = r12.get(r11)
            boolean r12 = r1.equals(r12)
            if (r12 == 0) goto L_0x00fe
            r3 = r11
            goto L_0x0101
        L_0x00fe:
            int r11 = r11 + 1
            goto L_0x00e6
        L_0x0101:
            r5.f10673C = r3
            r9 = r10 & 384(0x180, float:5.38E-43)
            r11 = 128(0x80, float:1.794E-43)
            if (r9 != r11) goto L_0x010b
            r9 = r7
            goto L_0x010c
        L_0x010b:
            r9 = r8
        L_0x010c:
            r5.f10678J = r9
            r9 = r10 & 64
            r11 = 64
            if (r9 != r11) goto L_0x0116
            r9 = r7
            goto L_0x0117
        L_0x0116:
            r9 = r8
        L_0x0117:
            r5.f10679K = r9
            com.google.android.gms.internal.ads.WG r9 = r5.f10543u
            java.lang.String r11 = r9.f12553m
            r12 = 2
            if (r11 != 0) goto L_0x0123
        L_0x0120:
            r2 = r8
            goto L_0x0172
        L_0x0123:
            int r1 = r11.hashCode()
            r2 = 4
            r3 = 3
            switch(r1) {
                case -1851077871: goto L_0x0155;
                case -1662735862: goto L_0x014b;
                case -1662541442: goto L_0x0141;
                case 1331836730: goto L_0x0137;
                case 1599127257: goto L_0x012d;
                default: goto L_0x012c;
            }
        L_0x012c:
            goto L_0x015f
        L_0x012d:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            boolean r11 = r11.equals(r1)
            if (r11 == 0) goto L_0x015f
            r11 = r3
            goto L_0x0160
        L_0x0137:
            java.lang.String r1 = "video/avc"
            boolean r11 = r11.equals(r1)
            if (r11 == 0) goto L_0x015f
            r11 = r2
            goto L_0x0160
        L_0x0141:
            java.lang.String r1 = "video/hevc"
            boolean r11 = r11.equals(r1)
            if (r11 == 0) goto L_0x015f
            r11 = r12
            goto L_0x0160
        L_0x014b:
            java.lang.String r1 = "video/av01"
            boolean r11 = r11.equals(r1)
            if (r11 == 0) goto L_0x015f
            r11 = r7
            goto L_0x0160
        L_0x0155:
            java.lang.String r1 = "video/dolby-vision"
            boolean r11 = r11.equals(r1)
            if (r11 == 0) goto L_0x015f
            r11 = r8
            goto L_0x0160
        L_0x015f:
            r11 = r0
        L_0x0160:
            if (r11 == 0) goto L_0x0171
            if (r11 == r7) goto L_0x0172
            if (r11 == r12) goto L_0x016f
            if (r11 == r3) goto L_0x016d
            if (r11 == r2) goto L_0x016b
            goto L_0x0120
        L_0x016b:
            r2 = r7
            goto L_0x0172
        L_0x016d:
            r2 = r12
            goto L_0x0172
        L_0x016f:
            r2 = r3
            goto L_0x0172
        L_0x0171:
            r2 = 5
        L_0x0172:
            r5.f10680L = r2
            int r11 = r9.f12547f
            r11 = r11 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L_0x017c
        L_0x017a:
            r7 = r8
            goto L_0x01a4
        L_0x017c:
            com.google.android.gms.internal.ads.GG r11 = r5.f10682w
            boolean r1 = r11.f9740y
            boolean r1 = com.google.android.gms.internal.ads.C7.v(r10, r1)
            if (r1 != 0) goto L_0x0187
            goto L_0x017a
        L_0x0187:
            boolean r1 = r5.f10681v
            if (r1 != 0) goto L_0x0190
            boolean r11 = r11.f9735t
            if (r11 != 0) goto L_0x0190
            goto L_0x017a
        L_0x0190:
            boolean r8 = com.google.android.gms.internal.ads.C7.v(r10, r8)
            if (r8 == 0) goto L_0x01a4
            boolean r8 = r5.f10683x
            if (r8 == 0) goto L_0x01a4
            if (r1 == 0) goto L_0x01a4
            int r8 = r9.f12550i
            if (r8 == r0) goto L_0x01a4
            r6 = r6 & r10
            if (r6 == 0) goto L_0x01a4
            r7 = r12
        L_0x01a4:
            r5.I = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.LG.<init>(int, com.google.android.gms.internal.ads.Ca, int, com.google.android.gms.internal.ads.GG, int, java.lang.String, boolean):void");
    }

    public final int a() {
        return this.I;
    }

    public final /* bridge */ /* synthetic */ boolean b(KG kg) {
        LG lg = (LG) kg;
        String str = this.f10543u.f12553m;
        String str2 = lg.f10543u.f12553m;
        int i6 = So.f11890a;
        if (!Objects.equals(str, str2)) {
            return false;
        }
        this.f10682w.getClass();
        if (this.f10678J == lg.f10678J && this.f10679K == lg.f10679K) {
            return true;
        }
        return false;
    }
}

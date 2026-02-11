package com.google.android.gms.internal.ads;

import android.text.TextUtils;

public final class CG extends KG implements Comparable {

    /* renamed from: A  reason: collision with root package name */
    public final int f9110A;

    /* renamed from: B  reason: collision with root package name */
    public final int f9111B;

    /* renamed from: C  reason: collision with root package name */
    public final int f9112C;

    /* renamed from: D  reason: collision with root package name */
    public final boolean f9113D;
    public final int E;

    /* renamed from: F  reason: collision with root package name */
    public final int f9114F;

    /* renamed from: G  reason: collision with root package name */
    public final boolean f9115G;

    /* renamed from: H  reason: collision with root package name */
    public final int f9116H;
    public final int I;

    /* renamed from: J  reason: collision with root package name */
    public final int f9117J;

    /* renamed from: K  reason: collision with root package name */
    public final int f9118K;

    /* renamed from: L  reason: collision with root package name */
    public final boolean f9119L;

    /* renamed from: M  reason: collision with root package name */
    public final boolean f9120M;

    /* renamed from: N  reason: collision with root package name */
    public final boolean f9121N;

    /* renamed from: v  reason: collision with root package name */
    public final int f9122v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f9123w;

    /* renamed from: x  reason: collision with root package name */
    public final String f9124x;

    /* renamed from: y  reason: collision with root package name */
    public final GG f9125y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f9126z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0121 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0142 A[EDGE_INSN: B:117:0x0142->B:84:0x0142 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0106 A[LOOP:1: B:65:0x0103->B:67:0x0106, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0162  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CG(int r14, com.google.android.gms.internal.ads.C0707Ca r15, int r16, com.google.android.gms.internal.ads.GG r17, int r18, boolean r19, com.google.android.gms.internal.ads.BG r20) {
        /*
            r13 = this;
            r0 = r17
            r1 = r18
            r2 = 64
            r13.<init>(r14, r15, r16)
            r13.f9125y = r0
            boolean r14 = r0.f9738w
            r3 = 24
            r4 = 1
            if (r4 == r14) goto L_0x0015
            r14 = 16
            goto L_0x0016
        L_0x0015:
            r14 = r3
        L_0x0016:
            com.google.android.gms.internal.ads.WG r5 = r13.f10543u
            java.lang.String r5 = r5.f12545d
            java.lang.String r5 = com.google.android.gms.internal.ads.MG.b(r5)
            r13.f9124x = r5
            r5 = 0
            boolean r6 = com.google.android.gms.internal.ads.C7.v(r1, r5)
            r13.f9126z = r6
            r6 = r5
        L_0x0028:
            com.google.android.gms.internal.ads.bv r7 = r0.f11380k
            int r8 = r7.f13575u
            r9 = 2147483647(0x7fffffff, float:NaN)
            if (r6 >= r8) goto L_0x0042
            com.google.android.gms.internal.ads.WG r8 = r13.f10543u
            java.lang.Object r7 = r7.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = com.google.android.gms.internal.ads.MG.a(r8, r7, r5)
            if (r7 <= 0) goto L_0x0040
            goto L_0x0044
        L_0x0040:
            int r6 = r6 + r4
            goto L_0x0028
        L_0x0042:
            r7 = r5
            r6 = r9
        L_0x0044:
            r13.f9111B = r6
            r13.f9110A = r7
            com.google.android.gms.internal.ads.WG r6 = r13.f10543u
            int r6 = r6.f12547f
            if (r6 == 0) goto L_0x0052
            if (r6 != 0) goto L_0x0052
            r6 = r9
            goto L_0x0056
        L_0x0052:
            int r6 = java.lang.Integer.bitCount(r5)
        L_0x0056:
            r13.f9112C = r6
            com.google.android.gms.internal.ads.WG r6 = r13.f10543u
            int r7 = r6.f12547f
            if (r7 == 0) goto L_0x0061
            r7 = r7 & r4
            if (r7 == 0) goto L_0x0063
        L_0x0061:
            r7 = r4
            goto L_0x0064
        L_0x0063:
            r7 = r5
        L_0x0064:
            r13.f9113D = r7
            int r7 = r6.f12546e
            r7 = r7 & r4
            if (r4 == r7) goto L_0x006d
            r7 = r5
            goto L_0x006e
        L_0x006d:
            r7 = r4
        L_0x006e:
            r13.f9115G = r7
            r7 = 2
            r8 = -1
            java.lang.String r10 = r6.f12553m
            if (r10 != 0) goto L_0x0078
        L_0x0076:
            r10 = r5
            goto L_0x00b3
        L_0x0078:
            int r11 = r10.hashCode()
            r12 = -2123537834(0xffffffff816d6256, float:-4.3600578E-38)
            if (r11 == r12) goto L_0x00a0
            r12 = 187078297(0xb269699, float:3.2083734E-32)
            if (r11 == r12) goto L_0x0096
            r12 = 1504698186(0x59afdf4a, float:6.1879537E15)
            if (r11 == r12) goto L_0x008c
            goto L_0x00aa
        L_0x008c:
            java.lang.String r11 = "audio/iamf"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00aa
            r10 = r7
            goto L_0x00ab
        L_0x0096:
            java.lang.String r11 = "audio/ac4"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00aa
            r10 = r4
            goto L_0x00ab
        L_0x00a0:
            java.lang.String r11 = "audio/eac3-joc"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00aa
            r10 = r5
            goto L_0x00ab
        L_0x00aa:
            r10 = r8
        L_0x00ab:
            if (r10 == 0) goto L_0x00b2
            if (r10 == r4) goto L_0x00b2
            if (r10 == r7) goto L_0x00b2
            goto L_0x0076
        L_0x00b2:
            r10 = r4
        L_0x00b3:
            r13.f9121N = r10
            int r10 = r6.f12535C
            r13.f9116H = r10
            int r11 = r6.f12536D
            r13.I = r11
            int r11 = r6.f12550i
            r13.f9117J = r11
            if (r11 == r8) goto L_0x00ca
            int r12 = r0.f11382m
            if (r11 > r12) goto L_0x00c8
            goto L_0x00ca
        L_0x00c8:
            r6 = r5
            goto L_0x00d9
        L_0x00ca:
            if (r10 == r8) goto L_0x00d0
            int r11 = r0.f11381l
            if (r10 > r11) goto L_0x00c8
        L_0x00d0:
            r10 = r20
            boolean r6 = r10.k(r6)
            if (r6 == 0) goto L_0x00c8
            r6 = r4
        L_0x00d9:
            r13.f9123w = r6
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            android.content.res.Resources r6 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r6 = r6.getConfiguration()
            int r10 = com.google.android.gms.internal.ads.So.f11890a
            if (r10 < r3) goto L_0x00f8
            android.os.LocaleList r3 = r6.getLocales()
            java.lang.String r3 = r3.toLanguageTags()
            java.lang.String r6 = ","
            java.lang.String[] r3 = r3.split(r6, r8)
            goto L_0x0102
        L_0x00f8:
            java.lang.String[] r3 = new java.lang.String[r4]
            java.util.Locale r6 = r6.locale
            java.lang.String r6 = r6.toLanguageTag()
            r3[r5] = r6
        L_0x0102:
            r6 = r5
        L_0x0103:
            int r10 = r3.length
            if (r6 >= r10) goto L_0x0110
            r10 = r3[r6]
            java.lang.String r10 = com.google.android.gms.internal.ads.So.a(r10)
            r3[r6] = r10
            int r6 = r6 + r4
            goto L_0x0103
        L_0x0110:
            r6 = r5
        L_0x0111:
            int r10 = r3.length
            if (r6 >= r10) goto L_0x0121
            com.google.android.gms.internal.ads.WG r10 = r13.f10543u
            r11 = r3[r6]
            int r10 = com.google.android.gms.internal.ads.MG.a(r10, r11, r5)
            if (r10 <= 0) goto L_0x011f
            goto L_0x0123
        L_0x011f:
            int r6 = r6 + r4
            goto L_0x0111
        L_0x0121:
            r10 = r5
            r6 = r9
        L_0x0123:
            r13.E = r6
            r13.f9114F = r10
            r3 = r5
        L_0x0128:
            com.google.android.gms.internal.ads.bv r6 = r0.f11383n
            int r10 = r6.f13575u
            if (r3 >= r10) goto L_0x0142
            com.google.android.gms.internal.ads.WG r10 = r13.f10543u
            java.lang.String r10 = r10.f12553m
            if (r10 == 0) goto L_0x0140
            java.lang.Object r6 = r6.get(r3)
            boolean r6 = r10.equals(r6)
            if (r6 == 0) goto L_0x0140
            r9 = r3
            goto L_0x0142
        L_0x0140:
            int r3 = r3 + r4
            goto L_0x0128
        L_0x0142:
            r13.f9118K = r9
            r0 = r1 & 384(0x180, float:5.38E-43)
            r3 = 128(0x80, float:1.794E-43)
            if (r0 != r3) goto L_0x014c
            r0 = r4
            goto L_0x014d
        L_0x014c:
            r0 = r5
        L_0x014d:
            r13.f9119L = r0
            r0 = r1 & 64
            if (r0 != r2) goto L_0x0155
            r0 = r4
            goto L_0x0156
        L_0x0155:
            r0 = r5
        L_0x0156:
            r13.f9120M = r0
            com.google.android.gms.internal.ads.GG r0 = r13.f9125y
            boolean r2 = r0.f9740y
            boolean r2 = com.google.android.gms.internal.ads.C7.v(r1, r2)
            if (r2 != 0) goto L_0x0164
        L_0x0162:
            r4 = r5
            goto L_0x018a
        L_0x0164:
            boolean r2 = r13.f9123w
            if (r2 != 0) goto L_0x016d
            boolean r3 = r0.f9737v
            if (r3 != 0) goto L_0x016d
            goto L_0x0162
        L_0x016d:
            com.google.android.gms.internal.ads.qb r3 = r0.f11384o
            r3.getClass()
            boolean r3 = com.google.android.gms.internal.ads.C7.v(r1, r5)
            if (r3 == 0) goto L_0x018a
            if (r2 == 0) goto L_0x018a
            com.google.android.gms.internal.ads.WG r2 = r13.f10543u
            int r2 = r2.f12550i
            if (r2 == r8) goto L_0x018a
            boolean r0 = r0.f9741z
            if (r0 != 0) goto L_0x0186
            if (r19 != 0) goto L_0x018a
        L_0x0186:
            r14 = r14 & r1
            if (r14 == 0) goto L_0x018a
            r4 = r7
        L_0x018a:
            r13.f9122v = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.CG.<init>(int, com.google.android.gms.internal.ads.Ca, int, com.google.android.gms.internal.ads.GG, int, boolean, com.google.android.gms.internal.ads.BG):void");
    }

    public final int a() {
        return this.f9122v;
    }

    public final /* bridge */ /* synthetic */ boolean b(KG kg) {
        String str;
        int i6;
        CG cg = (CG) kg;
        this.f9125y.getClass();
        WG wg = this.f10543u;
        int i7 = wg.f12535C;
        if (i7 == -1) {
            return false;
        }
        WG wg2 = cg.f10543u;
        if (i7 == wg2.f12535C && (str = wg.f12553m) != null && TextUtils.equals(str, wg2.f12553m) && (i6 = wg.f12536D) != -1 && i6 == wg2.f12536D && this.f9119L == cg.f9119L && this.f9120M == cg.f9120M) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.google.android.gms.internal.ads.Bu} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.google.android.gms.internal.ads.Bu} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.google.android.gms.internal.ads.Bu} */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        if (r1 != false) goto L_0x0010;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        r0 = new java.lang.Object();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r1 = com.google.android.gms.internal.ads.Eu.f9546a.d(r1, r7.f9126z);
        r3 = java.lang.Integer.valueOf(r6.f9111B);
        r4 = java.lang.Integer.valueOf(r7.f9111B);
        r5 = com.google.android.gms.internal.ads.Zu.f13118t;
        r1 = r1.c(r3, r4, r5).b(r6.f9110A, r7.f9110A).b(r6.f9112C, r7.f9112C).d(r6.f9115G, r7.f9115G).d(r6.f9113D, r7.f9113D).c(java.lang.Integer.valueOf(r6.E), java.lang.Integer.valueOf(r7.E), r5).b(r6.f9114F, r7.f9114F).d(r2, r7.f9123w).c(java.lang.Integer.valueOf(r6.f9118K), java.lang.Integer.valueOf(r7.f9118K), r5);
        r6.f9125y.getClass();
        r1 = r1.d(r6.f9119L, r7.f9119L).d(r6.f9120M, r7.f9120M).d(r6.f9121N, r7.f9121N).c(java.lang.Integer.valueOf(r6.f9116H), java.lang.Integer.valueOf(r7.f9116H), r0).c(java.lang.Integer.valueOf(r6.I), java.lang.Integer.valueOf(r7.I), r0);
        r2 = com.google.android.gms.internal.ads.So.f11890a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x00bf, code lost:
        if (java.util.Objects.equals(r6.f9124x, r7.f9124x) == false) goto L_0x00d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x00c1, code lost:
        r1 = r1.c(java.lang.Integer.valueOf(r6.f9117J), java.lang.Integer.valueOf(r7.f9117J), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x00d5, code lost:
        return r1.a();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int compareTo(com.google.android.gms.internal.ads.CG r7) {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.Bu r0 = com.google.android.gms.internal.ads.MG.f10805i
            boolean r1 = r6.f9126z
            boolean r2 = r6.f9123w
            if (r2 == 0) goto L_0x000b
            if (r1 == 0) goto L_0x000b
            goto L_0x0010
        L_0x000b:
            com.google.android.gms.internal.ads.jv r0 = new com.google.android.gms.internal.ads.jv
            r0.<init>()
        L_0x0010:
            com.google.android.gms.internal.ads.Cu r3 = com.google.android.gms.internal.ads.Eu.f9546a
            boolean r4 = r7.f9126z
            com.google.android.gms.internal.ads.Eu r1 = r3.d(r1, r4)
            int r3 = r6.f9111B
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r7.f9111B
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.google.android.gms.internal.ads.Zu r5 = com.google.android.gms.internal.ads.Zu.f13118t
            com.google.android.gms.internal.ads.Eu r1 = r1.c(r3, r4, r5)
            int r3 = r6.f9110A
            int r4 = r7.f9110A
            com.google.android.gms.internal.ads.Eu r1 = r1.b(r3, r4)
            int r3 = r6.f9112C
            int r4 = r7.f9112C
            com.google.android.gms.internal.ads.Eu r1 = r1.b(r3, r4)
            boolean r3 = r6.f9115G
            boolean r4 = r7.f9115G
            com.google.android.gms.internal.ads.Eu r1 = r1.d(r3, r4)
            boolean r3 = r6.f9113D
            boolean r4 = r7.f9113D
            com.google.android.gms.internal.ads.Eu r1 = r1.d(r3, r4)
            int r3 = r6.E
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r7.E
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.google.android.gms.internal.ads.Eu r1 = r1.c(r3, r4, r5)
            int r3 = r6.f9114F
            int r4 = r7.f9114F
            com.google.android.gms.internal.ads.Eu r1 = r1.b(r3, r4)
            boolean r3 = r7.f9123w
            com.google.android.gms.internal.ads.Eu r1 = r1.d(r2, r3)
            int r2 = r6.f9118K
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r7.f9118K
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.android.gms.internal.ads.Eu r1 = r1.c(r2, r3, r5)
            com.google.android.gms.internal.ads.GG r2 = r6.f9125y
            r2.getClass()
            boolean r2 = r6.f9119L
            boolean r3 = r7.f9119L
            com.google.android.gms.internal.ads.Eu r1 = r1.d(r2, r3)
            boolean r2 = r6.f9120M
            boolean r3 = r7.f9120M
            com.google.android.gms.internal.ads.Eu r1 = r1.d(r2, r3)
            boolean r2 = r6.f9121N
            boolean r3 = r7.f9121N
            com.google.android.gms.internal.ads.Eu r1 = r1.d(r2, r3)
            int r2 = r6.f9116H
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r7.f9116H
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.android.gms.internal.ads.Eu r1 = r1.c(r2, r3, r0)
            int r2 = r6.I
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r7.I
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.android.gms.internal.ads.Eu r1 = r1.c(r2, r3, r0)
            int r2 = com.google.android.gms.internal.ads.So.f11890a
            java.lang.String r2 = r6.f9124x
            java.lang.String r3 = r7.f9124x
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L_0x00d1
            int r2 = r6.f9117J
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r7 = r7.f9117J
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            com.google.android.gms.internal.ads.Eu r1 = r1.c(r2, r7, r0)
        L_0x00d1:
            int r7 = r1.a()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.CG.compareTo(com.google.android.gms.internal.ads.CG):int");
    }
}

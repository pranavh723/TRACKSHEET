package com.google.android.gms.internal.ads;

public final /* synthetic */ class BG implements Tt {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ MG f8974r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ GG f8975s;

    public /* synthetic */ BG(MG mg, GG gg) {
        this.f8974r = mg;
        this.f8975s = gg;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0053, code lost:
        if (r9 != true) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0060, code lost:
        if (r9.f1198t != false) goto L_0x0064;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(java.lang.Object r12) {
        /*
            r11 = this;
            com.google.android.gms.internal.ads.WG r12 = (com.google.android.gms.internal.ads.WG) r12
            com.google.android.gms.internal.ads.GG r0 = r11.f8975s
            boolean r0 = r0.f9739x
            r1 = 1
            if (r0 == 0) goto L_0x0102
            int r0 = r12.f12535C
            r2 = -1
            if (r0 == r2) goto L_0x0102
            r3 = 2
            if (r0 <= r3) goto L_0x0102
            com.google.android.gms.internal.ads.MG r0 = r11.f8974r
            r4 = 32
            java.lang.String r5 = "audio/eac3-joc"
            java.lang.String r6 = "audio/ac4"
            r7 = 0
            java.lang.String r8 = r12.f12553m
            if (r8 != 0) goto L_0x001f
            goto L_0x0064
        L_0x001f:
            int r9 = r8.hashCode()
            r10 = 3
            switch(r9) {
                case -2123537834: goto L_0x0044;
                case 187078296: goto L_0x003a;
                case 187078297: goto L_0x0032;
                case 1504578661: goto L_0x0028;
                default: goto L_0x0027;
            }
        L_0x0027:
            goto L_0x004c
        L_0x0028:
            java.lang.String r9 = "audio/eac3"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x004c
            r9 = r1
            goto L_0x004d
        L_0x0032:
            boolean r9 = r8.equals(r6)
            if (r9 == 0) goto L_0x004c
            r9 = r10
            goto L_0x004d
        L_0x003a:
            java.lang.String r9 = "audio/ac3"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x004c
            r9 = r7
            goto L_0x004d
        L_0x0044:
            boolean r9 = r8.equals(r5)
            if (r9 == 0) goto L_0x004c
            r9 = r3
            goto L_0x004d
        L_0x004c:
            r9 = r2
        L_0x004d:
            if (r9 == 0) goto L_0x0056
            if (r9 == r1) goto L_0x0056
            if (r9 == r3) goto L_0x0056
            if (r9 == r10) goto L_0x0056
            goto L_0x0064
        L_0x0056:
            int r9 = com.google.android.gms.internal.ads.So.f11890a
            if (r9 < r4) goto L_0x0102
            B2.k0 r9 = r0.f10811f
            if (r9 == 0) goto L_0x0102
            boolean r9 = r9.f1198t
            if (r9 != 0) goto L_0x0064
            goto L_0x0102
        L_0x0064:
            int r9 = com.google.android.gms.internal.ads.So.f11890a
            if (r9 < r4) goto L_0x0101
            B2.k0 r4 = r0.f10811f
            if (r4 == 0) goto L_0x0101
            boolean r9 = r4.f1198t
            if (r9 == 0) goto L_0x0101
            java.lang.Object r4 = r4.f1197s
            android.media.Spatializer r4 = (android.media.Spatializer) r4
            r4.getClass()
            android.media.Spatializer r4 = O.b.c(r4)
            boolean r4 = r4.isAvailable()
            if (r4 == 0) goto L_0x0101
            B2.k0 r4 = r0.f10811f
            java.lang.Object r4 = r4.f1197s
            android.media.Spatializer r4 = (android.media.Spatializer) r4
            r4.getClass()
            android.media.Spatializer r4 = O.b.c(r4)
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L_0x0101
            B2.k0 r4 = r0.f10811f
            com.google.android.gms.internal.ads.ym r0 = r0.f10812g
            r4.getClass()
            boolean r5 = java.util.Objects.equals(r8, r5)
            int r9 = r12.f12535C
            if (r5 == 0) goto L_0x00aa
            r5 = 16
            if (r9 != r5) goto L_0x00c7
            r9 = 12
            goto L_0x00c7
        L_0x00aa:
            java.lang.String r5 = "audio/iamf"
            boolean r5 = java.util.Objects.equals(r8, r5)
            if (r5 == 0) goto L_0x00b6
            if (r9 != r2) goto L_0x00c7
            r9 = 6
            goto L_0x00c7
        L_0x00b6:
            boolean r5 = java.util.Objects.equals(r8, r6)
            if (r5 == 0) goto L_0x00c7
            r5 = 18
            r6 = 24
            if (r9 == r5) goto L_0x00c6
            r5 = 21
            if (r9 != r5) goto L_0x00c7
        L_0x00c6:
            r9 = r6
        L_0x00c7:
            int r5 = com.google.android.gms.internal.ads.So.n(r9)
            if (r5 != 0) goto L_0x00cf
            r12 = r7
            goto L_0x00fe
        L_0x00cf:
            android.media.AudioFormat$Builder r6 = new android.media.AudioFormat$Builder
            r6.<init>()
            android.media.AudioFormat$Builder r3 = r6.setEncoding(r3)
            android.media.AudioFormat$Builder r3 = r3.setChannelMask(r5)
            int r12 = r12.f12536D
            if (r12 == r2) goto L_0x00e3
            r3.setSampleRate(r12)
        L_0x00e3:
            java.lang.Object r12 = r4.f1197s
            android.media.Spatializer r12 = (android.media.Spatializer) r12
            r12.getClass()
            android.media.Spatializer r12 = O.b.c(r12)
            com.google.android.gms.internal.ads.X4 r0 = r0.a()
            java.lang.Object r0 = r0.f12678s
            android.media.AudioAttributes r0 = (android.media.AudioAttributes) r0
            android.media.AudioFormat r2 = r3.build()
            boolean r12 = r12.canBeSpatialized(r0, r2)
        L_0x00fe:
            if (r12 == 0) goto L_0x0101
            goto L_0x0102
        L_0x0101:
            return r7
        L_0x0102:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.BG.k(java.lang.Object):boolean");
    }
}

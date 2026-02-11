package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.vF  reason: case insensitive filesystem */
public final class C1814vF extends Exception {

    /* renamed from: r  reason: collision with root package name */
    public final String f17198r;

    /* renamed from: s  reason: collision with root package name */
    public final C1770uF f17199s;

    /* renamed from: t  reason: collision with root package name */
    public final String f17200t;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1814vF(com.google.android.gms.internal.ads.WG r10, com.google.android.gms.internal.ads.C1990zF r11, int r12) {
        /*
            r9 = this;
            java.lang.String r0 = r10.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Decoder init failed: ["
            r1.<init>(r2)
            r1.append(r12)
            java.lang.String r2 = "], "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            int r12 = java.lang.Math.abs(r12)
            java.lang.String r0 = "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_"
            java.lang.String r8 = n.C2477s.c(r12, r0)
            java.lang.String r6 = r10.f12553m
            r7 = 0
            r3 = r9
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1814vF.<init>(com.google.android.gms.internal.ads.WG, com.google.android.gms.internal.ads.zF, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1814vF(com.google.android.gms.internal.ads.WG r10, java.lang.Exception r11, com.google.android.gms.internal.ads.C1770uF r12) {
        /*
            r9 = this;
            java.lang.String r0 = r10.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Decoder init failed: "
            r1.<init>(r2)
            java.lang.String r2 = r12.f16909a
            r1.append(r2)
            java.lang.String r2 = ", "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            boolean r0 = r11 instanceof android.media.MediaCodec.CodecException
            if (r0 == 0) goto L_0x0029
            r0 = r11
            android.media.MediaCodec$CodecException r0 = (android.media.MediaCodec.CodecException) r0
            java.lang.String r0 = r0.getDiagnosticInfo()
        L_0x0027:
            r8 = r0
            goto L_0x002b
        L_0x0029:
            r0 = 0
            goto L_0x0027
        L_0x002b:
            java.lang.String r6 = r10.f12553m
            r3 = r9
            r5 = r11
            r7 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1814vF.<init>(com.google.android.gms.internal.ads.WG, java.lang.Exception, com.google.android.gms.internal.ads.uF):void");
    }

    public C1814vF(String str, Throwable th, String str2, C1770uF uFVar, String str3) {
        super(str, th);
        this.f17198r = str2;
        this.f17199s = uFVar;
        this.f17200t = str3;
    }
}

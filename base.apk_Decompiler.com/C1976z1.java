package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.z1  reason: case insensitive filesystem */
public final class C1976z1 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f17927a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17928b;

    /* renamed from: c  reason: collision with root package name */
    public final C0921b0 f17929c;

    /* renamed from: d  reason: collision with root package name */
    public final int f17930d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f17931e;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
        if (r6.equals("cenc") != false) goto L_0x0052;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1976z1(boolean r5, java.lang.String r6, int r7, byte[] r8, int r9, int r10, byte[] r11) {
        /*
            r4 = this;
            r4.<init>()
            r0 = 0
            r1 = 1
            if (r7 != 0) goto L_0x0009
            r2 = r1
            goto L_0x000a
        L_0x0009:
            r2 = r0
        L_0x000a:
            if (r11 != 0) goto L_0x000e
            r3 = r1
            goto L_0x000f
        L_0x000e:
            r3 = r0
        L_0x000f:
            r2 = r2 ^ r3
            com.google.android.gms.internal.ads.C7.V(r2)
            r4.f17927a = r5
            r4.f17928b = r6
            r4.f17930d = r7
            r4.f17931e = r11
            com.google.android.gms.internal.ads.b0 r5 = new com.google.android.gms.internal.ads.b0
            if (r6 != 0) goto L_0x0020
            goto L_0x0074
        L_0x0020:
            int r7 = r6.hashCode()
            r11 = 3
            r2 = 2
            switch(r7) {
                case 3046605: goto L_0x0047;
                case 3046671: goto L_0x003d;
                case 3049879: goto L_0x0034;
                case 3049895: goto L_0x002a;
                default: goto L_0x0029;
            }
        L_0x0029:
            goto L_0x0051
        L_0x002a:
            java.lang.String r7 = "cens"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0051
            r0 = r1
            goto L_0x0052
        L_0x0034:
            java.lang.String r7 = "cenc"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0051
            goto L_0x0052
        L_0x003d:
            java.lang.String r7 = "cbcs"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0051
            r0 = r11
            goto L_0x0052
        L_0x0047:
            java.lang.String r7 = "cbc1"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0051
            r0 = r2
            goto L_0x0052
        L_0x0051:
            r0 = -1
        L_0x0052:
            if (r0 == 0) goto L_0x0074
            if (r0 == r1) goto L_0x0074
            if (r0 == r2) goto L_0x0073
            if (r0 == r11) goto L_0x0073
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r11 = "Unsupported protection scheme type '"
            r7.<init>(r11)
            r7.append(r6)
            java.lang.String r6 = "'. Assuming AES-CTR crypto mode."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "TrackEncryptionBox"
            com.google.android.gms.internal.ads.Ih.M(r7, r6)
            goto L_0x0074
        L_0x0073:
            r1 = r2
        L_0x0074:
            r5.<init>(r1, r9, r10, r8)
            r4.f17929c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1976z1.<init>(boolean, java.lang.String, int, byte[], int, int, byte[]):void");
    }
}

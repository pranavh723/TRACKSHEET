package com.google.android.gms.internal.ads;

public final class Hq {
    /* JADX WARNING: Can't wrap try/catch for region: R(3:8|9|10) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        throw new java.security.GeneralSecurityException("Parse keyset failed");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x001d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(byte[] r3, byte[] r4, java.lang.String r5, com.google.android.gms.internal.ads.Wk r6) {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x0005
            goto L_0x0083
        L_0x0005:
            r1 = 11
            byte[] r5 = android.util.Base64.decode(r5, r1)     // Catch:{ GeneralSecurityException -> 0x001b }
            com.google.android.gms.internal.ads.mq r1 = new com.google.android.gms.internal.ads.mq     // Catch:{ IOException -> 0x001d }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x001d }
            r2.<init>(r5)     // Catch:{ IOException -> 0x001d }
            r5 = 6
            r1.<init>((int) r5, (java.lang.Object) r2)     // Catch:{ IOException -> 0x001d }
            com.google.android.gms.internal.ads.Kq r5 = com.google.android.gms.internal.ads.C7.h(r1)     // Catch:{ IOException -> 0x001d }
            goto L_0x003c
        L_0x001b:
            r5 = move-exception
            goto L_0x0025
        L_0x001d:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException     // Catch:{ GeneralSecurityException -> 0x001b }
            java.lang.String r1 = "Parse keyset failed"
            r5.<init>(r1)     // Catch:{ GeneralSecurityException -> 0x001b }
            throw r5     // Catch:{ GeneralSecurityException -> 0x001b }
        L_0x0025:
            java.lang.String r1 = "Failed to get keysethandle"
            java.lang.String r2 = r5.toString()
            java.lang.String r1 = r1.concat(r2)
            P1.F.m(r1)
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "CryptoUtils.getHandle"
            r1.h(r2, r5)
            r5 = r0
        L_0x003c:
            if (r5 == 0) goto L_0x0083
            com.google.android.gms.internal.ads.sr r1 = com.google.android.gms.internal.ads.Zw.a()     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            java.lang.Object r5 = r5.w(r1)     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            com.google.android.gms.internal.ads.Iw r5 = (com.google.android.gms.internal.ads.Iw) r5     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            byte[] r3 = r5.a(r3, r4)     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            java.util.concurrent.ConcurrentHashMap r4 = r6.f12631a     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            java.lang.String r5 = "ds"
            java.lang.String r1 = "1"
            r4.put(r5, r1)     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            java.lang.String r4 = new java.lang.String     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            java.lang.String r5 = "UTF-8"
            r4.<init>(r3, r5)     // Catch:{ GeneralSecurityException -> 0x0061, UnsupportedEncodingException -> 0x005f, UnsupportedOperationException -> 0x005d }
            return r4
        L_0x005d:
            r3 = move-exception
            goto L_0x0062
        L_0x005f:
            r3 = move-exception
            goto L_0x0062
        L_0x0061:
            r3 = move-exception
        L_0x0062:
            java.lang.String r4 = "Failed to decrypt "
            java.lang.String r5 = r3.toString()
            java.lang.String r4 = r4.concat(r5)
            P1.F.m(r4)
            L1.m r4 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r4 = r4.f2714g
            java.lang.String r5 = "CryptoUtils.decrypt"
            r4.h(r5, r3)
            java.util.concurrent.ConcurrentHashMap r4 = r6.f12631a
            java.lang.String r5 = "dsf"
            java.lang.String r3 = r3.toString()
            r4.put(r5, r3)
        L_0x0083:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Hq.a(byte[], byte[], java.lang.String, com.google.android.gms.internal.ads.Wk):java.lang.String");
    }
}

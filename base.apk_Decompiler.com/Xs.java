package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Mac;
import m2.b;

public final class Xs implements C1797uz, Hi {

    /* renamed from: r  reason: collision with root package name */
    public int f12765r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f12766s;

    /* renamed from: t  reason: collision with root package name */
    public Object f12767t;

    /* renamed from: u  reason: collision with root package name */
    public Object f12768u;

    public Xs() {
        this.f12766s = new Object();
        this.f12767t = null;
        this.f12768u = null;
        this.f12765r = 0;
    }

    public byte[] a(int i6, byte[] bArr) {
        if (i6 <= this.f12765r) {
            ZA za = (ZA) this.f12766s;
            ((Mac) za.get()).update(bArr);
            return Arrays.copyOf(((Mac) za.get()).doFinal(), i6);
        }
        throw new InvalidAlgorithmParameterException("tag size too big");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        if (r10 == false) goto L_0x01b8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x019d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(com.google.android.gms.internal.ads.A5 r9, com.google.android.gms.internal.ads.C1712t1 r10) {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.C5 r0 = r9.x()
            java.lang.String r0 = r0.E()
            com.google.android.gms.internal.ads.jB r1 = r9.z()
            byte[] r1 = r1.b()
            com.google.android.gms.internal.ads.jB r2 = r9.y()
            byte[] r2 = r2.b()
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            r4 = 0
            if (r3 != 0) goto L_0x01b8
            if (r2 == 0) goto L_0x01b8
            int r3 = r2.length
            if (r3 != 0) goto L_0x0026
            goto L_0x01b8
        L_0x0026:
            java.lang.Object r3 = r8.f12767t
            java.io.File r3 = (java.io.File) r3
            com.google.android.gms.internal.ads.C7.X(r3)
            r3.mkdirs()
            java.io.File r5 = com.google.android.gms.internal.ads.C7.N(r3, r0)
            r5.mkdirs()
            java.lang.String r5 = "pcam.jar"
            java.io.File r6 = com.google.android.gms.internal.ads.C7.D(r0, r5, r3)
            if (r1 == 0) goto L_0x0048
            int r7 = r1.length
            if (r7 <= 0) goto L_0x0048
            boolean r1 = com.google.android.gms.internal.ads.C7.f0(r6, r1)
            if (r1 == 0) goto L_0x01b8
        L_0x0048:
            java.lang.String r1 = "pcbc"
            java.io.File r0 = com.google.android.gms.internal.ads.C7.D(r0, r1, r3)
            boolean r0 = com.google.android.gms.internal.ads.C7.f0(r0, r2)
            if (r0 == 0) goto L_0x01b8
            com.google.android.gms.internal.ads.C5 r0 = r9.x()
            java.lang.String r0 = r0.E()
            java.io.File r0 = com.google.android.gms.internal.ads.C7.D(r0, r5, r3)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L_0x0070
            if (r10 == 0) goto L_0x0070
            boolean r10 = com.google.android.gms.internal.ads.C1712t1.v(r0)     // Catch:{ GeneralSecurityException -> 0x006d }
            goto L_0x006e
        L_0x006d:
            r10 = r4
        L_0x006e:
            if (r10 == 0) goto L_0x01b8
        L_0x0070:
            com.google.android.gms.internal.ads.C5 r10 = r9.x()
            java.lang.String r10 = r10.E()
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r2 = 1
            if (r0 == 0) goto L_0x0082
        L_0x007f:
            r9 = r4
            goto L_0x0172
        L_0x0082:
            java.io.File r0 = com.google.android.gms.internal.ads.C7.D(r10, r5, r3)
            java.io.File r3 = com.google.android.gms.internal.ads.C7.D(r10, r1, r3)
            java.io.File r6 = r8.e()
            java.io.File r5 = com.google.android.gms.internal.ads.C7.D(r10, r5, r6)
            java.io.File r6 = r8.e()
            java.io.File r10 = com.google.android.gms.internal.ads.C7.D(r10, r1, r6)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L_0x00a7
            boolean r0 = r0.renameTo(r5)
            if (r0 != 0) goto L_0x00a7
            goto L_0x007f
        L_0x00a7:
            boolean r0 = r3.exists()
            if (r0 == 0) goto L_0x007f
            boolean r10 = r3.renameTo(r10)
            if (r10 == 0) goto L_0x007f
            com.google.android.gms.internal.ads.B5 r10 = com.google.android.gms.internal.ads.C5.z()
            com.google.android.gms.internal.ads.C5 r0 = r9.x()
            java.lang.String r0 = r0.E()
            r10.d()
            com.google.android.gms.internal.ads.yB r1 = r10.f17338s
            com.google.android.gms.internal.ads.C5 r1 = (com.google.android.gms.internal.ads.C5) r1
            com.google.android.gms.internal.ads.C5.J(r1, r0)
            com.google.android.gms.internal.ads.C5 r0 = r9.x()
            java.lang.String r0 = r0.D()
            r10.d()
            com.google.android.gms.internal.ads.yB r1 = r10.f17338s
            com.google.android.gms.internal.ads.C5 r1 = (com.google.android.gms.internal.ads.C5) r1
            com.google.android.gms.internal.ads.C5.F(r1, r0)
            com.google.android.gms.internal.ads.C5 r0 = r9.x()
            long r0 = r0.w()
            r10.d()
            com.google.android.gms.internal.ads.yB r3 = r10.f17338s
            com.google.android.gms.internal.ads.C5 r3 = (com.google.android.gms.internal.ads.C5) r3
            com.google.android.gms.internal.ads.C5.G(r3, r0)
            com.google.android.gms.internal.ads.C5 r0 = r9.x()
            long r0 = r0.y()
            r10.d()
            com.google.android.gms.internal.ads.yB r3 = r10.f17338s
            com.google.android.gms.internal.ads.C5 r3 = (com.google.android.gms.internal.ads.C5) r3
            com.google.android.gms.internal.ads.C5.I(r3, r0)
            com.google.android.gms.internal.ads.C5 r9 = r9.x()
            long r0 = r9.x()
            r10.d()
            com.google.android.gms.internal.ads.yB r9 = r10.f17338s
            com.google.android.gms.internal.ads.C5 r9 = (com.google.android.gms.internal.ads.C5) r9
            com.google.android.gms.internal.ads.C5.H(r9, r0)
            com.google.android.gms.internal.ads.yB r9 = r10.b()
            com.google.android.gms.internal.ads.C5 r9 = (com.google.android.gms.internal.ads.C5) r9
            com.google.android.gms.internal.ads.C5 r10 = r8.c(r2)
            java.lang.Object r0 = r8.f12768u
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0
            android.content.SharedPreferences$Editor r0 = r0.edit()
            int r1 = r8.f12765r
            if (r10 == 0) goto L_0x0150
            java.lang.String r3 = r9.E()
            java.lang.String r5 = r10.E()
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0150
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "FBAMTD"
            r3.<init>(r5)
            int r5 = r1 + -1
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            byte[] r10 = r10.d()
            java.lang.String r10 = m2.b.b(r10)
            r0.putString(r3, r10)
        L_0x0150:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r3 = "LATMTD"
            r10.<init>(r3)
            int r1 = r1 + -1
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            byte[] r9 = r9.d()
            java.lang.String r9 = m2.b.b(r9)
            r0.putString(r10, r9)
            boolean r9 = r0.commit()
            if (r9 == 0) goto L_0x007f
            r9 = r2
        L_0x0172:
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            com.google.android.gms.internal.ads.C5 r0 = r8.c(r2)
            if (r0 == 0) goto L_0x0184
            java.lang.String r0 = r0.E()
            r10.add(r0)
        L_0x0184:
            r0 = 2
            com.google.android.gms.internal.ads.C5 r0 = r8.c(r0)
            if (r0 == 0) goto L_0x0192
            java.lang.String r0 = r0.E()
            r10.add(r0)
        L_0x0192:
            java.io.File r0 = r8.e()
            java.io.File[] r0 = r0.listFiles()
            int r1 = r0.length
        L_0x019b:
            if (r4 >= r1) goto L_0x01b7
            r2 = r0[r4]
            java.lang.String r2 = r2.getName()
            boolean r3 = r10.contains(r2)
            if (r3 != 0) goto L_0x01b4
            java.io.File r3 = r8.e()
            java.io.File r2 = com.google.android.gms.internal.ads.C7.N(r3, r2)
            com.google.android.gms.internal.ads.C7.X(r2)
        L_0x01b4:
            int r4 = r4 + 1
            goto L_0x019b
        L_0x01b7:
            return r9
        L_0x01b8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xs.b(com.google.android.gms.internal.ads.A5, com.google.android.gms.internal.ads.t1):boolean");
    }

    public C5 c(int i6) {
        String str;
        int i7 = this.f12765r;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f12768u;
        if (i6 == 1) {
            StringBuilder sb = new StringBuilder("LATMTD");
            sb.append(i7 - 1);
            str = sharedPreferences.getString(sb.toString(), (String) null);
        } else {
            StringBuilder sb2 = new StringBuilder("FBAMTD");
            sb2.append(i7 - 1);
            str = sharedPreferences.getString(sb2.toString(), (String) null);
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                byte[] m6 = b.m(str);
                C5 B6 = C5.B(C1283jB.v(m6, 0, m6.length));
                String E = B6.E();
                File D5 = C7.D(E, "pcam.jar", e());
                if (!D5.exists()) {
                    D5 = C7.D(E, "pcam", e());
                }
                File D6 = C7.D(E, "pcbc", e());
                if (!D5.exists() || !D6.exists()) {
                    return null;
                }
                return B6;
            } catch (IB unused) {
            }
        }
        return null;
    }

    public void d() {
        boolean z3;
        HandlerThread handlerThread;
        synchronized (this.f12766s) {
            try {
                if (this.f12765r > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C7.k0(z3);
                int i6 = this.f12765r - 1;
                this.f12765r = i6;
                if (i6 == 0 && (handlerThread = (HandlerThread) this.f12768u) != null) {
                    handlerThread.quit();
                    this.f12768u = null;
                    this.f12767t = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public File e() {
        File file = new File((File) this.f12766s, Integer.toString(this.f12765r - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public void k(Object obj) {
        ((C0937bG) obj).b(0, ((C1157gF) this.f12766s).f14274a, (OF) this.f12767t, (TF) this.f12768u, this.f12765r);
    }

    public Xs(Fu fu, C1262iq iqVar) {
        C1945yE yEVar = new C1945yE(18);
        this.f12766s = fu;
        this.f12767t = iqVar;
        this.f12768u = yEVar;
        this.f12765r = 1048576;
    }

    public /* synthetic */ Xs(C1157gF gFVar, OF of, TF tf, int i6) {
        this.f12766s = gFVar;
        this.f12767t = of;
        this.f12768u = tf;
        this.f12765r = i6;
    }

    public Xs(Context context, int i6) {
        this.f12768u = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        C7.q(dir, false);
        this.f12766s = dir;
        File dir2 = context.getDir("tmppccache", 0);
        C7.q(dir2, true);
        this.f12767t = dir2;
        this.f12765r = i6;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Xs(java.lang.String r6, javax.crypto.spec.SecretKeySpec r7) {
        /*
            r5 = this;
            r5.<init>()
            com.google.android.gms.internal.ads.ZA r0 = new com.google.android.gms.internal.ads.ZA
            r1 = 0
            r0.<init>(r1, r5)
            r5.f12766s = r0
            r1 = 2
            boolean r2 = com.google.android.gms.internal.ads.I7.q(r1)
            if (r2 == 0) goto L_0x008f
            r5.f12767t = r6
            r5.f12768u = r7
            byte[] r7 = r7.getEncoded()
            int r7 = r7.length
            r2 = 16
            if (r7 < r2) goto L_0x0087
            int r7 = r6.hashCode()
            r2 = 1
            r3 = 3
            r4 = 4
            switch(r7) {
                case -1823053428: goto L_0x0052;
                case 392315023: goto L_0x0048;
                case 392315118: goto L_0x003e;
                case 392316170: goto L_0x0034;
                case 392317873: goto L_0x002a;
                default: goto L_0x0029;
            }
        L_0x0029:
            goto L_0x005c
        L_0x002a:
            java.lang.String r7 = "HMACSHA512"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x005c
            r7 = r4
            goto L_0x005d
        L_0x0034:
            java.lang.String r7 = "HMACSHA384"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x005c
            r7 = r3
            goto L_0x005d
        L_0x003e:
            java.lang.String r7 = "HMACSHA256"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x005c
            r7 = r1
            goto L_0x005d
        L_0x0048:
            java.lang.String r7 = "HMACSHA224"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x005c
            r7 = r2
            goto L_0x005d
        L_0x0052:
            java.lang.String r7 = "HMACSHA1"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x005c
            r7 = 0
            goto L_0x005d
        L_0x005c:
            r7 = -1
        L_0x005d:
            if (r7 == 0) goto L_0x007f
            if (r7 == r2) goto L_0x007c
            if (r7 == r1) goto L_0x0079
            if (r7 == r3) goto L_0x0076
            if (r7 != r4) goto L_0x006a
            r6 = 64
            goto L_0x0081
        L_0x006a:
            java.lang.String r7 = "unknown Hmac algorithm: "
            java.lang.String r6 = r7.concat(r6)
            java.security.NoSuchAlgorithmException r7 = new java.security.NoSuchAlgorithmException
            r7.<init>(r6)
            throw r7
        L_0x0076:
            r6 = 48
            goto L_0x0081
        L_0x0079:
            r6 = 32
            goto L_0x0081
        L_0x007c:
            r6 = 28
            goto L_0x0081
        L_0x007f:
            r6 = 20
        L_0x0081:
            r5.f12765r = r6
            r0.get()
            return
        L_0x0087:
            java.security.InvalidAlgorithmParameterException r6 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r7 = "key size too small, need at least 16 bytes"
            r6.<init>(r7)
            throw r6
        L_0x008f:
            java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
            java.lang.String r7 = "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xs.<init>(java.lang.String, javax.crypto.spec.SecretKeySpec):void");
    }
}

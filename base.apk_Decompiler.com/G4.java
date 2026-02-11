package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class G4 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f9715a = false;

    /* renamed from: b  reason: collision with root package name */
    public static MessageDigest f9716b;

    /* renamed from: c  reason: collision with root package name */
    public static final Object f9717c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final Object f9718d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static final CountDownLatch f9719e = new CountDownLatch(1);

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006f A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.A4 a(java.lang.String r9, byte[] r10) {
        /*
            r0 = 255(0xff, float:3.57E-43)
            int r1 = r10.length
            r2 = 0
            r3 = 0
            if (r1 > 0) goto L_0x0009
        L_0x0007:
            r4 = r2
            goto L_0x0028
        L_0x0009:
            int r1 = r1 + 254
            java.util.Vector r4 = new java.util.Vector
            r4.<init>()
            r5 = r3
        L_0x0011:
            int r6 = r1 / 255
            if (r5 >= r6) goto L_0x0028
            int r6 = r5 * 255
            int r7 = r10.length     // Catch:{ IndexOutOfBoundsException -> 0x0007 }
            int r8 = r7 - r6
            if (r8 <= r0) goto L_0x001e
            int r7 = r6 + 255
        L_0x001e:
            byte[] r6 = java.util.Arrays.copyOfRange(r10, r6, r7)     // Catch:{ IndexOutOfBoundsException -> 0x0007 }
            r4.add(r6)     // Catch:{ IndexOutOfBoundsException -> 0x0007 }
            int r5 = r5 + 1
            goto L_0x0011
        L_0x0028:
            if (r4 == 0) goto L_0x006f
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x0031
            goto L_0x006f
        L_0x0031:
            com.google.android.gms.internal.ads.A4 r0 = com.google.android.gms.internal.ads.B4.w()
            int r1 = r4.size()
            r2 = r3
        L_0x003a:
            if (r2 >= r1) goto L_0x0059
            java.lang.Object r5 = r4.get(r2)
            byte[] r5 = (byte[]) r5
            byte[] r5 = d(r5, r9, r3)
            r6 = 256(0x100, float:3.59E-43)
            com.google.android.gms.internal.ads.hB r5 = com.google.android.gms.internal.ads.C1283jB.v(r5, r3, r6)
            r0.d()
            com.google.android.gms.internal.ads.yB r6 = r0.f17338s
            com.google.android.gms.internal.ads.B4 r6 = (com.google.android.gms.internal.ads.B4) r6
            com.google.android.gms.internal.ads.B4.x(r6, r5)
            int r2 = r2 + 1
            goto L_0x003a
        L_0x0059:
            byte[] r9 = c(r10)
            com.google.android.gms.internal.ads.hB r10 = com.google.android.gms.internal.ads.C1283jB.f14671s
            int r10 = r9.length
            com.google.android.gms.internal.ads.hB r9 = com.google.android.gms.internal.ads.C1283jB.v(r9, r3, r10)
            r0.d()
            com.google.android.gms.internal.ads.yB r10 = r0.f17338s
            com.google.android.gms.internal.ads.B4 r10 = (com.google.android.gms.internal.ads.B4) r10
            com.google.android.gms.internal.ads.B4.y(r10, r9)
            return r0
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.G4.a(java.lang.String, byte[]):com.google.android.gms.internal.ads.A4");
    }

    public static void b() {
        synchronized (f9718d) {
            try {
                if (!f9715a) {
                    f9715a = true;
                    new Thread(new C1097f(1)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static byte[] c(byte[] bArr) {
        byte[] digest;
        synchronized (f9717c) {
            try {
                b();
                MessageDigest messageDigest = null;
                try {
                    if (f9719e.await(2, TimeUnit.SECONDS)) {
                        MessageDigest messageDigest2 = f9716b;
                        if (messageDigest2 != null) {
                            messageDigest = messageDigest2;
                        }
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest != null) {
                    messageDigest.reset();
                    messageDigest.update(bArr);
                    digest = f9716b.digest();
                } else {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return digest;
    }

    public static byte[] d(byte[] bArr, String str, boolean z3) {
        int i6;
        byte[] bArr2;
        int length = bArr.length;
        if (true != z3) {
            i6 = 255;
        } else {
            i6 = 239;
        }
        if (length > i6) {
            C1190h4 W6 = C1627r4.W();
            W6.d();
            C1627r4.E((C1627r4) W6.f17338s, 4096);
            bArr = ((C1627r4) W6.b()).d();
        }
        int i7 = i6 + 1;
        int length2 = bArr.length;
        byte b6 = (byte) length2;
        if (length2 < i6) {
            byte[] bArr3 = new byte[(i6 - length2)];
            new SecureRandom().nextBytes(bArr3);
            bArr2 = ByteBuffer.allocate(i7).put(b6).put(bArr).put(bArr3).array();
        } else {
            bArr2 = ByteBuffer.allocate(i7).put(b6).put(bArr).array();
        }
        if (z3) {
            bArr2 = ByteBuffer.allocate(256).put(c(bArr2)).put(bArr2).array();
        }
        byte[] bArr4 = new byte[256];
        H4[] h4Arr = new N4().f10952G2;
        for (int i8 = 0; i8 < 12; i8++) {
            h4Arr[i8].a(bArr2, bArr4);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            C4 c42 = new C4(0, str.getBytes("UTF-8"));
            int i9 = 0;
            byte b7 = 0;
            for (int i10 = 0; i10 < 256; i10++) {
                i9 = (i9 + 1) & 255;
                byte[] bArr5 = c42.f9090r;
                byte b8 = bArr5[i9];
                b7 = (b7 + b8) & 255;
                bArr5[i9] = bArr5[b7];
                bArr5[b7] = b8;
                bArr4[i10] = (byte) (bArr5[(bArr5[i9] + b8) & 255] ^ bArr4[i10]);
            }
        }
        return bArr4;
    }
}

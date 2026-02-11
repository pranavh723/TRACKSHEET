package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.c1  reason: case insensitive filesystem */
public final class C0966c1 implements C1361l1, Fu {

    /* renamed from: u  reason: collision with root package name */
    public static final long[] f13612u = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: v  reason: collision with root package name */
    public static final byte[] f13613v = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};

    /* renamed from: w  reason: collision with root package name */
    public static final byte[] f13614w = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: r  reason: collision with root package name */
    public int f13615r;

    /* renamed from: s  reason: collision with root package name */
    public int f13616s;

    /* renamed from: t  reason: collision with root package name */
    public Object f13617t;

    public C0966c1(int i6) {
        switch (i6) {
            case 5:
                this.f13617t = new C0956br(6);
                this.f13615r = 8000;
                this.f13616s = 8000;
                return;
            default:
                this.f13617t = new byte[8];
                return;
        }
    }

    public static long d(int i6, boolean z3, byte[] bArr) {
        long j = ((long) bArr[0]) & 255;
        if (z3) {
            j &= ~f13612u[i6 - 1];
        }
        for (int i7 = 1; i7 < i6; i7++) {
            j = (j << 8) | (((long) bArr[i7]) & 255);
        }
        return j;
    }

    public static final void f(ByteBuffer byteBuffer, long j, int i6, int i7, boolean z3) {
        byte b6;
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        boolean z6 = false;
        byteBuffer.put((byte) 0);
        if (true != z3) {
            b6 = 0;
        } else {
            b6 = 2;
        }
        byteBuffer.put(b6);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i6);
        byteBuffer.putInt(0);
        long j5 = (long) i7;
        if ((j5 >> 8) == 0) {
            z6 = true;
        }
        I7.P(j5, "out of range: %s", z6);
        byteBuffer.put((byte) ((int) j5));
    }

    public int a() {
        return this.f13615r;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e6, code lost:
        r2.add(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ed, code lost:
        if (r2.size() >= r12) goto L_0x0101;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0145, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0148, code lost:
        Q1.j.g("HashManager: Unable to convert to Base64.", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:?, code lost:
        return "";
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String b(java.util.ArrayList r18, java.util.ArrayList r19) {
        /*
            r17 = this;
            r1 = r17
            r0 = r19
            com.google.android.gms.internal.ads.w2 r2 = new com.google.android.gms.internal.ads.w2
            r3 = 4
            r2.<init>(r3)
            java.util.Collections.sort(r0, r2)
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r4 = 0
        L_0x0013:
            int r5 = r0.size()
            java.lang.String r6 = ""
            if (r4 >= r5) goto L_0x0101
            java.lang.Object r5 = r0.get(r4)
            com.google.android.gms.internal.ads.W5 r5 = (com.google.android.gms.internal.ads.W5) r5
            int r5 = r5.f12510e
            r7 = r18
            java.lang.Object r5 = r7.get(r5)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.text.Normalizer$Form r8 = java.text.Normalizer.Form.NFKC
            java.lang.String r5 = java.text.Normalizer.normalize(r5, r8)
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r5 = r5.toLowerCase(r8)
            java.lang.String r8 = "\n"
            java.lang.String[] r5 = r5.split(r8)
            int r8 = r5.length
            if (r8 != 0) goto L_0x0042
            goto L_0x00fd
        L_0x0042:
            r8 = 0
        L_0x0043:
            int r9 = r5.length
            if (r8 >= r9) goto L_0x00fd
            r9 = r5[r8]
            java.lang.String r10 = "'"
            boolean r10 = r9.contains(r10)
            if (r10 == 0) goto L_0x00b4
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            r12 = 1
            r13 = 0
        L_0x0057:
            int r14 = r12 + 2
            int r15 = r10.length()
            if (r14 > r15) goto L_0x00a3
            char r15 = r10.charAt(r12)
            r3 = 39
            if (r15 != r3) goto L_0x009e
            int r3 = r12 + -1
            char r3 = r10.charAt(r3)
            r13 = 32
            if (r3 == r13) goto L_0x0096
            int r3 = r12 + 1
            char r15 = r10.charAt(r3)
            r16 = 1
            r11 = 115(0x73, float:1.61E-43)
            if (r15 == r11) goto L_0x0085
            char r3 = r10.charAt(r3)
            r11 = 83
            if (r3 != r11) goto L_0x0098
        L_0x0085:
            int r3 = r10.length()
            if (r14 == r3) goto L_0x0091
            char r3 = r10.charAt(r14)
            if (r3 != r13) goto L_0x0098
        L_0x0091:
            r10.insert(r12, r13)
            r12 = r14
            goto L_0x009b
        L_0x0096:
            r16 = 1
        L_0x0098:
            r10.setCharAt(r12, r13)
        L_0x009b:
            r13 = r16
            goto L_0x00a0
        L_0x009e:
            r16 = 1
        L_0x00a0:
            int r12 = r12 + 1
            goto L_0x0057
        L_0x00a3:
            r16 = 1
            if (r13 == 0) goto L_0x00ac
            java.lang.String r3 = r10.toString()
            goto L_0x00ad
        L_0x00ac:
            r3 = 0
        L_0x00ad:
            if (r3 != 0) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r9 = r3
        L_0x00b1:
            r3 = r16
            goto L_0x00b7
        L_0x00b4:
            r16 = 1
            goto L_0x00b1
        L_0x00b7:
            java.lang.String[] r3 = com.google.android.gms.internal.ads.Ih.p(r9, r3)
            int r9 = r3.length
            int r10 = r1.f13616s
            if (r9 >= r10) goto L_0x00c1
            goto L_0x00f9
        L_0x00c1:
            r9 = 0
        L_0x00c2:
            int r11 = r3.length
            int r12 = r1.f13615r
            if (r9 >= r11) goto L_0x00f2
            r13 = r6
            r11 = 0
        L_0x00c9:
            if (r11 >= r10) goto L_0x00e6
            int r14 = r9 + r11
            int r15 = r3.length
            if (r14 < r15) goto L_0x00d1
            goto L_0x00f2
        L_0x00d1:
            if (r11 <= 0) goto L_0x00d9
            java.lang.String r15 = " "
            java.lang.String r13 = r13.concat(r15)
        L_0x00d9:
            r14 = r3[r14]
            java.lang.String r14 = java.lang.String.valueOf(r14)
            java.lang.String r13 = r13.concat(r14)
            int r11 = r11 + 1
            goto L_0x00c9
        L_0x00e6:
            r2.add(r13)
            int r11 = r2.size()
            if (r11 >= r12) goto L_0x0101
            int r9 = r9 + 1
            goto L_0x00c2
        L_0x00f2:
            int r3 = r2.size()
            if (r3 < r12) goto L_0x00f9
            goto L_0x0101
        L_0x00f9:
            int r8 = r8 + 1
            goto L_0x0043
        L_0x00fd:
            int r4 = r4 + 1
            goto L_0x0013
        L_0x0101:
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r0 = 4096(0x1000, float:5.74E-42)
            r3.<init>(r0)
            android.util.Base64OutputStream r4 = new android.util.Base64OutputStream
            r0 = 10
            r4.<init>(r3, r0)
            java.util.Iterator r0 = r2.iterator()
        L_0x0113:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0131
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r1.f13617t     // Catch:{ IOException -> 0x012b }
            com.google.android.gms.internal.ads.a6 r5 = (com.google.android.gms.internal.ads.C0882a6) r5     // Catch:{ IOException -> 0x012b }
            byte[] r2 = r5.m1(r2)     // Catch:{ IOException -> 0x012b }
            r4.write(r2)     // Catch:{ IOException -> 0x012b }
            goto L_0x0113
        L_0x012b:
            r0 = move-exception
            java.lang.String r2 = "Error while writing hash to byteStream"
            Q1.j.g(r2, r0)
        L_0x0131:
            java.lang.String r2 = "HashManager: Unable to convert to Base64."
            r4.close()     // Catch:{ IOException -> 0x0137 }
            goto L_0x013b
        L_0x0137:
            r0 = move-exception
            Q1.j.g(r2, r0)
        L_0x013b:
            r3.close()     // Catch:{ IOException -> 0x0145, all -> 0x0143 }
            java.lang.String r6 = r3.toString()     // Catch:{ IOException -> 0x0145, all -> 0x0143 }
            goto L_0x014b
        L_0x0143:
            r0 = move-exception
            goto L_0x0147
        L_0x0145:
            r0 = move-exception
            goto L_0x0148
        L_0x0147:
            throw r0
        L_0x0148:
            Q1.j.g(r2, r0)
        L_0x014b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0966c1.b(java.util.ArrayList, java.util.ArrayList):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v19, resolved type: byte[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(com.google.android.gms.internal.ads.C1856wD r24, java.util.List r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            java.nio.ByteBuffer r2 = r1.f17341e
            r2.getClass()
            int r2 = r2.limit()
            java.nio.ByteBuffer r3 = r1.f17341e
            int r3 = r3.position()
            int r2 = r2 - r3
            if (r2 != 0) goto L_0x0017
            return
        L_0x0017:
            int r2 = r0.f13615r
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = 2
            if (r2 != r6) goto L_0x0035
            int r2 = r25.size()
            if (r2 == r4) goto L_0x002c
            int r2 = r25.size()
            r7 = 3
            if (r2 != r7) goto L_0x0035
        L_0x002c:
            r2 = r25
            java.lang.Object r2 = r2.get(r3)
            r5 = r2
            byte[] r5 = (byte[]) r5
        L_0x0035:
            java.nio.ByteBuffer r2 = r1.f17341e
            int r7 = r2.position()
            int r8 = r2.limit()
            int r9 = r8 - r7
            int r10 = r0.f13615r
            int r11 = r9 + 255
            r12 = 255(0xff, float:3.57E-43)
            int r11 = r11 / r12
            int r13 = r11 + 27
            int r13 = r13 + r9
            if (r10 != r6) goto L_0x0059
            if (r5 == 0) goto L_0x0053
            int r10 = r5.length
            int r10 = r10 + 28
            goto L_0x0055
        L_0x0053:
            r10 = 47
        L_0x0055:
            int r14 = r10 + 44
            int r13 = r13 + r14
            goto L_0x005a
        L_0x0059:
            r10 = r3
        L_0x005a:
            java.lang.Object r14 = r0.f13617t
            java.nio.ByteBuffer r14 = (java.nio.ByteBuffer) r14
            int r14 = r14.capacity()
            if (r14 >= r13) goto L_0x0071
            java.nio.ByteBuffer r13 = java.nio.ByteBuffer.allocate(r13)
            java.nio.ByteOrder r14 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r13 = r13.order(r14)
            r0.f13617t = r13
            goto L_0x0078
        L_0x0071:
            java.lang.Object r13 = r0.f13617t
            java.nio.ByteBuffer r13 = (java.nio.ByteBuffer) r13
            r13.clear()
        L_0x0078:
            java.lang.Object r13 = r0.f13617t
            java.nio.ByteBuffer r13 = (java.nio.ByteBuffer) r13
            int r14 = r0.f13615r
            r15 = 22
            if (r14 != r6) goto L_0x00d7
            if (r5 == 0) goto L_0x00c8
            r14 = r15
            r15 = 0
            r17 = 0
            r18 = 1
            r19 = 1
            r22 = r14
            r14 = r13
            r13 = r22
            f(r14, r15, r17, r18, r19)
            int r15 = r5.length
            r25 = r7
            long r6 = (long) r15
            r16 = 8
            long r16 = r6 >> r16
            r20 = 0
            int r16 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r16 != 0) goto L_0x00a5
            r12 = r4
            goto L_0x00a6
        L_0x00a5:
            r12 = r3
        L_0x00a6:
            java.lang.String r4 = "out of range: %s"
            com.google.android.gms.internal.ads.I7.P(r6, r4, r12)
            int r4 = (int) r6
            byte r4 = (byte) r4
            r14.put(r4)
            r14.put(r5)
            byte[] r4 = r14.array()
            int r5 = r14.arrayOffset()
            int r15 = r15 + 28
            int r4 = com.google.android.gms.internal.ads.So.l(r5, r15, r3, r4)
            r14.putInt(r13, r4)
            r14.position(r15)
            goto L_0x00d1
        L_0x00c8:
            r25 = r7
            r14 = r13
            r13 = r15
            byte[] r4 = f13613v
            r14.put(r4)
        L_0x00d1:
            byte[] r4 = f13614w
            r14.put(r4)
            goto L_0x00db
        L_0x00d7:
            r25 = r7
            r14 = r13
            r13 = r15
        L_0x00db:
            byte r4 = r2.get(r3)
            int r5 = r2.limit()
            r6 = 1
            if (r5 <= r6) goto L_0x00eb
            byte r5 = r2.get(r6)
            goto L_0x00ec
        L_0x00eb:
            r5 = r3
        L_0x00ec:
            long r4 = com.google.android.gms.internal.ads.C1554pb.u(r4, r5)
            r6 = 48000(0xbb80, double:2.3715E-319)
            long r4 = r4 * r6
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r6
            int r4 = (int) r4
            int r5 = r0.f13616s
            int r5 = r5 + r4
            r0.f13616s = r5
            int r4 = r0.f13615r
            long r5 = (long) r5
            r18 = 0
            r16 = r4
            r17 = r11
            r4 = r13
            r13 = r14
            r14 = r5
            f(r13, r14, r16, r17, r18)
            r14 = r13
            r5 = r3
        L_0x010f:
            if (r5 >= r11) goto L_0x0124
            r6 = 255(0xff, float:3.57E-43)
            if (r9 < r6) goto L_0x011c
            r7 = -1
            r14.put(r7)
            int r9 = r9 + -255
            goto L_0x0121
        L_0x011c:
            byte r7 = (byte) r9
            r14.put(r7)
            r9 = r3
        L_0x0121:
            int r5 = r5 + 1
            goto L_0x010f
        L_0x0124:
            r7 = r25
        L_0x0126:
            if (r7 >= r8) goto L_0x0132
            byte r5 = r2.get(r7)
            r14.put(r5)
            int r7 = r7 + 1
            goto L_0x0126
        L_0x0132:
            int r5 = r2.limit()
            r2.position(r5)
            r14.flip()
            int r2 = r0.f13615r
            r5 = 2
            if (r2 != r5) goto L_0x015f
            byte[] r2 = r14.array()
            int r4 = r14.arrayOffset()
            int r4 = r4 + r10
            int r4 = r4 + 44
            int r5 = r14.limit()
            int r6 = r14.position()
            int r5 = r5 - r6
            int r2 = com.google.android.gms.internal.ads.So.l(r4, r5, r3, r2)
            int r10 = r10 + 66
            r14.putInt(r10, r2)
            goto L_0x0177
        L_0x015f:
            byte[] r2 = r14.array()
            int r5 = r14.arrayOffset()
            int r6 = r14.limit()
            int r7 = r14.position()
            int r6 = r6 - r7
            int r2 = com.google.android.gms.internal.ads.So.l(r5, r6, r3, r2)
            r14.putInt(r4, r2)
        L_0x0177:
            int r2 = r0.f13615r
            r21 = 1
            int r2 = r2 + 1
            r0.f13615r = r2
            r0.f13617t = r14
            r1.d()
            java.lang.Object r2 = r0.f13617t
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            int r2 = r2.remaining()
            r1.e(r2)
            java.nio.ByteBuffer r2 = r1.f17341e
            java.lang.Object r3 = r0.f13617t
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            r2.put(r3)
            r1.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0966c1.c(com.google.android.gms.internal.ads.wD, java.util.List):void");
    }

    public int e() {
        return this.f13616s;
    }

    public long g(E e4, boolean z3, boolean z6, int i6) {
        int i7;
        int i8 = this.f13615r;
        byte[] bArr = (byte[]) this.f13617t;
        if (i8 == 0) {
            if (!e4.A(bArr, 0, 1, z3)) {
                return -1;
            }
            byte b6 = bArr[0] & 255;
            int i9 = 0;
            while (true) {
                if (i9 >= 8) {
                    i7 = -1;
                    break;
                }
                i7 = i9 + 1;
                if ((f13612u[i9] & ((long) b6)) != 0) {
                    break;
                }
                i9 = i7;
            }
            this.f13616s = i7;
            if (i7 != -1) {
                this.f13615r = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i10 = this.f13616s;
        if (i10 > i6) {
            this.f13615r = 0;
            return -2;
        }
        if (i10 != 1) {
            e4.A(bArr, 1, i10 - 1, false);
        }
        this.f13615r = 0;
        return d(this.f13616s, z6, bArr);
    }

    public int j() {
        int i6 = this.f13615r;
        if (i6 == -1) {
            return ((C1128fn) this.f13617t).y();
        }
        return i6;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Xu m28a() {
        return new C1313jy((String) null, this.f13615r, this.f13616s, false, (C0956br) this.f13617t);
    }
}

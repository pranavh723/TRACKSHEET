package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.f0  reason: case insensitive filesystem */
public final class C1098f0 implements I {

    /* renamed from: l  reason: collision with root package name */
    public static final int[] f14073l = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f14074m = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: n  reason: collision with root package name */
    public static final byte[] f14075n;

    /* renamed from: o  reason: collision with root package name */
    public static final byte[] f14076o;

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f14077a = new byte[1];

    /* renamed from: b  reason: collision with root package name */
    public boolean f14078b;

    /* renamed from: c  reason: collision with root package name */
    public long f14079c;

    /* renamed from: d  reason: collision with root package name */
    public int f14080d;

    /* renamed from: e  reason: collision with root package name */
    public int f14081e;

    /* renamed from: f  reason: collision with root package name */
    public int f14082f = -1;

    /* renamed from: g  reason: collision with root package name */
    public C1376lG f14083g;

    /* renamed from: h  reason: collision with root package name */
    public C0965c0 f14084h;

    /* renamed from: i  reason: collision with root package name */
    public C0965c0 f14085i = new H();
    public M j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f14086k;

    static {
        int i6 = So.f11890a;
        Charset charset = StandardCharsets.UTF_8;
        f14075n = "#!AMR\n".getBytes(charset);
        f14076o = "#!AMR-WB\n".getBytes(charset);
    }

    public final boolean a(E e4) {
        e4.f9411w = 0;
        byte[] bArr = f14075n;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        e4.B(bArr2, 0, length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f14078b = false;
            e4.k(bArr.length);
            return true;
        }
        e4.f9411w = 0;
        byte[] bArr3 = f14076o;
        int length2 = bArr3.length;
        byte[] bArr4 = new byte[length2];
        e4.B(bArr4, 0, length2, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f14078b = true;
        e4.k(bArr3.length);
        return true;
    }

    public final boolean c(J j5) {
        return a((E) j5);
    }

    public final void e(long j5, long j6) {
        this.f14079c = 0;
        this.f14080d = 0;
        this.f14081e = 0;
    }

    public final void f(K k5) {
        C1376lG lGVar = (C1376lG) k5;
        this.f14083g = lGVar;
        C0965c0 r6 = lGVar.r(0, 1);
        this.f14084h = r6;
        this.f14085i = r6;
        lGVar.q();
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a8 A[Catch:{ EOFException -> 0x00eb }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ac A[Catch:{ EOFException -> 0x00eb }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0131 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0132 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r22, Q3.z r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            com.google.android.gms.internal.ads.c0 r2 = r0.f14084h
            com.google.android.gms.internal.ads.C7.I(r2)
            int r2 = com.google.android.gms.internal.ads.So.f11890a
            r2 = r1
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r2 = r2.f9409u
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L_0x0028
            r2 = r1
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            boolean r2 = r0.a(r2)
            if (r2 == 0) goto L_0x0021
            goto L_0x0028
        L_0x0021:
            java.lang.String r1 = "Could not find AMR header."
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)
            throw r1
        L_0x0028:
            boolean r2 = r0.f14086k
            int[] r6 = f14073l
            int[] r7 = f14074m
            r8 = 1
            if (r2 != 0) goto L_0x006d
            r0.f14086k = r8
            boolean r2 = r0.f14078b
            java.lang.String r9 = "audio/amr-wb"
            if (r8 == r2) goto L_0x003c
            java.lang.String r10 = "audio/amr"
            goto L_0x003d
        L_0x003c:
            r10 = r9
        L_0x003d:
            if (r8 == r2) goto L_0x0041
            java.lang.String r9 = "audio/3gpp"
        L_0x0041:
            if (r8 == r2) goto L_0x0046
            r11 = 8000(0x1f40, float:1.121E-41)
            goto L_0x0048
        L_0x0046:
            r11 = 16000(0x3e80, float:2.2421E-41)
        L_0x0048:
            if (r2 == 0) goto L_0x004f
            r2 = 8
            r2 = r7[r2]
            goto L_0x0052
        L_0x004f:
            r2 = 7
            r2 = r6[r2]
        L_0x0052:
            com.google.android.gms.internal.ads.c0 r12 = r0.f14084h
            com.google.android.gms.internal.ads.yG r13 = new com.google.android.gms.internal.ads.yG
            r13.<init>()
            r13.a(r10)
            r13.d(r9)
            r13.f17742m = r2
            r13.f17725B = r8
            r13.f17726C = r11
            com.google.android.gms.internal.ads.WG r2 = new com.google.android.gms.internal.ads.WG
            r2.<init>(r13)
            r12.f(r2)
        L_0x006d:
            byte[] r2 = r0.f14077a
            java.lang.String r9 = "Illegal AMR "
            java.lang.String r10 = "Invalid padding bits for frame header "
            int r11 = r0.f14081e
            r12 = 0
            r13 = -1
            if (r11 != 0) goto L_0x00ed
            r11 = r1
            com.google.android.gms.internal.ads.E r11 = (com.google.android.gms.internal.ads.E) r11     // Catch:{ EOFException -> 0x00eb }
            r11.f9411w = r12     // Catch:{ EOFException -> 0x00eb }
            r11 = r1
            com.google.android.gms.internal.ads.E r11 = (com.google.android.gms.internal.ads.E) r11     // Catch:{ EOFException -> 0x00eb }
            r11.B(r2, r12, r8, r12)     // Catch:{ EOFException -> 0x00eb }
            byte r2 = r2[r12]     // Catch:{ EOFException -> 0x00eb }
            r11 = r2 & 131(0x83, float:1.84E-43)
            if (r11 > 0) goto L_0x00da
            int r2 = r2 >> 3
            boolean r10 = r0.f14078b     // Catch:{ EOFException -> 0x00eb }
            r2 = r2 & 15
            if (r10 == 0) goto L_0x009b
            r11 = 10
            if (r2 < r11) goto L_0x00a6
            r11 = 13
            if (r2 <= r11) goto L_0x009b
            goto L_0x00a6
        L_0x009b:
            if (r10 != 0) goto L_0x00ba
            r11 = 12
            if (r2 < r11) goto L_0x00a6
            r11 = 14
            if (r2 > r11) goto L_0x00a6
            goto L_0x00ba
        L_0x00a6:
            if (r10 == 0) goto L_0x00ac
            r2 = r7[r2]     // Catch:{ EOFException -> 0x00eb }
        L_0x00aa:
            r11 = r2
            goto L_0x00af
        L_0x00ac:
            r2 = r6[r2]     // Catch:{ EOFException -> 0x00eb }
            goto L_0x00aa
        L_0x00af:
            r0.f14080d = r11     // Catch:{ EOFException -> 0x00eb }
            r0.f14081e = r11
            int r2 = r0.f14082f
            if (r2 != r13) goto L_0x00ed
            r0.f14082f = r11
            goto L_0x00ed
        L_0x00ba:
            java.lang.String r1 = "WB"
            java.lang.String r6 = "NB"
            if (r8 == r10) goto L_0x00c1
            r1 = r6
        L_0x00c1:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x00eb }
            r6.<init>(r9)     // Catch:{ EOFException -> 0x00eb }
            r6.append(r1)     // Catch:{ EOFException -> 0x00eb }
            java.lang.String r1 = " frame type "
            r6.append(r1)     // Catch:{ EOFException -> 0x00eb }
            r6.append(r2)     // Catch:{ EOFException -> 0x00eb }
            java.lang.String r1 = r6.toString()     // Catch:{ EOFException -> 0x00eb }
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)     // Catch:{ EOFException -> 0x00eb }
            throw r1     // Catch:{ EOFException -> 0x00eb }
        L_0x00da:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x00eb }
            r1.<init>(r10)     // Catch:{ EOFException -> 0x00eb }
            r1.append(r2)     // Catch:{ EOFException -> 0x00eb }
            java.lang.String r1 = r1.toString()     // Catch:{ EOFException -> 0x00eb }
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)     // Catch:{ EOFException -> 0x00eb }
            throw r1     // Catch:{ EOFException -> 0x00eb }
        L_0x00eb:
            r1 = r13
            goto L_0x0119
        L_0x00ed:
            com.google.android.gms.internal.ads.c0 r2 = r0.f14085i
            int r1 = r2.c(r1, r11, r8)
            if (r1 != r13) goto L_0x00f6
            goto L_0x00eb
        L_0x00f6:
            int r2 = r0.f14081e
            int r2 = r2 - r1
            r0.f14081e = r2
            if (r2 <= 0) goto L_0x00ff
        L_0x00fd:
            r1 = r12
            goto L_0x0119
        L_0x00ff:
            com.google.android.gms.internal.ads.c0 r14 = r0.f14085i
            long r1 = r0.f14079c
            int r3 = r0.f14080d
            r17 = 1
            r19 = 0
            r20 = 0
            r15 = r1
            r18 = r3
            r14.e(r15, r17, r18, r19, r20)
            long r1 = r0.f14079c
            r6 = 20000(0x4e20, double:9.8813E-320)
            long r1 = r1 + r6
            r0.f14079c = r1
            goto L_0x00fd
        L_0x0119:
            com.google.android.gms.internal.ads.M r2 = r0.j
            if (r2 == 0) goto L_0x011e
            goto L_0x012f
        L_0x011e:
            com.google.android.gms.internal.ads.M r2 = new com.google.android.gms.internal.ads.M
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r6, r4)
            r0.j = r2
            com.google.android.gms.internal.ads.lG r3 = r0.f14083g
            r3.t(r2)
        L_0x012f:
            if (r1 != r13) goto L_0x0132
            return r13
        L_0x0132:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1098f0.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}

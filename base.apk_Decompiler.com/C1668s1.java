package com.google.android.gms.internal.ads;

import B2.C0044k0;
import Q3.L;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: com.google.android.gms.internal.ads.s1  reason: case insensitive filesystem */
public final class C1668s1 implements I {

    /* renamed from: J  reason: collision with root package name */
    public static final byte[] f16366J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: K  reason: collision with root package name */
    public static final WG f16367K;

    /* renamed from: A  reason: collision with root package name */
    public int f16368A;

    /* renamed from: B  reason: collision with root package name */
    public int f16369B;

    /* renamed from: C  reason: collision with root package name */
    public int f16370C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f16371D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public K f16372F;

    /* renamed from: G  reason: collision with root package name */
    public C0965c0[] f16373G;

    /* renamed from: H  reason: collision with root package name */
    public C0965c0[] f16374H;
    public boolean I;

    /* renamed from: a  reason: collision with root package name */
    public final Q1 f16375a;

    /* renamed from: b  reason: collision with root package name */
    public final int f16376b;

    /* renamed from: c  reason: collision with root package name */
    public final List f16377c;

    /* renamed from: d  reason: collision with root package name */
    public final SparseArray f16378d;

    /* renamed from: e  reason: collision with root package name */
    public final C1128fn f16379e = new C1128fn(Ih.f10311Z);

    /* renamed from: f  reason: collision with root package name */
    public final C1128fn f16380f = new C1128fn(6);

    /* renamed from: g  reason: collision with root package name */
    public final C1128fn f16381g = new C1128fn();

    /* renamed from: h  reason: collision with root package name */
    public final byte[] f16382h;

    /* renamed from: i  reason: collision with root package name */
    public final C1128fn f16383i;
    public final Xi j = new Xi(2);

    /* renamed from: k  reason: collision with root package name */
    public final C1128fn f16384k = new C1128fn(16);

    /* renamed from: l  reason: collision with root package name */
    public final ArrayDeque f16385l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayDeque f16386m;

    /* renamed from: n  reason: collision with root package name */
    public final L f16387n;

    /* renamed from: o  reason: collision with root package name */
    public C0960bv f16388o;

    /* renamed from: p  reason: collision with root package name */
    public int f16389p;

    /* renamed from: q  reason: collision with root package name */
    public int f16390q;

    /* renamed from: r  reason: collision with root package name */
    public long f16391r;

    /* renamed from: s  reason: collision with root package name */
    public int f16392s;

    /* renamed from: t  reason: collision with root package name */
    public C1128fn f16393t;

    /* renamed from: u  reason: collision with root package name */
    public long f16394u;

    /* renamed from: v  reason: collision with root package name */
    public int f16395v;

    /* renamed from: w  reason: collision with root package name */
    public long f16396w;

    /* renamed from: x  reason: collision with root package name */
    public long f16397x;

    /* renamed from: y  reason: collision with root package name */
    public long f16398y;

    /* renamed from: z  reason: collision with root package name */
    public C1624r1 f16399z;

    static {
        C1947yG yGVar = new C1947yG();
        yGVar.d("application/x-emsg");
        f16367K = new WG(yGVar);
    }

    public C1668s1(Q1 q12, int i6, Mu mu) {
        this.f16375a = q12;
        this.f16376b = i6;
        this.f16377c = Collections.unmodifiableList(mu);
        byte[] bArr = new byte[16];
        this.f16382h = bArr;
        this.f16383i = new C1128fn(bArr);
        this.f16385l = new ArrayDeque();
        this.f16386m = new ArrayDeque();
        this.f16378d = new SparseArray();
        Ku ku = Mu.f10874s;
        this.f16388o = C0960bv.f13573v;
        this.f16397x = -9223372036854775807L;
        this.f16396w = -9223372036854775807L;
        this.f16398y = -9223372036854775807L;
        this.f16372F = K.f10474d;
        this.f16373G = new C0965c0[0];
        this.f16374H = new C0965c0[0];
        this.f16387n = new L(new C1528ot(3, (Object) this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1375lF a(java.util.ArrayList r18) {
        /*
            int r0 = r18.size()
            r1 = 0
            r3 = r1
            r4 = 0
        L_0x0007:
            if (r3 >= r0) goto L_0x0106
            r5 = r18
            java.lang.Object r6 = r5.get(r3)
            com.google.android.gms.internal.ads.gp r6 = (com.google.android.gms.internal.ads.C1174gp) r6
            int r7 = r6.f17652b
            r8 = 1886614376(0x70737368, float:3.013775E29)
            if (r7 != r8) goto L_0x00fe
            if (r4 != 0) goto L_0x001f
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x001f:
            com.google.android.gms.internal.ads.fn r6 = r6.f14311c
            byte[] r6 = r6.f14189a
            com.google.android.gms.internal.ads.fn r7 = new com.google.android.gms.internal.ads.fn
            r7.<init>((byte[]) r6)
            int r9 = r7.f14191c
            r10 = 32
            if (r9 >= r10) goto L_0x0035
        L_0x002e:
            r17 = r3
            r2 = 0
            r16 = 0
            goto L_0x00e0
        L_0x0035:
            r7.j(r1)
            int r9 = r7.o()
            int r10 = r7.q()
            java.lang.String r11 = "PsshAtomUtil"
            if (r10 == r9) goto L_0x005e
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Advertised atom size ("
            r7.<init>(r8)
            r7.append(r10)
            java.lang.String r8 = ") does not match buffer size: "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            com.google.android.gms.internal.ads.Ih.M(r11, r7)
            goto L_0x002e
        L_0x005e:
            int r9 = r7.q()
            if (r9 == r8) goto L_0x006a
            java.lang.String r7 = "Atom type is not pssh: "
            androidx.fragment.app.C0564w.o(r9, r7, r11)
            goto L_0x002e
        L_0x006a:
            int r8 = r7.q()
            int r8 = com.google.android.gms.internal.ads.C1449n1.a(r8)
            r9 = 1
            if (r8 <= r9) goto L_0x007b
            java.lang.String r7 = "Unsupported pssh version: "
            androidx.fragment.app.C0564w.o(r8, r7, r11)
            goto L_0x002e
        L_0x007b:
            java.util.UUID r10 = new java.util.UUID
            long r12 = r7.C()
            long r14 = r7.C()
            r10.<init>(r12, r14)
            if (r8 != r9) goto L_0x00ab
            int r8 = r7.y()
            java.util.UUID[] r9 = new java.util.UUID[r8]
            r12 = r1
        L_0x0091:
            if (r12 >= r8) goto L_0x00ab
            java.util.UUID r13 = new java.util.UUID
            long r14 = r7.C()
            r17 = r3
            r16 = 0
            long r2 = r7.C()
            r13.<init>(r14, r2)
            r9[r12] = r13
            int r12 = r12 + 1
            r3 = r17
            goto L_0x0091
        L_0x00ab:
            r17 = r3
            r16 = 0
            int r2 = r7.y()
            int r3 = r7.o()
            if (r2 == r3) goto L_0x00d5
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Atom data size ("
            r7.<init>(r8)
            r7.append(r2)
            java.lang.String r2 = ") does not match the bytes left: "
            r7.append(r2)
            r7.append(r3)
            java.lang.String r2 = r7.toString()
            com.google.android.gms.internal.ads.Ih.M(r11, r2)
            r2 = r16
            goto L_0x00e0
        L_0x00d5:
            byte[] r3 = new byte[r2]
            r7.f(r3, r1, r2)
            com.google.android.gms.internal.ads.tt r2 = new com.google.android.gms.internal.ads.tt
            r3 = 2
            r2.<init>(r3, r10)
        L_0x00e0:
            if (r2 != 0) goto L_0x00e5
            r2 = r16
            goto L_0x00e9
        L_0x00e5:
            java.lang.Object r2 = r2.f16815s
            java.util.UUID r2 = (java.util.UUID) r2
        L_0x00e9:
            if (r2 != 0) goto L_0x00f3
            java.lang.String r2 = "FragmentedMp4Extractor"
            java.lang.String r3 = "Skipped pssh atom (failed to extract uuid)"
            com.google.android.gms.internal.ads.Ih.M(r2, r3)
            goto L_0x0102
        L_0x00f3:
            com.google.android.gms.internal.ads.ZE r3 = new com.google.android.gms.internal.ads.ZE
            java.lang.String r7 = "video/mp4"
            r3.<init>(r2, r7, r6)
            r4.add(r3)
            goto L_0x0102
        L_0x00fe:
            r17 = r3
            r16 = 0
        L_0x0102:
            int r3 = r17 + 1
            goto L_0x0007
        L_0x0106:
            r16 = 0
            if (r4 != 0) goto L_0x010b
            return r16
        L_0x010b:
            com.google.android.gms.internal.ads.lF r0 = new com.google.android.gms.internal.ads.lF
            com.google.android.gms.internal.ads.ZE[] r2 = new com.google.android.gms.internal.ads.ZE[r1]
            java.lang.Object[] r2 = r4.toArray(r2)
            com.google.android.gms.internal.ads.ZE[] r2 = (com.google.android.gms.internal.ads.ZE[]) r2
            r3 = r16
            r0.<init>(r3, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1668s1.a(java.util.ArrayList):com.google.android.gms.internal.ads.lF");
    }

    public static void b(C1128fn fnVar, int i6, A1 a12) {
        boolean z3;
        fnVar.j(i6 + 8);
        int q6 = fnVar.q();
        byte[] bArr = C1449n1.f15325a;
        if ((q6 & 1) == 0) {
            if ((q6 & 2) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int y2 = fnVar.y();
            if (y2 == 0) {
                Arrays.fill(a12.f8701l, 0, a12.f8695e, false);
                return;
            }
            int i7 = a12.f8695e;
            if (y2 == i7) {
                Arrays.fill(a12.f8701l, 0, y2, z3);
                int o6 = fnVar.o();
                C1128fn fnVar2 = a12.f8703n;
                fnVar2.g(o6);
                a12.f8700k = true;
                a12.f8704o = true;
                fnVar.f(fnVar2.f14189a, 0, fnVar2.f14191c);
                fnVar2.j(0);
                a12.f8704o = false;
                return;
            }
            throw X5.a((RuntimeException) null, "Senc sample count " + y2 + " is different from fragment sample count" + i7);
        }
        throw X5.b("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public final boolean c(J j5) {
        C0960bv bvVar;
        C0876a0 u6 = Ih.u(j5, true, false);
        if (u6 != null) {
            bvVar = Mu.r(u6);
        } else {
            Ku ku = Mu.f10874s;
            bvVar = C0960bv.f13573v;
        }
        this.f16388o = bvVar;
        if (u6 == null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02cb, code lost:
        r26 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02cd, code lost:
        if (r2 >= r7) goto L_0x047d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02cf, code lost:
        r10 = (com.google.android.gms.internal.ads.C1174gp) r6.get(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02d7, code lost:
        if (r10.f17652b != r14) goto L_0x0463;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02d9, code lost:
        r28 = r4 + 1;
        r10 = r10.f14311c;
        r10.j(8);
        r13 = r10.q();
        r14 = r12.f16195d;
        r29 = r2;
        r2 = r5.f8691a;
        r30 = com.google.android.gms.internal.ads.So.f11890a;
        r30 = r3;
        r5.f8697g[r4] = r10.y();
        r32 = r5.f8696f;
        r31 = r4;
        r3 = r5.f8692b;
        r32[r31] = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0308, code lost:
        if ((r13 & 1) == 0) goto L_0x0315;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x030a, code lost:
        r32[r31] = r3 + ((long) r10.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0317, code lost:
        if ((r13 & 4) == 0) goto L_0x031b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0319, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x031b, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x031c, code lost:
        r4 = r2.f15494d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x031e, code lost:
        if (r3 == false) goto L_0x0324;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0320, code lost:
        r4 = r10.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0324, code lost:
        r32 = r3;
        r33 = r13 & 256;
        r34 = r13 & 512;
        r3 = r13 & 1024;
        r13 = r13 & 2048;
        r14 = r14.f8931a;
        r35 = r3;
        r3 = r14.f17695i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0338, code lost:
        if (r3 == null) goto L_0x0381;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x033a, code lost:
        r36 = r4;
        r37 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0340, code lost:
        if (r3.length != 1) goto L_0x0346;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0342, code lost:
        r3 = r14.j;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0344, code lost:
        if (r3 != null) goto L_0x0348;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0346, code lost:
        r3 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0348, code lost:
        r38 = r37[0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x034e, code lost:
        if (r38 != 0) goto L_0x0353;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0350, code lost:
        r37 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0353, code lost:
        r44 = java.math.RoundingMode.DOWN;
        r37 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x037b, code lost:
        if ((com.google.android.gms.internal.ads.So.v(r38, 1000000, r14.f17690d, r44) + com.google.android.gms.internal.ads.So.v(r37[0], 1000000, r14.f17689c, r44)) >= r14.f17691e) goto L_0x037e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x037e, code lost:
        r26 = r37[0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0381, code lost:
        r36 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0384, code lost:
        r4 = r5.f8698h;
        r13 = r5.f8699i;
        r37 = r3;
        r38 = r5.j;
        r3 = r5.f8697g[r31] + r9;
        r39 = r9;
        r40 = r10;
        r9 = r5.f8705p;
        r41 = r4;
        r4 = r39;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x039d, code lost:
        if (r4 >= r3) goto L_0x0454;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x039f, code lost:
        if (r33 == 0) goto L_0x03ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x03a1, code lost:
        r31 = r3;
        r3 = r40.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x03ab, code lost:
        r39 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x03ae, code lost:
        r31 = r3;
        r3 = r2.f15492b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x03b5, code lost:
        if (r3 < 0) goto L_0x0442;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x03b7, code lost:
        if (r34 == 0) goto L_0x03c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03b9, code lost:
        r42 = r7;
        r7 = r40.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03c4, code lost:
        r42 = r7;
        r7 = r2.f15493c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x03c8, code lost:
        if (r7 < 0) goto L_0x0430;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x03ca, code lost:
        if (r35 == 0) goto L_0x03d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x03cc, code lost:
        r4 = r40.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x03d1, code lost:
        if (r39 != 0) goto L_0x03dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x03d3, code lost:
        if (r32 == false) goto L_0x03da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x03d5, code lost:
        r4 = r36;
        r39 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03da, code lost:
        r39 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x03dc, code lost:
        r4 = r2.f15494d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x03de, code lost:
        if (r37 == 0) goto L_0x03ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x03e0, code lost:
        r43 = r2;
        r2 = r40.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x03ea, code lost:
        r44 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x03ed, code lost:
        r43 = r2;
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x03f1, code lost:
        r1 = com.google.android.gms.internal.ads.So.v((((long) r2) + r9) - r26, 1000000, r14.f17689c, java.math.RoundingMode.DOWN);
        r13[r39] = r1;
        r45 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0408, code lost:
        if (r5.f8706q != false) goto L_0x0412;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x040a, code lost:
        r13[r39] = r45 + r12.f16195d.f8938h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0412, code lost:
        r41[r39] = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x041a, code lost:
        if (((r4 >> 16) & 1) != 0) goto L_0x041f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x041c, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x041f, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0420, code lost:
        r38[r39] = r1;
        r9 = r9 + ((long) r3);
        r4 = r39 + 1;
        r3 = r31;
        r7 = r42;
        r2 = r43;
        r1 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0441, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Unexpected negative value: " + r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0453, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Unexpected negative value: " + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0454, code lost:
        r44 = r1;
        r42 = r7;
        r5.f8705p = r9;
        r4 = r28;
        r9 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0463, code lost:
        r44 = r1;
        r29 = r2;
        r30 = r3;
        r31 = r4;
        r42 = r7;
        r39 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0470, code lost:
        r2 = r29 + 1;
        r3 = r30;
        r7 = r42;
        r1 = r44;
        r14 = 1953658222;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x047d, code lost:
        r44 = r1;
        r30 = r3;
        r1 = r12.f16195d;
        r2 = r5.f8691a;
        r2.getClass();
        r1 = r1.f8931a.f17697l[r2.f15491a];
        r2 = r8.e(1935763834);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0497, code lost:
        if (r2 == null) goto L_0x0514;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0499, code lost:
        r1.getClass();
        r2 = r2.f14311c;
        r2.j(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x04a9, code lost:
        if ((r2.q() & 1) != 1) goto L_0x04ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x04ab, code lost:
        r2.k(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x04ae, code lost:
        r3 = r2.v();
        r4 = r2.y();
        r7 = r5.f8695e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x04b8, code lost:
        if (r4 > r7) goto L_0x04f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x04ba, code lost:
        r7 = r1.f17930d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x04bc, code lost:
        if (r3 != 0) goto L_0x04d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x04be, code lost:
        r3 = r5.f8701l;
        r9 = 0;
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x04c2, code lost:
        if (r13 >= r4) goto L_0x04d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x04c4, code lost:
        r10 = r2.v();
        r9 = r9 + r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x04c9, code lost:
        if (r10 <= r7) goto L_0x04cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x04cb, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x04cd, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x04ce, code lost:
        r3[r13] = r10;
        r13 = r13 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x04d5, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x04d7, code lost:
        if (r3 <= r7) goto L_0x04db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x04d9, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x04db, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x04dc, code lost:
        r9 = r3 * r4;
        r13 = false;
        java.util.Arrays.fill(r5.f8701l, 0, r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x04e4, code lost:
        java.util.Arrays.fill(r5.f8701l, r4, r5.f8695e, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x04eb, code lost:
        if (r9 <= 0) goto L_0x0514;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x04ed, code lost:
        r5.f8703n.g(r9);
        r5.f8700k = true;
        r5.f8704o = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x0513, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Saiz sample count " + r4 + " is greater than fragment sample count" + r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x0514, code lost:
        r2 = r8.e(1935763823);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x051b, code lost:
        if (r2 == null) goto L_0x054a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x051d, code lost:
        r2 = r2.f14311c;
        r2.j(8);
        r4 = r2.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x052b, code lost:
        if ((r4 & 1) != 1) goto L_0x0530;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x052d, code lost:
        r2.k(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0530, code lost:
        r3 = r2.y();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0534, code lost:
        if (r3 != 1) goto L_0x054c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0536, code lost:
        r3 = com.google.android.gms.internal.ads.C1449n1.a(r4);
        r9 = r5.f8693c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x053c, code lost:
        if (r3 != 0) goto L_0x0543;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x053e, code lost:
        r2 = r2.D();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0543, code lost:
        r2 = r2.E();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0547, code lost:
        r5.f8693c = r9 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x054a, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x055f, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Unexpected saio entry count: " + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0560, code lost:
        r3 = r8.e(1936027235);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0567, code lost:
        if (r3 == null) goto L_0x056f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0569, code lost:
        b(r3.f14311c, 0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x056f, code lost:
        if (r1 == null) goto L_0x0576;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x0571, code lost:
        r33 = r1.f17928b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0576, code lost:
        r33 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x0578, code lost:
        r1 = null;
        r3 = null;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x057f, code lost:
        if (r4 >= r6.size()) goto L_0x05b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0581, code lost:
        r7 = (com.google.android.gms.internal.ads.C1174gp) r6.get(r4);
        r8 = r7.f14311c;
        r7 = r7.f17652b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0591, code lost:
        if (r7 != 1935828848) goto L_0x05a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0593, code lost:
        r8.j(12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x059c, code lost:
        if (r8.q() != 1936025959) goto L_0x059f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x059e, code lost:
        r1 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x05a6, code lost:
        if (r7 != 1936158820) goto L_0x059f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x05a8, code lost:
        r8.j(12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x05af, code lost:
        if (r8.q() != 1936025959) goto L_0x059f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x05b1, code lost:
        r3 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x05b3, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x05b8, code lost:
        if (r1 == null) goto L_0x05bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x05ba, code lost:
        if (r3 != null) goto L_0x05c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x05bc, code lost:
        r4 = r20;
        r12 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x05c2, code lost:
        r1.j(8);
        r8 = com.google.android.gms.internal.ads.C1449n1.a(r1.q());
        r12 = r21;
        r1.k(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x05d4, code lost:
        if (r8 != 1) goto L_0x05d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x05d6, code lost:
        r1.k(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x05dd, code lost:
        if (r1.q() != 1) goto L_0x0656;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x05df, code lost:
        r3.j(8);
        r1 = com.google.android.gms.internal.ads.C1449n1.a(r3.q());
        r3.k(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x05ed, code lost:
        if (r1 != 1) goto L_0x0601;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x05f5, code lost:
        if (r3.D() == 0) goto L_0x05fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x05f7, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0600, code lost:
        throw com.google.android.gms.internal.ads.X5.b("Variable length description in sgpd found (unsupported)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0601, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x0603, code lost:
        if (r1 < r4) goto L_0x0608;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0605, code lost:
        r3.k(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0610, code lost:
        if (r3.D() != 1) goto L_0x064f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0612, code lost:
        r3.k(1);
        r1 = r3.v();
        r36 = (r1 & 240) >> 4;
        r37 = r1 & 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x0624, code lost:
        if (r3.v() != 1) goto L_0x065d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x0626, code lost:
        r34 = r3.v();
        r1 = r19;
        r8 = new byte[r1];
        r3.f(r8, 0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x0632, code lost:
        if (r34 != 0) goto L_0x063d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x0634, code lost:
        r1 = r3.v();
        r2 = new byte[r1];
        r3.f(r2, 0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x063d, code lost:
        r5.f8700k = true;
        r5.f8702m = new com.google.android.gms.internal.ads.C1976z1(true, r33, r34, r8, r36, r37, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0655, code lost:
        throw com.google.android.gms.internal.ads.X5.b("Entry count in sgpd != 1 (unsupported).");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x065c, code lost:
        throw com.google.android.gms.internal.ads.X5.b("Entry count in sbgp != 1 (unsupported).");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x065d, code lost:
        r1 = r6.size();
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x0662, code lost:
        if (r2 >= r1) goto L_0x0696;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x0664, code lost:
        r3 = (com.google.android.gms.internal.ads.C1174gp) r6.get(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x066f, code lost:
        if (r3.f17652b != 1970628964) goto L_0x068e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x0671, code lost:
        r3 = r3.f14311c;
        r3.j(8);
        r7 = r0.f16382h;
        r3.f(r7, 0, 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0686, code lost:
        if (java.util.Arrays.equals(r7, f16366J) == false) goto L_0x068b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x0688, code lost:
        b(r3, 16, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x0693, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x0696, code lost:
        r8 = 8;
        r14 = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x069c, code lost:
        r44 = r1;
        r25 = r2;
        r30 = r3;
        r8 = r4;
        r15 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x06a6, code lost:
        r6 = r15 + 1;
        r20 = r4;
        r4 = r8;
        r21 = r12;
        r19 = r14;
        r2 = r25;
        r3 = r30;
        r1 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x06b8, code lost:
        r44 = r1;
        r8 = r4;
        r14 = r19;
        r4 = r20;
        r12 = r21;
        r1 = a(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x06c6, code lost:
        if (r1 == null) goto L_0x0717;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x06c8, code lost:
        r3 = r44.size();
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x06cd, code lost:
        if (r5 >= r3) goto L_0x0717;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x06cf, code lost:
        r6 = r44;
        r7 = (com.google.android.gms.internal.ads.C1624r1) r6.valueAt(r5);
        r9 = r7.f16195d;
        r10 = r7.f16193b.f8691a;
        r11 = com.google.android.gms.internal.ads.So.f11890a;
        r9 = r9.f8931a.f17697l[r10.f15491a];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x06e7, code lost:
        if (r9 == null) goto L_0x06ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x06e9, code lost:
        r9 = r9.f17928b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x06ec, code lost:
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x06ed, code lost:
        r9 = r1.a(r9);
        r10 = r7.f16195d.f8931a.f17693g;
        r10.getClass();
        r11 = new com.google.android.gms.internal.ads.C1947yG(r10);
        r11.a(r7.j);
        r11.f17745p = r9;
        r7.f16192a.f(new com.google.android.gms.internal.ads.WG(r11));
        r5 = r5 + 1;
        r44 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x0717, code lost:
        r6 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0722, code lost:
        if (r0.f16396w == -9223372036854775807L) goto L_0x075d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x0724, code lost:
        r1 = r6.size();
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0729, code lost:
        if (r2 >= r1) goto L_0x0756;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x072b, code lost:
        r3 = (com.google.android.gms.internal.ads.C1624r1) r6.valueAt(r2);
        r4 = r0.f16396w;
        r7 = r3.f16197f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0735, code lost:
        r11 = r3.f16193b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x0739, code lost:
        if (r7 >= r11.f8695e) goto L_0x0750;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x0741, code lost:
        if (r11.f8699i[r7] > r4) goto L_0x0750;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x0747, code lost:
        if (r11.j[r7] == false) goto L_0x074b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x0749, code lost:
        r3.f16200i = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x074b, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x0750, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0756, code lost:
        r0.f16396w = -9223372036854775807L;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0760, code lost:
        r8 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x076b, code lost:
        if (r7.isEmpty() != false) goto L_0x075a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x076d, code lost:
        ((com.google.android.gms.internal.ads.C0909ap) r7.peek()).f13310e.add(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0180, code lost:
        r1 = r10;
        r19 = 16;
        r20 = 2;
        r21 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x018a, code lost:
        if (r8 != 1836019558) goto L_0x0760;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x018c, code lost:
        r2 = r9.f13310e;
        r3 = r2.size();
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0193, code lost:
        if (r6 >= r3) goto L_0x06b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0195, code lost:
        r8 = (com.google.android.gms.internal.ads.C0909ap) r2.get(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01a0, code lost:
        if (r8.f17652b != 1953653094) goto L_0x069c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01a2, code lost:
        r9 = r8.e(1952868452);
        r9.getClass();
        r9 = r9.f14311c;
        r9.j(r4);
        r10 = r9.q();
        r12 = com.google.android.gms.internal.ads.C1449n1.f15325a;
        r12 = (com.google.android.gms.internal.ads.C1624r1) r1.get(r9.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01c1, code lost:
        if (r12 != null) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01c3, code lost:
        r15 = r6;
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01c6, code lost:
        r13 = r10 & 1;
        r14 = r12.f16193b;
        r15 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x01cd, code lost:
        if (r13 == 0) goto L_0x01d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01cf, code lost:
        r5 = r9.E();
        r14.f8692b = r5;
        r14.f8693c = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01d7, code lost:
        r5 = r12.f16196e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01db, code lost:
        if ((r10 & 2) == 0) goto L_0x01e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01dd, code lost:
        r6 = r9.q() - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01e4, code lost:
        r6 = r5.f15491a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01e8, code lost:
        if ((r10 & 8) == 0) goto L_0x01f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01ea, code lost:
        r13 = r9.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01f1, code lost:
        r13 = r5.f15492b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01f5, code lost:
        if ((r10 & 16) == 0) goto L_0x01fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01f7, code lost:
        r7 = r9.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01fe, code lost:
        r7 = r5.f15493c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0202, code lost:
        if ((r10 & 32) == 0) goto L_0x0209;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0204, code lost:
        r5 = r9.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0209, code lost:
        r5 = r5.f15494d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x020b, code lost:
        r14.f8691a = new com.google.android.gms.internal.ads.C1493o1(r6, r13, r7, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0212, code lost:
        if (r12 != null) goto L_0x0227;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0214, code lost:
        r44 = r1;
        r25 = r2;
        r30 = r3;
        r8 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x021b, code lost:
        r14 = r19;
        r4 = r20;
        r12 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0227, code lost:
        r5 = r12.f16193b;
        r6 = r5.f8705p;
        r9 = r5.f8706q;
        r12.e();
        r12.f16203m = true;
        r13 = r8.e(1952867444);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x023a, code lost:
        if (r13 == null) goto L_0x0259;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x023c, code lost:
        r6 = r13.f14311c;
        r6.j(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0249, code lost:
        if (com.google.android.gms.internal.ads.C1449n1.a(r6.q()) != 1) goto L_0x0250;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x024b, code lost:
        r6 = r6.E();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0250, code lost:
        r6 = r6.D();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0254, code lost:
        r5.f8705p = r6;
        r5.f8706q = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0259, code lost:
        r5.f8705p = r6;
        r5.f8706q = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x025d, code lost:
        r6 = r8.f13309d;
        r7 = r6.size();
        r9 = 0;
        r10 = 0;
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0266, code lost:
        r14 = 1953658222;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0269, code lost:
        if (r13 >= r7) goto L_0x0295;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x026b, code lost:
        r4 = (com.google.android.gms.internal.ads.C1174gp) r6.get(r13);
        r25 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0277, code lost:
        if (r4.f17652b != 1953658222) goto L_0x028c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0279, code lost:
        r2 = r4.f14311c;
        r2.j(12);
        r2 = r2.y();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0284, code lost:
        if (r2 <= 0) goto L_0x028c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0286, code lost:
        r10 = r10 + r2;
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x028e, code lost:
        r13 = r13 + 1;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0295, code lost:
        r25 = r2;
        r12.f16199h = 0;
        r12.f16198g = 0;
        r12.f16197f = 0;
        r5.f8694d = r9;
        r5.f8695e = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02a5, code lost:
        if (r5.f8697g.length >= r9) goto L_0x02af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x02a7, code lost:
        r5.f8696f = new long[r9];
        r5.f8697g = new int[r9];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02b2, code lost:
        if (r5.f8698h.length >= r10) goto L_0x02c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02b4, code lost:
        r10 = (r10 * 125) / 100;
        r5.f8698h = new int[r10];
        r5.f8699i = new long[r10];
        r5.j = new boolean[r10];
        r5.f8701l = new boolean[r10];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02c8, code lost:
        r2 = 0;
        r4 = 0;
        r9 = 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(long r54) {
        /*
            r53 = this;
            r0 = r53
            r4 = 8
        L_0x0004:
            r5 = 0
        L_0x0005:
            java.util.ArrayDeque r7 = r0.f16385l
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L_0x0779
            java.lang.Object r8 = r7.peek()
            com.google.android.gms.internal.ads.ap r8 = (com.google.android.gms.internal.ads.C0909ap) r8
            long r8 = r8.f13308c
            int r8 = (r8 > r54 ? 1 : (r8 == r54 ? 0 : -1))
            if (r8 != 0) goto L_0x0779
            java.lang.Object r8 = r7.pop()
            r9 = r8
            com.google.android.gms.internal.ads.ap r9 = (com.google.android.gms.internal.ads.C0909ap) r9
            int r8 = r9.f17652b
            android.util.SparseArray r10 = r0.f16378d
            java.util.ArrayList r11 = r9.f13309d
            r12 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r15 = 12
            if (r8 != r12) goto L_0x0180
            com.google.android.gms.internal.ads.lF r13 = a(r11)
            r7 = 1836475768(0x6d766578, float:4.7659988E27)
            com.google.android.gms.internal.ads.ap r7 = r9.d(r7)
            r7.getClass()
            android.util.SparseArray r8 = new android.util.SparseArray
            r8.<init>()
            java.util.ArrayList r7 = r7.f13309d
            int r11 = r7.size()
            r12 = r5
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0051:
            if (r12 >= r11) goto L_0x00c6
            java.lang.Object r14 = r7.get(r12)
            com.google.android.gms.internal.ads.gp r14 = (com.google.android.gms.internal.ads.C1174gp) r14
            r19 = 16
            int r2 = r14.f17652b
            r20 = 2
            r3 = 1953654136(0x74726578, float:7.6818474E31)
            com.google.android.gms.internal.ads.fn r14 = r14.f14311c
            if (r2 != r3) goto L_0x00a0
            r14.j(r15)
            int r2 = r14.q()
            int r3 = r14.q()
            int r3 = r3 + -1
            r21 = 4
            int r1 = r14.q()
            int r15 = r14.q()
            int r14 = r14.q()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r22 = 1
            com.google.android.gms.internal.ads.o1 r6 = new com.google.android.gms.internal.ads.o1
            r6.<init>(r3, r1, r15, r14)
            android.util.Pair r1 = android.util.Pair.create(r2, r6)
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.second
            com.google.android.gms.internal.ads.o1 r1 = (com.google.android.gms.internal.ads.C1493o1) r1
            r8.put(r2, r1)
            goto L_0x00c1
        L_0x00a0:
            r21 = 4
            r22 = 1
            r1 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r2 != r1) goto L_0x00c1
            r14.j(r4)
            int r1 = r14.q()
            int r1 = com.google.android.gms.internal.ads.C1449n1.a(r1)
            if (r1 != 0) goto L_0x00bb
            long r1 = r14.D()
            goto L_0x00bf
        L_0x00bb:
            long r1 = r14.E()
        L_0x00bf:
            r17 = r1
        L_0x00c1:
            int r12 = r12 + 1
            r15 = 12
            goto L_0x0051
        L_0x00c6:
            r19 = 16
            r20 = 2
            r21 = 4
            r22 = 1
            com.google.android.gms.internal.ads.P r1 = new com.google.android.gms.internal.ads.P
            r1.<init>()
            com.google.android.gms.internal.ads.p1 r2 = new com.google.android.gms.internal.ads.p1
            r2.<init>(r5)
            r14 = 0
            r15 = 0
            r11 = r10
            r10 = r1
            r1 = r11
            r16 = r2
            r11 = r17
            java.util.ArrayList r2 = com.google.android.gms.internal.ads.C1449n1.d(r9, r10, r11, r13, r14, r15, r16)
            int r3 = r2.size()
            int r6 = r1.size()
            if (r6 != 0) goto L_0x0143
            java.lang.String r6 = com.google.android.gms.internal.ads.C1554pb.c(r2)
            r7 = r5
        L_0x00f4:
            if (r7 >= r3) goto L_0x013c
            java.lang.Object r9 = r2.get(r7)
            com.google.android.gms.internal.ads.B1 r9 = (com.google.android.gms.internal.ads.B1) r9
            com.google.android.gms.internal.ads.y1 r10 = r9.f8931a
            com.google.android.gms.internal.ads.K r11 = r0.f16372F
            int r12 = r10.f17688b
            com.google.android.gms.internal.ads.c0 r11 = r11.r(r7, r12)
            r11.getClass()
            com.google.android.gms.internal.ads.r1 r12 = new com.google.android.gms.internal.ads.r1
            int r13 = r8.size()
            int r14 = r10.f17687a
            r15 = r22
            if (r13 != r15) goto L_0x011c
            java.lang.Object r13 = r8.valueAt(r5)
            com.google.android.gms.internal.ads.o1 r13 = (com.google.android.gms.internal.ads.C1493o1) r13
            goto L_0x0125
        L_0x011c:
            java.lang.Object r13 = r8.get(r14)
            com.google.android.gms.internal.ads.o1 r13 = (com.google.android.gms.internal.ads.C1493o1) r13
            r13.getClass()
        L_0x0125:
            r12.<init>(r11, r9, r13, r6)
            r1.put(r14, r12)
            long r11 = r0.f16397x
            long r9 = r10.f17691e
            long r9 = java.lang.Math.max(r11, r9)
            r0.f16397x = r9
            r22 = 1
            int r7 = r7 + 1
            r22 = 1
            goto L_0x00f4
        L_0x013c:
            com.google.android.gms.internal.ads.K r1 = r0.f16372F
            r1.q()
            goto L_0x0005
        L_0x0143:
            int r6 = r1.size()
            if (r6 != r3) goto L_0x014b
            r6 = 1
            goto L_0x014c
        L_0x014b:
            r6 = r5
        L_0x014c:
            com.google.android.gms.internal.ads.C7.k0(r6)
            r6 = r5
        L_0x0150:
            if (r6 >= r3) goto L_0x0005
            java.lang.Object r7 = r2.get(r6)
            com.google.android.gms.internal.ads.B1 r7 = (com.google.android.gms.internal.ads.B1) r7
            com.google.android.gms.internal.ads.y1 r9 = r7.f8931a
            int r10 = r9.f17687a
            java.lang.Object r10 = r1.get(r10)
            com.google.android.gms.internal.ads.r1 r10 = (com.google.android.gms.internal.ads.C1624r1) r10
            int r11 = r8.size()
            r15 = 1
            if (r11 != r15) goto L_0x0170
            java.lang.Object r9 = r8.valueAt(r5)
            com.google.android.gms.internal.ads.o1 r9 = (com.google.android.gms.internal.ads.C1493o1) r9
            goto L_0x017b
        L_0x0170:
            int r9 = r9.f17687a
            java.lang.Object r9 = r8.get(r9)
            com.google.android.gms.internal.ads.o1 r9 = (com.google.android.gms.internal.ads.C1493o1) r9
            r9.getClass()
        L_0x017b:
            r10.d(r7, r9)
            int r6 = r6 + r15
            goto L_0x0150
        L_0x0180:
            r1 = r10
            r19 = 16
            r20 = 2
            r21 = 4
            r2 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r8 != r2) goto L_0x0760
            java.util.ArrayList r2 = r9.f13310e
            int r3 = r2.size()
            r6 = r5
        L_0x0193:
            if (r6 >= r3) goto L_0x06b8
            java.lang.Object r8 = r2.get(r6)
            com.google.android.gms.internal.ads.ap r8 = (com.google.android.gms.internal.ads.C0909ap) r8
            int r9 = r8.f17652b
            r10 = 1953653094(0x74726166, float:7.6813435E31)
            if (r9 != r10) goto L_0x069c
            r9 = 1952868452(0x74666864, float:7.301914E31)
            com.google.android.gms.internal.ads.gp r9 = r8.e(r9)
            r9.getClass()
            com.google.android.gms.internal.ads.fn r9 = r9.f14311c
            r9.j(r4)
            int r10 = r9.q()
            byte[] r12 = com.google.android.gms.internal.ads.C1449n1.f15325a
            int r12 = r9.q()
            java.lang.Object r12 = r1.get(r12)
            com.google.android.gms.internal.ads.r1 r12 = (com.google.android.gms.internal.ads.C1624r1) r12
            if (r12 != 0) goto L_0x01c6
            r15 = r6
            r12 = 0
            goto L_0x0212
        L_0x01c6:
            r22 = 1
            r13 = r10 & 1
            com.google.android.gms.internal.ads.A1 r14 = r12.f16193b
            r15 = r6
            if (r13 == 0) goto L_0x01d7
            long r5 = r9.E()
            r14.f8692b = r5
            r14.f8693c = r5
        L_0x01d7:
            com.google.android.gms.internal.ads.o1 r5 = r12.f16196e
            r6 = r10 & 2
            if (r6 == 0) goto L_0x01e4
            int r6 = r9.q()
            int r6 = r6 + -1
            goto L_0x01e6
        L_0x01e4:
            int r6 = r5.f15491a
        L_0x01e6:
            r23 = r10 & 8
            if (r23 == 0) goto L_0x01f1
            int r23 = r9.q()
            r13 = r23
            goto L_0x01f3
        L_0x01f1:
            int r13 = r5.f15492b
        L_0x01f3:
            r24 = r10 & 16
            if (r24 == 0) goto L_0x01fe
            int r24 = r9.q()
            r7 = r24
            goto L_0x0200
        L_0x01fe:
            int r7 = r5.f15493c
        L_0x0200:
            r10 = r10 & 32
            if (r10 == 0) goto L_0x0209
            int r5 = r9.q()
            goto L_0x020b
        L_0x0209:
            int r5 = r5.f15494d
        L_0x020b:
            com.google.android.gms.internal.ads.o1 r9 = new com.google.android.gms.internal.ads.o1
            r9.<init>(r6, r13, r7, r5)
            r14.f8691a = r9
        L_0x0212:
            if (r12 != 0) goto L_0x0227
            r44 = r1
            r25 = r2
            r30 = r3
            r8 = r4
        L_0x021b:
            r14 = r19
            r4 = r20
            r12 = r21
            r10 = 12
        L_0x0223:
            r22 = 1
            goto L_0x06a6
        L_0x0227:
            com.google.android.gms.internal.ads.A1 r5 = r12.f16193b
            long r6 = r5.f8705p
            boolean r9 = r5.f8706q
            r12.e()
            r10 = 1
            r12.f16203m = r10
            r13 = 1952867444(0x74666474, float:7.3014264E31)
            com.google.android.gms.internal.ads.gp r13 = r8.e(r13)
            if (r13 == 0) goto L_0x0259
            com.google.android.gms.internal.ads.fn r6 = r13.f14311c
            r6.j(r4)
            int r7 = r6.q()
            int r7 = com.google.android.gms.internal.ads.C1449n1.a(r7)
            if (r7 != r10) goto L_0x0250
            long r6 = r6.E()
            goto L_0x0254
        L_0x0250:
            long r6 = r6.D()
        L_0x0254:
            r5.f8705p = r6
            r5.f8706q = r10
            goto L_0x025d
        L_0x0259:
            r5.f8705p = r6
            r5.f8706q = r9
        L_0x025d:
            java.util.ArrayList r6 = r8.f13309d
            int r7 = r6.size()
            r9 = 0
            r10 = 0
            r13 = 0
        L_0x0266:
            r14 = 1953658222(0x7472756e, float:7.683823E31)
            if (r13 >= r7) goto L_0x0295
            java.lang.Object r25 = r6.get(r13)
            r4 = r25
            com.google.android.gms.internal.ads.gp r4 = (com.google.android.gms.internal.ads.C1174gp) r4
            r25 = r2
            int r2 = r4.f17652b
            if (r2 != r14) goto L_0x028c
            com.google.android.gms.internal.ads.fn r2 = r4.f14311c
            r4 = 12
            r2.j(r4)
            int r2 = r2.y()
            if (r2 <= 0) goto L_0x028c
            int r10 = r10 + r2
            r22 = 1
            int r9 = r9 + 1
            goto L_0x028e
        L_0x028c:
            r22 = 1
        L_0x028e:
            int r13 = r13 + 1
            r2 = r25
            r4 = 8
            goto L_0x0266
        L_0x0295:
            r25 = r2
            r13 = 0
            r12.f16199h = r13
            r12.f16198g = r13
            r12.f16197f = r13
            r5.f8694d = r9
            r5.f8695e = r10
            int[] r2 = r5.f8697g
            int r2 = r2.length
            if (r2 >= r9) goto L_0x02af
            long[] r2 = new long[r9]
            r5.f8696f = r2
            int[] r2 = new int[r9]
            r5.f8697g = r2
        L_0x02af:
            int[] r2 = r5.f8698h
            int r2 = r2.length
            if (r2 >= r10) goto L_0x02c8
            int r10 = r10 * 125
            int r10 = r10 / 100
            int[] r2 = new int[r10]
            r5.f8698h = r2
            long[] r2 = new long[r10]
            r5.f8699i = r2
            boolean[] r2 = new boolean[r10]
            r5.j = r2
            boolean[] r2 = new boolean[r10]
            r5.f8701l = r2
        L_0x02c8:
            r2 = 0
            r4 = 0
            r9 = 0
        L_0x02cb:
            r26 = 0
            if (r2 >= r7) goto L_0x047d
            java.lang.Object r10 = r6.get(r2)
            com.google.android.gms.internal.ads.gp r10 = (com.google.android.gms.internal.ads.C1174gp) r10
            int r13 = r10.f17652b
            if (r13 != r14) goto L_0x0463
            r22 = 1
            int r28 = r4 + 1
            com.google.android.gms.internal.ads.fn r10 = r10.f14311c
            r13 = 8
            r10.j(r13)
            int r13 = r10.q()
            com.google.android.gms.internal.ads.B1 r14 = r12.f16195d
            r29 = r2
            com.google.android.gms.internal.ads.o1 r2 = r5.f8691a
            int r30 = com.google.android.gms.internal.ads.So.f11890a
            r30 = r3
            int[] r3 = r5.f8697g
            int r31 = r10.y()
            r3[r4] = r31
            long[] r3 = r5.f8696f
            r32 = r3
            r31 = r4
            long r3 = r5.f8692b
            r32[r31] = r3
            r22 = 1
            r33 = r13 & 1
            if (r33 == 0) goto L_0x0315
            r33 = r3
            int r3 = r10.q()
            long r3 = (long) r3
            long r3 = r33 + r3
            r32[r31] = r3
        L_0x0315:
            r3 = r13 & 4
            if (r3 == 0) goto L_0x031b
            r3 = 1
            goto L_0x031c
        L_0x031b:
            r3 = 0
        L_0x031c:
            int r4 = r2.f15494d
            if (r3 == 0) goto L_0x0324
            int r4 = r10.q()
        L_0x0324:
            r32 = r3
            r3 = r13 & 256(0x100, float:3.59E-43)
            r33 = r3
            r3 = r13 & 512(0x200, float:7.175E-43)
            r34 = r3
            r3 = r13 & 1024(0x400, float:1.435E-42)
            r13 = r13 & 2048(0x800, float:2.87E-42)
            com.google.android.gms.internal.ads.y1 r14 = r14.f8931a
            r35 = r3
            long[] r3 = r14.f17695i
            if (r3 == 0) goto L_0x0381
            r36 = r4
            int r4 = r3.length
            r37 = r3
            r3 = 1
            if (r4 != r3) goto L_0x0346
            long[] r3 = r14.j
            if (r3 != 0) goto L_0x0348
        L_0x0346:
            r3 = r13
            goto L_0x0384
        L_0x0348:
            r23 = 0
            r38 = r37[r23]
            int r4 = (r38 > r26 ? 1 : (r38 == r26 ? 0 : -1))
            if (r4 != 0) goto L_0x0353
            r37 = r3
            goto L_0x037e
        L_0x0353:
            java.math.RoundingMode r44 = java.math.RoundingMode.DOWN
            r40 = 1000000(0xf4240, double:4.940656E-318)
            r37 = r3
            long r3 = r14.f17690d
            r42 = r3
            long r3 = com.google.android.gms.internal.ads.So.v(r38, r40, r42, r44)
            r40 = r37[r23]
            r42 = 1000000(0xf4240, double:4.940656E-318)
            r38 = r3
            long r3 = r14.f17689c
            r46 = r44
            r44 = r3
            long r3 = com.google.android.gms.internal.ads.So.v(r40, r42, r44, r46)
            long r3 = r38 + r3
            r38 = r3
            long r3 = r14.f17691e
            int r3 = (r38 > r3 ? 1 : (r38 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x037e
            goto L_0x0346
        L_0x037e:
            r26 = r37[r23]
            goto L_0x0346
        L_0x0381:
            r36 = r4
            goto L_0x0346
        L_0x0384:
            int[] r4 = r5.f8698h
            long[] r13 = r5.f8699i
            r37 = r3
            boolean[] r3 = r5.j
            r38 = r3
            int[] r3 = r5.f8697g
            r3 = r3[r31]
            int r3 = r3 + r9
            r39 = r9
            r40 = r10
            long r9 = r5.f8705p
            r41 = r4
            r4 = r39
        L_0x039d:
            if (r4 >= r3) goto L_0x0454
            if (r33 == 0) goto L_0x03ae
            int r31 = r40.q()
            r39 = r31
            r31 = r3
            r3 = r39
        L_0x03ab:
            r39 = r4
            goto L_0x03b3
        L_0x03ae:
            r31 = r3
            int r3 = r2.f15492b
            goto L_0x03ab
        L_0x03b3:
            java.lang.String r4 = "Unexpected negative value: "
            if (r3 < 0) goto L_0x0442
            if (r34 == 0) goto L_0x03c4
            int r42 = r40.q()
            r52 = r42
            r42 = r7
            r7 = r52
            goto L_0x03c8
        L_0x03c4:
            r42 = r7
            int r7 = r2.f15493c
        L_0x03c8:
            if (r7 < 0) goto L_0x0430
            if (r35 == 0) goto L_0x03d1
            int r4 = r40.q()
            goto L_0x03de
        L_0x03d1:
            if (r39 != 0) goto L_0x03dc
            if (r32 == 0) goto L_0x03da
            r4 = r36
            r39 = 0
            goto L_0x03de
        L_0x03da:
            r39 = 0
        L_0x03dc:
            int r4 = r2.f15494d
        L_0x03de:
            if (r37 == 0) goto L_0x03ed
            int r43 = r40.q()
            r44 = r43
            r43 = r2
            r2 = r44
        L_0x03ea:
            r44 = r1
            goto L_0x03f1
        L_0x03ed:
            r43 = r2
            r2 = 0
            goto L_0x03ea
        L_0x03f1:
            long r1 = (long) r2
            long r1 = r1 + r9
            long r45 = r1 - r26
            java.math.RoundingMode r51 = java.math.RoundingMode.DOWN
            long r1 = r14.f17689c
            r47 = 1000000(0xf4240, double:4.940656E-318)
            r49 = r1
            long r1 = com.google.android.gms.internal.ads.So.v(r45, r47, r49, r51)
            r13[r39] = r1
            r45 = r1
            boolean r1 = r5.f8706q
            if (r1 != 0) goto L_0x0412
            com.google.android.gms.internal.ads.B1 r1 = r12.f16195d
            long r1 = r1.f8938h
            long r1 = r45 + r1
            r13[r39] = r1
        L_0x0412:
            r41[r39] = r7
            int r1 = r4 >> 16
            r22 = 1
            r1 = r1 & 1
            if (r1 != 0) goto L_0x041f
            r1 = r22
            goto L_0x0420
        L_0x041f:
            r1 = 0
        L_0x0420:
            r38[r39] = r1
            long r1 = (long) r3
            long r9 = r9 + r1
            int r4 = r39 + 1
            r3 = r31
            r7 = r42
            r2 = r43
            r1 = r44
            goto L_0x039d
        L_0x0430:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0442:
            r2 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0454:
            r44 = r1
            r31 = r3
            r42 = r7
            r5.f8705p = r9
            r4 = r28
            r9 = r31
        L_0x0460:
            r22 = 1
            goto L_0x0470
        L_0x0463:
            r44 = r1
            r29 = r2
            r30 = r3
            r31 = r4
            r42 = r7
            r39 = r9
            goto L_0x0460
        L_0x0470:
            int r2 = r29 + 1
            r3 = r30
            r7 = r42
            r1 = r44
            r14 = 1953658222(0x7472756e, float:7.683823E31)
            goto L_0x02cb
        L_0x047d:
            r44 = r1
            r30 = r3
            com.google.android.gms.internal.ads.B1 r1 = r12.f16195d
            com.google.android.gms.internal.ads.o1 r2 = r5.f8691a
            r2.getClass()
            com.google.android.gms.internal.ads.y1 r1 = r1.f8931a
            com.google.android.gms.internal.ads.z1[] r1 = r1.f17697l
            int r2 = r2.f15491a
            r1 = r1[r2]
            r2 = 1935763834(0x7361697a, float:1.785898E31)
            com.google.android.gms.internal.ads.gp r2 = r8.e(r2)
            if (r2 == 0) goto L_0x0514
            r1.getClass()
            com.google.android.gms.internal.ads.fn r2 = r2.f14311c
            r13 = 8
            r2.j(r13)
            int r3 = r2.q()
            r10 = 1
            r3 = r3 & r10
            if (r3 != r10) goto L_0x04ae
            r2.k(r13)
        L_0x04ae:
            int r3 = r2.v()
            int r4 = r2.y()
            int r7 = r5.f8695e
            if (r4 > r7) goto L_0x04f8
            int r7 = r1.f17930d
            if (r3 != 0) goto L_0x04d7
            boolean[] r3 = r5.f8701l
            r9 = 0
            r13 = 0
        L_0x04c2:
            if (r13 >= r4) goto L_0x04d5
            int r10 = r2.v()
            int r9 = r9 + r10
            if (r10 <= r7) goto L_0x04cd
            r10 = 1
            goto L_0x04ce
        L_0x04cd:
            r10 = 0
        L_0x04ce:
            r3[r13] = r10
            r22 = 1
            int r13 = r13 + 1
            goto L_0x04c2
        L_0x04d5:
            r13 = 0
            goto L_0x04e4
        L_0x04d7:
            if (r3 <= r7) goto L_0x04db
            r2 = 1
            goto L_0x04dc
        L_0x04db:
            r2 = 0
        L_0x04dc:
            int r9 = r3 * r4
            boolean[] r3 = r5.f8701l
            r13 = 0
            java.util.Arrays.fill(r3, r13, r4, r2)
        L_0x04e4:
            boolean[] r2 = r5.f8701l
            int r3 = r5.f8695e
            java.util.Arrays.fill(r2, r4, r3, r13)
            if (r9 <= 0) goto L_0x0514
            com.google.android.gms.internal.ads.fn r2 = r5.f8703n
            r2.g(r9)
            r10 = 1
            r5.f8700k = r10
            r5.f8704o = r10
            goto L_0x0514
        L_0x04f8:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Saiz sample count "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " is greater than fragment sample count"
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0514:
            r2 = 1935763823(0x7361696f, float:1.7858967E31)
            com.google.android.gms.internal.ads.gp r2 = r8.e(r2)
            if (r2 == 0) goto L_0x054a
            com.google.android.gms.internal.ads.fn r2 = r2.f14311c
            r3 = 8
            r2.j(r3)
            int r4 = r2.q()
            r10 = 1
            r7 = r4 & 1
            if (r7 != r10) goto L_0x0530
            r2.k(r3)
        L_0x0530:
            int r3 = r2.y()
            if (r3 != r10) goto L_0x054c
            int r3 = com.google.android.gms.internal.ads.C1449n1.a(r4)
            long r9 = r5.f8693c
            if (r3 != 0) goto L_0x0543
            long r2 = r2.D()
            goto L_0x0547
        L_0x0543:
            long r2 = r2.E()
        L_0x0547:
            long r9 = r9 + r2
            r5.f8693c = r9
        L_0x054a:
            r2 = 0
            goto L_0x0560
        L_0x054c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected saio entry count: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0560:
            r3 = 1936027235(0x73656e63, float:1.8177412E31)
            com.google.android.gms.internal.ads.gp r3 = r8.e(r3)
            if (r3 == 0) goto L_0x056f
            com.google.android.gms.internal.ads.fn r3 = r3.f14311c
            r13 = 0
            b(r3, r13, r5)
        L_0x056f:
            if (r1 == 0) goto L_0x0576
            java.lang.String r1 = r1.f17928b
            r33 = r1
            goto L_0x0578
        L_0x0576:
            r33 = r2
        L_0x0578:
            r1 = r2
            r3 = r1
            r4 = 0
        L_0x057b:
            int r7 = r6.size()
            if (r4 >= r7) goto L_0x05b5
            java.lang.Object r7 = r6.get(r4)
            com.google.android.gms.internal.ads.gp r7 = (com.google.android.gms.internal.ads.C1174gp) r7
            com.google.android.gms.internal.ads.fn r8 = r7.f14311c
            r9 = 1936025959(0x73656967, float:1.817587E31)
            r10 = 1935828848(0x73626770, float:1.7937577E31)
            int r7 = r7.f17652b
            if (r7 != r10) goto L_0x05a1
            r10 = 12
            r8.j(r10)
            int r7 = r8.q()
            if (r7 != r9) goto L_0x059f
            r1 = r8
        L_0x059f:
            r7 = 1
            goto L_0x05b3
        L_0x05a1:
            r10 = 12
            r12 = 1936158820(0x73677064, float:1.8336489E31)
            if (r7 != r12) goto L_0x059f
            r8.j(r10)
            int r7 = r8.q()
            if (r7 != r9) goto L_0x059f
            r3 = r8
            goto L_0x059f
        L_0x05b3:
            int r4 = r4 + r7
            goto L_0x057b
        L_0x05b5:
            r7 = 1
            r10 = 12
            if (r1 == 0) goto L_0x05bc
            if (r3 != 0) goto L_0x05c2
        L_0x05bc:
            r4 = r20
            r12 = r21
            goto L_0x065d
        L_0x05c2:
            r4 = 8
            r1.j(r4)
            int r8 = r1.q()
            int r8 = com.google.android.gms.internal.ads.C1449n1.a(r8)
            r12 = r21
            r1.k(r12)
            if (r8 != r7) goto L_0x05d9
            r1.k(r12)
        L_0x05d9:
            int r1 = r1.q()
            if (r1 != r7) goto L_0x0656
            r3.j(r4)
            int r1 = r3.q()
            int r1 = com.google.android.gms.internal.ads.C1449n1.a(r1)
            r3.k(r12)
            if (r1 != r7) goto L_0x0601
            long r7 = r3.D()
            int r1 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r1 == 0) goto L_0x05fa
            r4 = r20
            goto L_0x0608
        L_0x05fa:
            java.lang.String r1 = "Variable length description in sgpd found (unsupported)"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.b(r1)
            throw r1
        L_0x0601:
            r4 = r20
            if (r1 < r4) goto L_0x0608
            r3.k(r12)
        L_0x0608:
            long r7 = r3.D()
            r20 = 1
            int r1 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r1 != 0) goto L_0x064f
            r7 = 1
            r3.k(r7)
            int r1 = r3.v()
            r8 = r1 & 240(0xf0, float:3.36E-43)
            int r36 = r8 >> 4
            r37 = r1 & 15
            int r1 = r3.v()
            if (r1 != r7) goto L_0x065d
            int r34 = r3.v()
            r1 = r19
            byte[] r8 = new byte[r1]
            r13 = 0
            r3.f(r8, r13, r1)
            if (r34 != 0) goto L_0x063d
            int r1 = r3.v()
            byte[] r2 = new byte[r1]
            r3.f(r2, r13, r1)
        L_0x063d:
            r38 = r2
            r5.f8700k = r7
            com.google.android.gms.internal.ads.z1 r31 = new com.google.android.gms.internal.ads.z1
            r32 = 1
            r35 = r8
            r31.<init>(r32, r33, r34, r35, r36, r37, r38)
            r1 = r31
            r5.f8702m = r1
            goto L_0x065d
        L_0x064f:
            java.lang.String r1 = "Entry count in sgpd != 1 (unsupported)."
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.b(r1)
            throw r1
        L_0x0656:
            java.lang.String r1 = "Entry count in sbgp != 1 (unsupported)."
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.b(r1)
            throw r1
        L_0x065d:
            int r1 = r6.size()
            r2 = 0
        L_0x0662:
            if (r2 >= r1) goto L_0x0696
            java.lang.Object r3 = r6.get(r2)
            com.google.android.gms.internal.ads.gp r3 = (com.google.android.gms.internal.ads.C1174gp) r3
            int r7 = r3.f17652b
            r8 = 1970628964(0x75756964, float:3.1109627E32)
            if (r7 != r8) goto L_0x068e
            com.google.android.gms.internal.ads.fn r3 = r3.f14311c
            r8 = 8
            r3.j(r8)
            byte[] r7 = r0.f16382h
            r13 = 0
            r14 = 16
            r3.f(r7, r13, r14)
            byte[] r9 = f16366J
            boolean r7 = java.util.Arrays.equals(r7, r9)
            if (r7 == 0) goto L_0x068b
            b(r3, r14, r5)
        L_0x068b:
            r22 = 1
            goto L_0x0693
        L_0x068e:
            r8 = 8
            r14 = 16
            goto L_0x068b
        L_0x0693:
            int r2 = r2 + 1
            goto L_0x0662
        L_0x0696:
            r8 = 8
            r14 = 16
            goto L_0x0223
        L_0x069c:
            r44 = r1
            r25 = r2
            r30 = r3
            r8 = r4
            r15 = r6
            goto L_0x021b
        L_0x06a6:
            int r6 = r15 + 1
            r20 = r4
            r4 = r8
            r21 = r12
            r19 = r14
            r2 = r25
            r3 = r30
            r1 = r44
            r5 = 0
            goto L_0x0193
        L_0x06b8:
            r44 = r1
            r8 = r4
            r14 = r19
            r4 = r20
            r12 = r21
            r2 = 0
            com.google.android.gms.internal.ads.lF r1 = a(r11)
            if (r1 == 0) goto L_0x0717
            int r3 = r44.size()
            r5 = 0
        L_0x06cd:
            if (r5 >= r3) goto L_0x0717
            r6 = r44
            java.lang.Object r7 = r6.valueAt(r5)
            com.google.android.gms.internal.ads.r1 r7 = (com.google.android.gms.internal.ads.C1624r1) r7
            com.google.android.gms.internal.ads.B1 r9 = r7.f16195d
            com.google.android.gms.internal.ads.A1 r10 = r7.f16193b
            com.google.android.gms.internal.ads.o1 r10 = r10.f8691a
            int r11 = com.google.android.gms.internal.ads.So.f11890a
            int r10 = r10.f15491a
            com.google.android.gms.internal.ads.y1 r9 = r9.f8931a
            com.google.android.gms.internal.ads.z1[] r9 = r9.f17697l
            r9 = r9[r10]
            if (r9 == 0) goto L_0x06ec
            java.lang.String r9 = r9.f17928b
            goto L_0x06ed
        L_0x06ec:
            r9 = r2
        L_0x06ed:
            com.google.android.gms.internal.ads.lF r9 = r1.a(r9)
            com.google.android.gms.internal.ads.B1 r10 = r7.f16195d
            com.google.android.gms.internal.ads.y1 r10 = r10.f8931a
            com.google.android.gms.internal.ads.WG r10 = r10.f17693g
            r10.getClass()
            com.google.android.gms.internal.ads.yG r11 = new com.google.android.gms.internal.ads.yG
            r11.<init>(r10)
            java.lang.String r10 = r7.j
            r11.a(r10)
            r11.f17745p = r9
            com.google.android.gms.internal.ads.WG r9 = new com.google.android.gms.internal.ads.WG
            r9.<init>(r11)
            com.google.android.gms.internal.ads.c0 r7 = r7.f16192a
            r7.f(r9)
            r22 = 1
            int r5 = r5 + 1
            r44 = r6
            goto L_0x06cd
        L_0x0717:
            r6 = r44
            long r1 = r0.f16396w
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x075d
            int r1 = r6.size()
            r2 = 0
        L_0x0729:
            if (r2 >= r1) goto L_0x0756
            java.lang.Object r3 = r6.valueAt(r2)
            com.google.android.gms.internal.ads.r1 r3 = (com.google.android.gms.internal.ads.C1624r1) r3
            long r4 = r0.f16396w
            int r7 = r3.f16197f
        L_0x0735:
            com.google.android.gms.internal.ads.A1 r11 = r3.f16193b
            int r15 = r11.f8695e
            if (r7 >= r15) goto L_0x0750
            long[] r15 = r11.f8699i
            r16 = r15[r7]
            int r15 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r15 > 0) goto L_0x0750
            boolean[] r11 = r11.j
            boolean r11 = r11[r7]
            if (r11 == 0) goto L_0x074b
            r3.f16200i = r7
        L_0x074b:
            r22 = 1
            int r7 = r7 + 1
            goto L_0x0735
        L_0x0750:
            r22 = 1
            int r2 = r2 + 1
            r4 = 2
            goto L_0x0729
        L_0x0756:
            r22 = 1
            r0.f16396w = r9
        L_0x075a:
            r4 = r8
            goto L_0x0004
        L_0x075d:
            r22 = 1
            goto L_0x075a
        L_0x0760:
            r8 = r4
            r14 = r19
            r12 = r21
            r22 = 1
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L_0x075a
            java.lang.Object r1 = r7.peek()
            com.google.android.gms.internal.ads.ap r1 = (com.google.android.gms.internal.ads.C0909ap) r1
            java.util.ArrayList r1 = r1.f13310e
            r1.add(r9)
            goto L_0x075a
        L_0x0779:
            r13 = r5
            r0.f16389p = r13
            r0.f16392s = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1668s1.d(long):void");
    }

    public final void e(long j5, long j6) {
        SparseArray sparseArray = this.f16378d;
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C1624r1) sparseArray.valueAt(i6)).e();
        }
        this.f16386m.clear();
        this.f16395v = 0;
        ((PriorityQueue) this.f16387n.f5172e).clear();
        this.f16396w = j6;
        this.f16385l.clear();
        this.f16389p = 0;
        this.f16392s = 0;
    }

    public final void f(K k5) {
        if ((this.f16376b & 32) == 0) {
            k5 = new C0044k0(k5, this.f16375a);
        }
        this.f16372F = k5;
        int i6 = 0;
        this.f16389p = 0;
        this.f16392s = 0;
        C0965c0[] c0VarArr = new C0965c0[2];
        this.f16373G = c0VarArr;
        C0965c0[] c0VarArr2 = (C0965c0[]) So.g(0, c0VarArr);
        this.f16373G = c0VarArr2;
        for (C0965c0 f6 : c0VarArr2) {
            f6.f(f16367K);
        }
        List list = this.f16377c;
        this.f16374H = new C0965c0[list.size()];
        int i7 = 100;
        while (i6 < this.f16374H.length) {
            int i8 = i7 + 1;
            C0965c0 r6 = this.f16372F.r(i7, 3);
            r6.f((WG) list.get(i6));
            this.f16374H[i6] = r6;
            i6++;
            i7 = i8;
        }
    }

    public final /* synthetic */ List h() {
        return this.f16388o;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: com.google.android.gms.internal.ads.r1} */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x023d, code lost:
        if (r4 != 6) goto L_0x023f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x024b, code lost:
        if (com.google.android.gms.internal.ads.O5.g(r9, "video/hevc") == false) goto L_0x024e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0258, code lost:
        if (((r18 & 126) >> 1) != 39) goto L_0x024e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x025a, code lost:
        r4 = true;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r36, Q3.z r37) {
        /*
            r35 = this;
            r1 = r35
        L_0x0002:
            r0 = r36
        L_0x0004:
            int r2 = r1.f16389p
            java.util.ArrayDeque r3 = r1.f16385l
            android.util.SparseArray r4 = r1.f16378d
            r6 = 1936286840(0x73696478, float:1.8491255E31)
            r8 = 1
            r9 = 0
            r10 = 2
            Q3.L r11 = r1.f16387n
            r13 = 0
            if (r2 == 0) goto L_0x0611
            java.util.ArrayDeque r14 = r1.f16386m
            java.lang.String r15 = "FragmentedMp4Extractor"
            if (r2 == r8) goto L_0x03c7
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 == r10) goto L_0x036e
            com.google.android.gms.internal.ads.r1 r2 = r1.f16399z
            if (r2 != 0) goto L_0x00b8
            int r2 = r4.size()
            r18 = r10
            r6 = r13
            r10 = r9
        L_0x002e:
            if (r10 >= r2) goto L_0x006b
            java.lang.Object r19 = r4.valueAt(r10)
            r7 = r19
            com.google.android.gms.internal.ads.r1 r7 = (com.google.android.gms.internal.ads.C1624r1) r7
            boolean r5 = r7.f16203m
            if (r5 != 0) goto L_0x0044
            int r12 = r7.f16197f
            com.google.android.gms.internal.ads.B1 r8 = r7.f16195d
            int r8 = r8.f8932b
            if (r12 == r8) goto L_0x0067
        L_0x0044:
            com.google.android.gms.internal.ads.A1 r8 = r7.f16193b
            if (r5 == 0) goto L_0x004f
            int r12 = r7.f16199h
            int r3 = r8.f8694d
            if (r12 != r3) goto L_0x004f
            goto L_0x0067
        L_0x004f:
            if (r5 != 0) goto L_0x005a
            com.google.android.gms.internal.ads.B1 r3 = r7.f16195d
            long[] r3 = r3.f8933c
            int r5 = r7.f16197f
            r23 = r3[r5]
            goto L_0x0060
        L_0x005a:
            long[] r3 = r8.f8696f
            int r5 = r7.f16199h
            r23 = r3[r5]
        L_0x0060:
            int r3 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            if (r3 >= 0) goto L_0x0067
            r6 = r7
            r16 = r23
        L_0x0067:
            int r10 = r10 + 1
            r8 = 1
            goto L_0x002e
        L_0x006b:
            if (r6 != 0) goto L_0x008a
            long r2 = r1.f16394u
            r4 = r0
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4
            long r4 = r4.f9409u
            long r2 = r2 - r4
            int r2 = (int) r2
            if (r2 < 0) goto L_0x0083
            r3 = r0
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r3.k(r2)
            r1.f16389p = r9
            r1.f16392s = r9
            goto L_0x0004
        L_0x0083:
            java.lang.String r0 = "Offset to end of mdat was negative."
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r13, r0)
            throw r0
        L_0x008a:
            boolean r2 = r6.f16203m
            if (r2 != 0) goto L_0x0097
            com.google.android.gms.internal.ads.B1 r2 = r6.f16195d
            long[] r2 = r2.f8933c
            int r3 = r6.f16197f
            r3 = r2[r3]
            goto L_0x009f
        L_0x0097:
            com.google.android.gms.internal.ads.A1 r2 = r6.f16193b
            long[] r2 = r2.f8696f
            int r3 = r6.f16199h
            r3 = r2[r3]
        L_0x009f:
            r2 = r0
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r7 = r2.f9409u
            long r3 = r3 - r7
            int r2 = (int) r3
            if (r2 >= 0) goto L_0x00ae
            java.lang.String r2 = "Ignoring negative offset to sample data."
            com.google.android.gms.internal.ads.Ih.M(r15, r2)
            r2 = r9
        L_0x00ae:
            r3 = r0
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r3.k(r2)
            r1.f16399z = r6
            r2 = r6
            goto L_0x00ba
        L_0x00b8:
            r18 = r10
        L_0x00ba:
            int r3 = r1.f16389p
            r4 = 6
            com.google.android.gms.internal.ads.c0 r5 = r2.f16192a
            java.lang.String r6 = "video/hevc"
            java.lang.String r7 = "video/avc"
            com.google.android.gms.internal.ads.A1 r8 = r2.f16193b
            r10 = 3
            if (r3 != r10) goto L_0x0181
            boolean r3 = r2.f16203m
            if (r3 != 0) goto L_0x00d5
            com.google.android.gms.internal.ads.B1 r3 = r2.f16195d
            int[] r3 = r3.f8934d
            int r10 = r2.f16197f
            r3 = r3[r10]
            goto L_0x00db
        L_0x00d5:
            int[] r3 = r8.f8698h
            int r10 = r2.f16197f
            r3 = r3[r10]
        L_0x00db:
            r1.f16368A = r3
            com.google.android.gms.internal.ads.B1 r3 = r2.f16195d
            com.google.android.gms.internal.ads.y1 r3 = r3.f8931a
            com.google.android.gms.internal.ads.WG r3 = r3.f17693g
            java.lang.String r10 = r3.f12553m
            boolean r10 = java.util.Objects.equals(r10, r7)
            if (r10 != 0) goto L_0x00f0
            java.lang.String r3 = r3.f12553m
            java.util.Objects.equals(r3, r6)
        L_0x00f0:
            r3 = 1
            r1.f16371D = r3
            int r3 = r2.f16197f
            int r10 = r2.f16200i
            if (r3 >= r10) goto L_0x012f
            int r3 = r1.f16368A
            com.google.android.gms.internal.ads.E r0 = (com.google.android.gms.internal.ads.E) r0
            r0.k(r3)
            com.google.android.gms.internal.ads.z1 r0 = r2.c()
            if (r0 != 0) goto L_0x0107
            goto L_0x0124
        L_0x0107:
            com.google.android.gms.internal.ads.fn r3 = r8.f8703n
            int r0 = r0.f17930d
            if (r0 == 0) goto L_0x0110
            r3.k(r0)
        L_0x0110:
            int r0 = r2.f16197f
            boolean r5 = r8.f8700k
            if (r5 == 0) goto L_0x0124
            boolean[] r5 = r8.f8701l
            boolean r0 = r5[r0]
            if (r0 == 0) goto L_0x0124
            int r0 = r3.z()
            int r0 = r0 * r4
            r3.k(r0)
        L_0x0124:
            boolean r0 = r2.f()
            if (r0 != 0) goto L_0x012c
            r1.f16399z = r13
        L_0x012c:
            r10 = 3
            goto L_0x0369
        L_0x012f:
            com.google.android.gms.internal.ads.B1 r3 = r2.f16195d
            com.google.android.gms.internal.ads.y1 r3 = r3.f8931a
            int r3 = r3.f17694h
            r10 = 1
            if (r3 != r10) goto L_0x0146
            int r3 = r1.f16368A
            int r3 = r3 + -8
            r1.f16368A = r3
            r3 = r0
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r10 = 8
            r3.k(r10)
        L_0x0146:
            com.google.android.gms.internal.ads.B1 r3 = r2.f16195d
            com.google.android.gms.internal.ads.y1 r3 = r3.f8931a
            com.google.android.gms.internal.ads.WG r3 = r3.f17693g
            java.lang.String r10 = "audio/ac4"
            java.lang.String r3 = r3.f12553m
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L_0x016f
            int r3 = r1.f16368A
            r10 = 7
            int r3 = r2.b(r3, r10)
            r1.f16369B = r3
            int r3 = r1.f16368A
            com.google.android.gms.internal.ads.fn r12 = r1.f16383i
            com.google.android.gms.internal.ads.C1766uB.o(r3, r12)
            r5.d(r10, r12)
            int r3 = r1.f16369B
            int r3 = r3 + r10
            r1.f16369B = r3
            goto L_0x0177
        L_0x016f:
            int r3 = r1.f16368A
            int r3 = r2.b(r3, r9)
            r1.f16369B = r3
        L_0x0177:
            int r10 = r1.f16368A
            int r10 = r10 + r3
            r1.f16368A = r10
            r3 = 4
            r1.f16389p = r3
            r1.f16370C = r9
        L_0x0181:
            com.google.android.gms.internal.ads.B1 r3 = r2.f16195d
            boolean r10 = r2.f16203m
            if (r10 != 0) goto L_0x0190
            long[] r8 = r3.f8936f
            int r10 = r2.f16197f
            r15 = r8[r10]
        L_0x018d:
            r30 = r15
            goto L_0x0197
        L_0x0190:
            int r10 = r2.f16197f
            long[] r8 = r8.f8699i
            r15 = r8[r10]
            goto L_0x018d
        L_0x0197:
            com.google.android.gms.internal.ads.y1 r3 = r3.f8931a
            int r8 = r3.f17696k
            if (r8 != 0) goto L_0x01b4
        L_0x019d:
            int r3 = r1.f16369B
            int r4 = r1.f16368A
            if (r3 >= r4) goto L_0x01ae
            int r4 = r4 - r3
            int r3 = r5.c(r0, r4, r9)
            int r4 = r1.f16369B
            int r4 = r4 + r3
            r1.f16369B = r4
            goto L_0x019d
        L_0x01ae:
            r17 = r2
            r2 = r30
            goto L_0x0308
        L_0x01b4:
            com.google.android.gms.internal.ads.fn r10 = r1.f16380f
            byte[] r12 = r10.f14189a
            r12[r9] = r9
            r22 = 1
            r12[r22] = r9
            r12[r18] = r9
            r19 = 4
            int r8 = 4 - r8
        L_0x01c4:
            int r15 = r1.f16369B
            int r13 = r1.f16368A
            if (r15 >= r13) goto L_0x01ae
            int r13 = r1.f16370C
            com.google.android.gms.internal.ads.WG r15 = r3.f17693g
            if (r13 != 0) goto L_0x0286
            com.google.android.gms.internal.ads.c0[] r13 = r1.f16374H
            int r13 = r13.length
            int r4 = r3.f17696k
            if (r13 > 0) goto L_0x01e0
            boolean r13 = r1.f16371D
            if (r13 != 0) goto L_0x01dc
            goto L_0x01e0
        L_0x01dc:
            r17 = r2
            r13 = r9
            goto L_0x01f3
        L_0x01e0:
            int r13 = com.google.android.gms.internal.ads.Ih.m(r15)
            int r9 = r4 + r13
            r17 = r2
            int r2 = r1.f16368A
            r18 = r2
            int r2 = r1.f16369B
            int r2 = r18 - r2
            if (r9 <= r2) goto L_0x01f3
            r13 = 0
        L_0x01f3:
            int r4 = r4 + r13
            r2 = r0
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            r9 = 0
            r2.A(r12, r8, r4, r9)
            r10.j(r9)
            int r2 = r10.q()
            if (r2 < 0) goto L_0x027e
            int r2 = r2 - r13
            r1.f16370C = r2
            com.google.android.gms.internal.ads.fn r2 = r1.f16379e
            r2.j(r9)
            r4 = 4
            r5.d(r4, r2)
            int r2 = r1.f16369B
            int r2 = r2 + r4
            r1.f16369B = r2
            int r2 = r1.f16368A
            int r2 = r2 + r8
            r1.f16368A = r2
            com.google.android.gms.internal.ads.c0[] r2 = r1.f16374H
            int r2 = r2.length
            if (r2 <= 0) goto L_0x025c
            if (r13 <= 0) goto L_0x025c
            byte r2 = r12[r4]
            java.lang.String r4 = r15.f12553m
            boolean r4 = java.util.Objects.equals(r4, r7)
            java.lang.String r9 = r15.j
            if (r4 != 0) goto L_0x0238
            boolean r4 = com.google.android.gms.internal.ads.O5.g(r9, r7)
            if (r4 == 0) goto L_0x0234
            goto L_0x0238
        L_0x0234:
            r18 = r2
            r2 = 6
            goto L_0x023f
        L_0x0238:
            r4 = r2 & 31
            r18 = r2
            r2 = 6
            if (r4 == r2) goto L_0x025a
        L_0x023f:
            java.lang.String r4 = r15.f12553m
            boolean r4 = java.util.Objects.equals(r4, r6)
            if (r4 != 0) goto L_0x0250
            boolean r4 = com.google.android.gms.internal.ads.O5.g(r9, r6)
            if (r4 == 0) goto L_0x024e
            goto L_0x0250
        L_0x024e:
            r4 = 0
            goto L_0x025e
        L_0x0250:
            r4 = r18 & 126(0x7e, float:1.77E-43)
            r22 = 1
            int r4 = r4 >> 1
            r9 = 39
            if (r4 != r9) goto L_0x024e
        L_0x025a:
            r4 = 1
            goto L_0x025e
        L_0x025c:
            r2 = 6
            goto L_0x024e
        L_0x025e:
            r1.E = r4
            r5.d(r13, r10)
            int r4 = r1.f16369B
            int r4 = r4 + r13
            r1.f16369B = r4
            if (r13 <= 0) goto L_0x0277
            boolean r4 = r1.f16371D
            if (r4 != 0) goto L_0x0277
            boolean r4 = com.google.android.gms.internal.ads.Ih.T(r12, r13, r15)
            if (r4 == 0) goto L_0x0277
            r4 = 1
            r1.f16371D = r4
        L_0x0277:
            r4 = r2
            r2 = r17
        L_0x027a:
            r9 = 0
            r13 = 0
            goto L_0x01c4
        L_0x027e:
            java.lang.String r0 = "Invalid NAL length"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x0286:
            r17 = r2
            r2 = r4
            boolean r4 = r1.E
            if (r4 == 0) goto L_0x02ec
            com.google.android.gms.internal.ads.fn r4 = r1.f16381g
            r4.g(r13)
            byte[] r9 = r4.f14189a
            int r13 = r1.f16370C
            r2 = r0
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            r21 = r3
            r3 = 0
            r2.A(r9, r3, r13, r3)
            int r2 = r1.f16370C
            r5.d(r2, r4)
            int r2 = r1.f16370C
            byte[] r9 = r4.f14189a
            int r13 = r4.f14191c
            int r9 = com.google.android.gms.internal.ads.Ih.s(r13, r9)
            r4.j(r3)
            r4.i(r9)
            int r9 = r15.f12555o
            r13 = -1
            if (r9 != r13) goto L_0x02c6
            int r9 = r11.f5168a
            if (r9 == 0) goto L_0x02c2
            r11.f5168a = r3
            r11.y(r3)
        L_0x02c2:
            r9 = r2
            r2 = r30
            goto L_0x02d8
        L_0x02c6:
            int r3 = r11.f5168a
            if (r3 == r9) goto L_0x02c2
            if (r9 < 0) goto L_0x02ce
            r3 = 1
            goto L_0x02cf
        L_0x02ce:
            r3 = 0
        L_0x02cf:
            com.google.android.gms.internal.ads.C7.k0(r3)
            r11.f5168a = r9
            r11.y(r9)
            goto L_0x02c2
        L_0x02d8:
            r11.x(r2, r4)
            int r4 = r17.a()
            r19 = 4
            r4 = r4 & 4
            if (r4 == 0) goto L_0x02ea
            r4 = 0
            r11.y(r4)
            goto L_0x02f5
        L_0x02ea:
            r4 = 0
            goto L_0x02f5
        L_0x02ec:
            r21 = r3
            r2 = r30
            r4 = 0
            int r9 = r5.c(r0, r13, r4)
        L_0x02f5:
            int r4 = r1.f16369B
            int r4 = r4 + r9
            r1.f16369B = r4
            int r4 = r1.f16370C
            int r4 = r4 - r9
            r1.f16370C = r4
            r30 = r2
            r2 = r17
            r3 = r21
            r4 = 6
            goto L_0x027a
        L_0x0308:
            int r0 = r17.a()
            boolean r4 = r1.f16371D
            if (r4 != 0) goto L_0x0313
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 | r4
        L_0x0313:
            r26 = r0
            com.google.android.gms.internal.ads.z1 r0 = r17.c()
            if (r0 == 0) goto L_0x0320
            com.google.android.gms.internal.ads.b0 r0 = r0.f17929c
            r29 = r0
            goto L_0x0322
        L_0x0320:
            r29 = 0
        L_0x0322:
            int r0 = r1.f16368A
            r28 = 0
            r27 = r0
            r24 = r2
            r23 = r5
            r23.e(r24, r26, r27, r28, r29)
        L_0x032f:
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto L_0x035e
            java.lang.Object r0 = r14.removeFirst()
            com.google.android.gms.internal.ads.q1 r0 = (com.google.android.gms.internal.ads.C1581q1) r0
            int r4 = r1.f16395v
            int r5 = r0.f16025c
            int r4 = r4 - r5
            r1.f16395v = r4
            boolean r4 = r0.f16024b
            long r5 = r0.f16023a
            if (r4 == 0) goto L_0x0349
            long r5 = r5 + r2
        L_0x0349:
            r8 = r5
            com.google.android.gms.internal.ads.c0[] r4 = r1.f16373G
            int r5 = r4.length
            r6 = 0
        L_0x034e:
            if (r6 >= r5) goto L_0x032f
            r7 = r4[r6]
            int r12 = r1.f16395v
            r10 = 1
            int r11 = r0.f16025c
            r13 = 0
            r7.e(r8, r10, r11, r12, r13)
            int r6 = r6 + 1
            goto L_0x034e
        L_0x035e:
            boolean r0 = r17.f()
            if (r0 != 0) goto L_0x012c
            r2 = 0
            r1.f16399z = r2
            goto L_0x012c
        L_0x0369:
            r1.f16389p = r10
            r32 = 0
            return r32
        L_0x036e:
            int r2 = r4.size()
            r3 = 0
            r5 = 0
        L_0x0374:
            if (r5 >= r2) goto L_0x0393
            java.lang.Object r6 = r4.valueAt(r5)
            com.google.android.gms.internal.ads.r1 r6 = (com.google.android.gms.internal.ads.C1624r1) r6
            com.google.android.gms.internal.ads.A1 r6 = r6.f16193b
            boolean r7 = r6.f8704o
            if (r7 == 0) goto L_0x0390
            long r6 = r6.f8693c
            int r8 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r8 >= 0) goto L_0x0390
            java.lang.Object r3 = r4.valueAt(r5)
            com.google.android.gms.internal.ads.r1 r3 = (com.google.android.gms.internal.ads.C1624r1) r3
            r16 = r6
        L_0x0390:
            int r5 = r5 + 1
            goto L_0x0374
        L_0x0393:
            if (r3 != 0) goto L_0x039a
            r10 = 3
            r1.f16389p = r10
            goto L_0x0004
        L_0x039a:
            r2 = r0
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r4 = r2.f9409u
            long r4 = r16 - r4
            int r2 = (int) r4
            if (r2 < 0) goto L_0x03bf
            r4 = r0
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4
            r4.k(r2)
            com.google.android.gms.internal.ads.A1 r2 = r3.f16193b
            com.google.android.gms.internal.ads.fn r3 = r2.f8703n
            byte[] r5 = r3.f14189a
            int r3 = r3.f14191c
            r9 = 0
            r4.A(r5, r9, r3, r9)
            com.google.android.gms.internal.ads.fn r3 = r2.f8703n
            r3.j(r9)
            r2.f8704o = r9
            goto L_0x0004
        L_0x03bf:
            java.lang.String r0 = "Offset to encryption data was negative."
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x03c7:
            r18 = r10
            long r4 = r1.f16391r
            int r2 = r1.f16392s
            long r7 = (long) r2
            long r4 = r4 - r7
            com.google.android.gms.internal.ads.fn r2 = r1.f16393t
            int r4 = (int) r4
            if (r2 == 0) goto L_0x05ff
            byte[] r5 = r2.f14189a
            r7 = r0
            com.google.android.gms.internal.ads.E r7 = (com.google.android.gms.internal.ads.E) r7
            r9 = 0
            r10 = 8
            r7.A(r5, r10, r4, r9)
            com.google.android.gms.internal.ads.gp r4 = new com.google.android.gms.internal.ads.gp
            int r5 = r1.f16390q
            r4.<init>(r5, r2)
            r7 = r0
            com.google.android.gms.internal.ads.E r7 = (com.google.android.gms.internal.ads.E) r7
            long r7 = r7.f9409u
            boolean r9 = r3.isEmpty()
            if (r9 != 0) goto L_0x03fe
            java.lang.Object r2 = r3.peek()
            com.google.android.gms.internal.ads.ap r2 = (com.google.android.gms.internal.ads.C0909ap) r2
            java.util.ArrayList r2 = r2.f13309d
            r2.add(r4)
            goto L_0x0606
        L_0x03fe:
            if (r5 != r6) goto L_0x04cd
            r10 = 8
            r2.j(r10)
            int r3 = r2.q()
            int r3 = com.google.android.gms.internal.ads.C1449n1.a(r3)
            r4 = 4
            r2.k(r4)
            long r13 = r2.D()
            if (r3 != 0) goto L_0x0422
            long r3 = r2.D()
            long r5 = r2.D()
        L_0x041f:
            long r5 = r5 + r7
            r9 = r3
            goto L_0x042b
        L_0x0422:
            long r3 = r2.E()
            long r5 = r2.E()
            goto L_0x041f
        L_0x042b:
            r11 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r15 = java.math.RoundingMode.DOWN
            long r3 = com.google.android.gms.internal.ads.So.v(r9, r11, r13, r15)
            r7 = r18
            r2.k(r7)
            int r7 = r2.z()
            int[] r8 = new int[r7]
            long[] r11 = new long[r7]
            long[] r12 = new long[r7]
            long[] r15 = new long[r7]
            r20 = r3
            r16 = r9
            r9 = 0
        L_0x044a:
            if (r9 >= r7) goto L_0x04a3
            int r10 = r2.q()
            r18 = -2147483648(0xffffffff80000000, float:-0.0)
            r18 = r10 & r18
            if (r18 != 0) goto L_0x049b
            long r23 = r2.D()
            r18 = 2147483647(0x7fffffff, float:NaN)
            r10 = r10 & r18
            r8[r9] = r10
            r11[r9] = r5
            r15[r9] = r20
            long r16 = r16 + r23
            r10 = r11
            r18 = r12
            r11 = 1000000(0xf4240, double:4.940656E-318)
            r20 = r15
            java.math.RoundingMode r15 = java.math.RoundingMode.DOWN
            r32 = r9
            r0 = r10
            r9 = r16
            r16 = r3
            r3 = r18
            r4 = r20
            long r20 = com.google.android.gms.internal.ads.So.v(r9, r11, r13, r15)
            r11 = r4[r32]
            long r11 = r20 - r11
            r3[r32] = r11
            r11 = 4
            r2.k(r11)
            r12 = r8[r32]
            long r11 = (long) r12
            long r5 = r5 + r11
            int r11 = r32 + 1
            r12 = r3
            r15 = r4
            r3 = r16
            r16 = r9
            r9 = r11
            r11 = r0
            r0 = r36
            goto L_0x044a
        L_0x049b:
            java.lang.String r0 = "Unhandled indirect reference"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x04a3:
            r16 = r3
            r0 = r11
            r3 = r12
            r4 = r15
            java.lang.Long r2 = java.lang.Long.valueOf(r16)
            com.google.android.gms.internal.ads.D r5 = new com.google.android.gms.internal.ads.D
            r5.<init>(r8, r0, r3, r4)
            android.util.Pair r0 = android.util.Pair.create(r2, r5)
            java.lang.Object r2 = r0.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r1.f16398y = r2
            com.google.android.gms.internal.ads.K r2 = r1.f16372F
            java.lang.Object r0 = r0.second
            com.google.android.gms.internal.ads.W r0 = (com.google.android.gms.internal.ads.W) r0
            r2.t(r0)
            r3 = 1
            r1.I = r3
            goto L_0x0606
        L_0x04cd:
            r0 = 1701671783(0x656d7367, float:7.0083103E22)
            if (r5 != r0) goto L_0x0606
            com.google.android.gms.internal.ads.c0[] r0 = r1.f16373G
            int r0 = r0.length
            if (r0 == 0) goto L_0x0606
            r10 = 8
            r2.j(r10)
            int r0 = r2.q()
            int r0 = com.google.android.gms.internal.ads.C1449n1.a(r0)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L_0x0525
            r10 = 1
            if (r0 == r10) goto L_0x04f5
            java.lang.String r2 = "Skipping unsupported emsg version: "
            androidx.fragment.app.C0564w.o(r0, r2, r15)
            goto L_0x0606
        L_0x04f5:
            long r9 = r2.D()
            long r5 = r2.E()
            java.math.RoundingMode r11 = java.math.RoundingMode.DOWN
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r12 = com.google.android.gms.internal.ads.So.v(r5, r7, r9, r11)
            long r5 = r2.D()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = com.google.android.gms.internal.ads.So.v(r5, r7, r9, r11)
            long r7 = r2.D()
            java.lang.String r0 = r2.G()
            r0.getClass()
            java.lang.String r9 = r2.G()
            r9.getClass()
            r10 = r7
            r7 = r3
            goto L_0x0561
        L_0x0525:
            java.lang.String r0 = r2.G()
            r0.getClass()
            java.lang.String r9 = r2.G()
            r9.getClass()
            long r19 = r2.D()
            long r15 = r2.D()
            java.math.RoundingMode r21 = java.math.RoundingMode.DOWN
            r17 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = com.google.android.gms.internal.ads.So.v(r15, r17, r19, r21)
            long r7 = r1.f16398y
            int r10 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r10 == 0) goto L_0x054d
            long r7 = r7 + r5
            r12 = r7
            goto L_0x054e
        L_0x054d:
            r12 = r3
        L_0x054e:
            long r15 = r2.D()
            r17 = 1000(0x3e8, double:4.94E-321)
            long r7 = com.google.android.gms.internal.ads.So.v(r15, r17, r19, r21)
            long r10 = r2.D()
            r33 = r7
            r7 = r5
            r5 = r33
        L_0x0561:
            int r15 = r2.o()
            byte[] r15 = new byte[r15]
            r16 = r3
            int r3 = r2.o()
            r4 = 0
            r2.f(r15, r4, r3)
            com.google.android.gms.internal.ads.B0 r2 = new com.google.android.gms.internal.ads.B0
            com.google.android.gms.internal.ads.fn r2 = new com.google.android.gms.internal.ads.fn
            com.google.android.gms.internal.ads.Xi r3 = r1.j
            java.lang.Object r4 = r3.f12733s
            java.io.ByteArrayOutputStream r4 = (java.io.ByteArrayOutputStream) r4
            r4.reset()
            java.lang.Object r3 = r3.f12734t
            java.io.DataOutputStream r3 = (java.io.DataOutputStream) r3
            r3.writeBytes(r0)     // Catch:{ IOException -> 0x05f8 }
            r0 = 0
            r3.writeByte(r0)     // Catch:{ IOException -> 0x05f8 }
            r3.writeBytes(r9)     // Catch:{ IOException -> 0x05f8 }
            r3.writeByte(r0)     // Catch:{ IOException -> 0x05f8 }
            r3.writeLong(r5)     // Catch:{ IOException -> 0x05f8 }
            r3.writeLong(r10)     // Catch:{ IOException -> 0x05f8 }
            r3.write(r15)     // Catch:{ IOException -> 0x05f8 }
            r3.flush()     // Catch:{ IOException -> 0x05f8 }
            byte[] r0 = r4.toByteArray()     // Catch:{ IOException -> 0x05f8 }
            r2.<init>((byte[]) r0)
            int r0 = r2.o()
            com.google.android.gms.internal.ads.c0[] r3 = r1.f16373G
            int r4 = r3.length
            r5 = 0
        L_0x05aa:
            if (r5 >= r4) goto L_0x05b8
            r6 = r3[r5]
            r9 = 0
            r2.j(r9)
            r6.d(r0, r2)
            int r5 = r5 + 1
            goto L_0x05aa
        L_0x05b8:
            int r2 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r2 != 0) goto L_0x05cb
            com.google.android.gms.internal.ads.q1 r2 = new com.google.android.gms.internal.ads.q1
            r3 = 1
            r2.<init>(r0, r7, r3)
            r14.addLast(r2)
            int r2 = r1.f16395v
            int r2 = r2 + r0
            r1.f16395v = r2
            goto L_0x0606
        L_0x05cb:
            boolean r2 = r14.isEmpty()
            if (r2 != 0) goto L_0x05e0
            com.google.android.gms.internal.ads.q1 r2 = new com.google.android.gms.internal.ads.q1
            r9 = 0
            r2.<init>(r0, r12, r9)
            r14.addLast(r2)
            int r2 = r1.f16395v
            int r2 = r2 + r0
            r1.f16395v = r2
            goto L_0x0606
        L_0x05e0:
            com.google.android.gms.internal.ads.c0[] r2 = r1.f16373G
            int r3 = r2.length
            r9 = 0
        L_0x05e4:
            if (r9 >= r3) goto L_0x0606
            r15 = r2[r9]
            r21 = 0
            r18 = 1
            r20 = 0
            r19 = r0
            r16 = r12
            r15.e(r16, r18, r19, r20, r21)
            int r9 = r9 + 1
            goto L_0x05e4
        L_0x05f8:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r0)
            throw r2
        L_0x05ff:
            r0 = r36
            com.google.android.gms.internal.ads.E r0 = (com.google.android.gms.internal.ads.E) r0
            r0.k(r4)
        L_0x0606:
            r0 = r36
            com.google.android.gms.internal.ads.E r0 = (com.google.android.gms.internal.ads.E) r0
            long r2 = r0.f9409u
            r1.d(r2)
            goto L_0x0002
        L_0x0611:
            int r0 = r1.f16392s
            com.google.android.gms.internal.ads.fn r2 = r1.f16384k
            if (r0 != 0) goto L_0x063e
            byte[] r0 = r2.f14189a
            r5 = r36
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r7 = 8
            r9 = 0
            r10 = 1
            boolean r0 = r5.A(r0, r9, r7, r10)
            if (r0 != 0) goto L_0x062d
            r11.y(r9)
            r20 = -1
            return r20
        L_0x062d:
            r1.f16392s = r7
            r2.j(r9)
            long r7 = r2.D()
            r1.f16391r = r7
            int r0 = r2.q()
            r1.f16390q = r0
        L_0x063e:
            long r7 = r1.f16391r
            r9 = 1
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x065e
            byte[] r0 = r2.f14189a
            r5 = r36
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r9 = 0
            r10 = 8
            r5.A(r0, r10, r10, r9)
            int r0 = r1.f16392s
            int r0 = r0 + r10
            r1.f16392s = r0
            long r7 = r2.E()
            r1.f16391r = r7
            goto L_0x0691
        L_0x065e:
            r9 = 0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0691
            r0 = r36
            com.google.android.gms.internal.ads.E r0 = (com.google.android.gms.internal.ads.E) r0
            long r7 = r0.f9408t
            r9 = -1
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0680
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x067f
            java.lang.Object r0 = r3.peek()
            com.google.android.gms.internal.ads.ap r0 = (com.google.android.gms.internal.ads.C0909ap) r0
            long r7 = r0.f13308c
            goto L_0x0680
        L_0x067f:
            r7 = r9
        L_0x0680:
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L_0x0691
            r0 = r36
            com.google.android.gms.internal.ads.E r0 = (com.google.android.gms.internal.ads.E) r0
            long r9 = r0.f9409u
            long r7 = r7 - r9
            int r0 = r1.f16392s
            long r9 = (long) r0
            long r7 = r7 + r9
            r1.f16391r = r7
        L_0x0691:
            long r7 = r1.f16391r
            int r0 = r1.f16392s
            long r9 = (long) r0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 < 0) goto L_0x0815
            r0 = r36
            com.google.android.gms.internal.ads.E r0 = (com.google.android.gms.internal.ads.E) r0
            long r7 = r0.f9409u
            long r7 = r7 - r9
            int r0 = r1.f16390q
            r5 = 1835295092(0x6d646174, float:4.4175247E27)
            r9 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r0 == r9) goto L_0x06ad
            if (r0 != r5) goto L_0x06c0
        L_0x06ad:
            boolean r0 = r1.I
            if (r0 != 0) goto L_0x06c0
            com.google.android.gms.internal.ads.K r0 = r1.f16372F
            com.google.android.gms.internal.ads.M r10 = new com.google.android.gms.internal.ads.M
            long r11 = r1.f16397x
            r10.<init>(r11, r7)
            r0.t(r10)
            r10 = 1
            r1.I = r10
        L_0x06c0:
            int r0 = r1.f16390q
            if (r0 != r9) goto L_0x06da
            int r0 = r4.size()
            r10 = 0
        L_0x06c9:
            if (r10 >= r0) goto L_0x06da
            java.lang.Object r11 = r4.valueAt(r10)
            com.google.android.gms.internal.ads.r1 r11 = (com.google.android.gms.internal.ads.C1624r1) r11
            com.google.android.gms.internal.ads.A1 r11 = r11.f16193b
            r11.f8693c = r7
            r11.f8692b = r7
            int r10 = r10 + 1
            goto L_0x06c9
        L_0x06da:
            int r0 = r1.f16390q
            if (r0 != r5) goto L_0x06eb
            r4 = 0
            r1.f16399z = r4
            long r2 = r1.f16391r
            long r7 = r7 + r2
            r1.f16394u = r7
            r7 = 2
            r1.f16389p = r7
            goto L_0x0002
        L_0x06eb:
            r4 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r0 == r4) goto L_0x07ec
            r4 = 1953653099(0x7472616b, float:7.681346E31)
            if (r0 == r4) goto L_0x07ec
            r4 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r0 == r4) goto L_0x07ec
            r4 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r0 == r4) goto L_0x07ec
            r4 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r0 == r4) goto L_0x07ec
            if (r0 == r9) goto L_0x07ec
            r4 = 1953653094(0x74726166, float:7.6813435E31)
            if (r0 == r4) goto L_0x07ec
            r4 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r0 == r4) goto L_0x07ec
            r4 = 1701082227(0x65647473, float:6.742798E22)
            if (r0 != r4) goto L_0x0717
            goto L_0x07ec
        L_0x0717:
            r3 = 1751411826(0x68646c72, float:4.3148E24)
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r0 == r3) goto L_0x07b9
            r3 = 1835296868(0x6d646864, float:4.418049E27)
            if (r0 == r3) goto L_0x07b9
            r3 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r0 == r3) goto L_0x07b9
            if (r0 == r6) goto L_0x07b9
            r3 = 1937011556(0x73747364, float:1.9367383E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1937011827(0x73747473, float:1.9367711E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1668576371(0x63747473, float:4.5093966E21)
            if (r0 == r3) goto L_0x07b9
            r3 = 1937011555(0x73747363, float:1.9367382E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1937011578(0x7374737a, float:1.936741E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r0 == r3) goto L_0x07b9
            r3 = 1937011571(0x73747373, float:1.9367401E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1952867444(0x74666474, float:7.3014264E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1952868452(0x74666864, float:7.301914E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1953196132(0x746b6864, float:7.46037E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1953654136(0x74726578, float:7.6818474E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1953658222(0x7472756e, float:7.683823E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1886614376(0x70737368, float:3.013775E29)
            if (r0 == r3) goto L_0x07b9
            r3 = 1935763834(0x7361697a, float:1.785898E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1935763823(0x7361696f, float:1.7858967E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1936027235(0x73656e63, float:1.8177412E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1970628964(0x75756964, float:3.1109627E32)
            if (r0 == r3) goto L_0x07b9
            r3 = 1935828848(0x73626770, float:1.7937577E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1936158820(0x73677064, float:1.8336489E31)
            if (r0 == r3) goto L_0x07b9
            r3 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r0 == r3) goto L_0x07b9
            r3 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r0 == r3) goto L_0x07b9
            r3 = 1701671783(0x656d7367, float:7.0083103E22)
            if (r0 != r3) goto L_0x07a4
            goto L_0x07b9
        L_0x07a4:
            long r2 = r1.f16391r
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x07b2
            r2 = 0
            r1.f16393t = r2
            r10 = 1
            r1.f16389p = r10
            goto L_0x0002
        L_0x07b2:
            java.lang.String r0 = "Skipping atom with length > 2147483647 (unsupported)."
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.b(r0)
            throw r0
        L_0x07b9:
            int r0 = r1.f16392s
            r10 = 8
            if (r0 != r10) goto L_0x07e5
            long r6 = r1.f16391r
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x07de
            com.google.android.gms.internal.ads.fn r0 = new com.google.android.gms.internal.ads.fn
            long r3 = r1.f16391r
            int r3 = (int) r3
            r0.<init>((int) r3)
            byte[] r2 = r2.f14189a
            byte[] r3 = r0.f14189a
            r9 = 0
            r10 = 8
            java.lang.System.arraycopy(r2, r9, r3, r9, r10)
            r1.f16393t = r0
            r10 = 1
            r1.f16389p = r10
            goto L_0x0002
        L_0x07de:
            java.lang.String r0 = "Leaf atom with length > 2147483647 (unsupported)."
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.b(r0)
            throw r0
        L_0x07e5:
            java.lang.String r0 = "Leaf atom defines extended atom size (unsupported)."
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.b(r0)
            throw r0
        L_0x07ec:
            r2 = r36
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r4 = r2.f9409u
            long r6 = r1.f16391r
            long r4 = r4 + r6
            com.google.android.gms.internal.ads.ap r2 = new com.google.android.gms.internal.ads.ap
            r6 = -8
            long r4 = r4 + r6
            r2.<init>(r4, r0)
            r3.push(r2)
            long r2 = r1.f16391r
            int r0 = r1.f16392s
            long r6 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x080e
            r1.d(r4)
            goto L_0x0002
        L_0x080e:
            r9 = 0
            r1.f16389p = r9
            r1.f16392s = r9
            goto L_0x0002
        L_0x0815:
            java.lang.String r0 = "Atom size less than header length (unsupported)."
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.b(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1668s1.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}

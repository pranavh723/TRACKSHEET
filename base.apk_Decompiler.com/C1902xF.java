package com.google.android.gms.internal.ads;

import M1.C0153n;
import W3.g;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.xF  reason: case insensitive filesystem */
public abstract class C1902xF implements C1462nE {

    /* renamed from: P0  reason: collision with root package name */
    public static final byte[] f17495P0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A  reason: collision with root package name */
    public WG[] f17496A;

    /* renamed from: A0  reason: collision with root package name */
    public int f17497A0;

    /* renamed from: B  reason: collision with root package name */
    public long f17498B;

    /* renamed from: B0  reason: collision with root package name */
    public boolean f17499B0;

    /* renamed from: C  reason: collision with root package name */
    public long f17500C;

    /* renamed from: C0  reason: collision with root package name */
    public boolean f17501C0;

    /* renamed from: D  reason: collision with root package name */
    public long f17502D;

    /* renamed from: D0  reason: collision with root package name */
    public boolean f17503D0;
    public boolean E;

    /* renamed from: E0  reason: collision with root package name */
    public long f17504E0;

    /* renamed from: F  reason: collision with root package name */
    public boolean f17505F;

    /* renamed from: F0  reason: collision with root package name */
    public long f17506F0;

    /* renamed from: G  reason: collision with root package name */
    public C1597qa f17507G;

    /* renamed from: G0  reason: collision with root package name */
    public boolean f17508G0;

    /* renamed from: H  reason: collision with root package name */
    public WF f17509H;

    /* renamed from: H0  reason: collision with root package name */
    public boolean f17510H0;
    public MG I;

    /* renamed from: I0  reason: collision with root package name */
    public boolean f17511I0;

    /* renamed from: J  reason: collision with root package name */
    public final C1702ss f17512J;

    /* renamed from: J0  reason: collision with root package name */
    public C1900xD f17513J0;

    /* renamed from: K  reason: collision with root package name */
    public final C1712t1 f17514K;

    /* renamed from: K0  reason: collision with root package name */
    public C1858wF f17515K0;

    /* renamed from: L  reason: collision with root package name */
    public final float f17516L;

    /* renamed from: L0  reason: collision with root package name */
    public long f17517L0;

    /* renamed from: M  reason: collision with root package name */
    public final C1856wD f17518M;

    /* renamed from: M0  reason: collision with root package name */
    public boolean f17519M0;

    /* renamed from: N  reason: collision with root package name */
    public final C1856wD f17520N;

    /* renamed from: N0  reason: collision with root package name */
    public C1262iq f17521N0;

    /* renamed from: O  reason: collision with root package name */
    public final C1856wD f17522O;
    public C1262iq O0;

    /* renamed from: P  reason: collision with root package name */
    public final C1595qF f17523P;

    /* renamed from: Q  reason: collision with root package name */
    public final MediaCodec.BufferInfo f17524Q;

    /* renamed from: R  reason: collision with root package name */
    public final ArrayDeque f17525R;

    /* renamed from: S  reason: collision with root package name */
    public final C0966c1 f17526S;

    /* renamed from: T  reason: collision with root package name */
    public WG f17527T;
    public WG U;

    /* renamed from: V  reason: collision with root package name */
    public QD f17528V;

    /* renamed from: W  reason: collision with root package name */
    public final long f17529W;

    /* renamed from: X  reason: collision with root package name */
    public float f17530X;

    /* renamed from: Y  reason: collision with root package name */
    public float f17531Y;

    /* renamed from: Z  reason: collision with root package name */
    public C1682sF f17532Z;

    /* renamed from: a0  reason: collision with root package name */
    public WG f17533a0;

    /* renamed from: b0  reason: collision with root package name */
    public MediaFormat f17534b0;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f17535c0;

    /* renamed from: d0  reason: collision with root package name */
    public float f17536d0;

    /* renamed from: e0  reason: collision with root package name */
    public ArrayDeque f17537e0;

    /* renamed from: f0  reason: collision with root package name */
    public C1814vF f17538f0;

    /* renamed from: g0  reason: collision with root package name */
    public C1770uF f17539g0;

    /* renamed from: h0  reason: collision with root package name */
    public int f17540h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f17541i0;

    /* renamed from: j0  reason: collision with root package name */
    public boolean f17542j0;
    public boolean k0;

    /* renamed from: l0  reason: collision with root package name */
    public boolean f17543l0;

    /* renamed from: m0  reason: collision with root package name */
    public boolean f17544m0;
    public long n0;

    /* renamed from: o0  reason: collision with root package name */
    public long f17545o0;

    /* renamed from: p0  reason: collision with root package name */
    public int f17546p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f17547q0;

    /* renamed from: r  reason: collision with root package name */
    public final Object f17548r = new Object();

    /* renamed from: r0  reason: collision with root package name */
    public ByteBuffer f17549r0;

    /* renamed from: s  reason: collision with root package name */
    public final int f17550s;

    /* renamed from: s0  reason: collision with root package name */
    public boolean f17551s0;

    /* renamed from: t  reason: collision with root package name */
    public final Xr f17552t;

    /* renamed from: t0  reason: collision with root package name */
    public boolean f17553t0;

    /* renamed from: u  reason: collision with root package name */
    public C1637rE f17554u;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f17555u0;

    /* renamed from: v  reason: collision with root package name */
    public int f17556v;

    /* renamed from: v0  reason: collision with root package name */
    public boolean f17557v0;

    /* renamed from: w  reason: collision with root package name */
    public GE f17558w;

    /* renamed from: w0  reason: collision with root package name */
    public boolean f17559w0;

    /* renamed from: x  reason: collision with root package name */
    public An f17560x;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f17561x0;

    /* renamed from: y  reason: collision with root package name */
    public int f17562y;

    /* renamed from: y0  reason: collision with root package name */
    public int f17563y0;

    /* renamed from: z  reason: collision with root package name */
    public C1639rG f17564z;

    /* renamed from: z0  reason: collision with root package name */
    public int f17565z0;

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, com.google.android.gms.internal.ads.Xr] */
    /* JADX WARNING: type inference failed for: r4v6, types: [com.google.android.gms.internal.ads.qF, com.google.android.gms.internal.ads.wD] */
    /* JADX WARNING: type inference failed for: r4v8, types: [java.lang.Object, com.google.android.gms.internal.ads.c1] */
    /* JADX WARNING: type inference failed for: r4v11, types: [java.lang.Object, com.google.android.gms.internal.ads.xD] */
    public C1902xF(int i6, C1702ss ssVar, float f6) {
        C1712t1 t1Var = C1712t1.E;
        this.f17550s = i6;
        this.f17552t = new Object();
        this.f17502D = Long.MIN_VALUE;
        this.f17507G = C1597qa.f16093a;
        this.f17512J = ssVar;
        this.f17514K = t1Var;
        this.f17516L = f6;
        this.f17518M = new C1856wD(0);
        this.f17520N = new C1856wD(0);
        this.f17522O = new C1856wD(2);
        ? wDVar = new C1856wD(2);
        wDVar.f16066l = 32;
        this.f17523P = wDVar;
        this.f17524Q = new MediaCodec.BufferInfo();
        this.f17530X = 1.0f;
        this.f17531Y = 1.0f;
        this.f17529W = -9223372036854775807L;
        this.f17525R = new ArrayDeque();
        this.f17515K0 = C1858wF.f17346e;
        wDVar.e(0);
        wDVar.f17341e.order(ByteOrder.nativeOrder());
        ? obj = new Object();
        obj.f13617t = C1120ff.f14163a;
        obj.f13616s = 0;
        obj.f13615r = 2;
        this.f17526S = obj;
        this.f17536d0 = -1.0f;
        this.f17540h0 = 0;
        this.f17563y0 = 0;
        this.f17546p0 = -1;
        this.f17547q0 = -1;
        this.f17545o0 = -9223372036854775807L;
        this.f17504E0 = -9223372036854775807L;
        this.f17506F0 = -9223372036854775807L;
        this.f17517L0 = -9223372036854775807L;
        this.n0 = -9223372036854775807L;
        this.f17565z0 = 0;
        this.f17497A0 = 0;
        this.f17513J0 = new Object();
    }

    public final boolean A() {
        if (this.f17532Z == null) {
            return false;
        }
        int i6 = this.f17497A0;
        if (i6 == 3 || ((this.f17541i0 && !this.f17503D0) || (this.f17542j0 && this.f17501C0))) {
            x();
            return true;
        }
        if (i6 == 2) {
            int i7 = So.f11890a;
            try {
                C1262iq iqVar = this.O0;
                iqVar.getClass();
                this.f17521N0 = iqVar;
                this.f17565z0 = 0;
                this.f17497A0 = 0;
            } catch (DD e4) {
                Ih.P("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e4);
                x();
                return true;
            }
        }
        Q();
        return false;
    }

    public boolean C(C1856wD wDVar) {
        return false;
    }

    public boolean D(C1770uF uFVar) {
        return true;
    }

    public final void E(C1858wF wFVar) {
        this.f17515K0 = wFVar;
        if (wFVar.f17349c != -9223372036854775807L) {
            this.f17519M0 = true;
        }
    }

    public final boolean F() {
        if (this.f17499B0) {
            this.f17565z0 = 1;
            if (this.f17542j0) {
                this.f17497A0 = 3;
                return false;
            }
            this.f17497A0 = 2;
            return true;
        }
        C1262iq iqVar = this.O0;
        iqVar.getClass();
        this.f17521N0 = iqVar;
        this.f17565z0 = 0;
        this.f17497A0 = 0;
        return true;
    }

    public final boolean G(long j, long j5) {
        if (j5 >= j) {
            return false;
        }
        WG wg = this.U;
        if (wg == null || !Objects.equals(wg.f12553m, "audio/opus") || j - j5 > 80000) {
            return true;
        }
        return false;
    }

    public final boolean H(int i6) {
        C1856wD wDVar = this.f17518M;
        Xr xr = this.f17552t;
        xr.f12764s = null;
        xr.f12763r = null;
        wDVar.d();
        int c02 = c0(xr, wDVar, i6 | 4);
        if (c02 == -5) {
            L(xr);
            return true;
        } else if (c02 != -4 || !wDVar.a(4)) {
            return false;
        } else {
            this.f17508G0 = true;
            R();
            return false;
        }
    }

    public final boolean I(WG wg) {
        int i6 = So.f11890a;
        if (!(this.f17532Z == null || this.f17497A0 == 3 || this.f17562y == 0)) {
            float f6 = this.f17531Y;
            wg.getClass();
            WG[] wgArr = this.f17496A;
            wgArr.getClass();
            float s6 = s(f6, wgArr);
            float f7 = this.f17536d0;
            if (f7 != s6) {
                if (s6 == -1.0f) {
                    N();
                    return false;
                } else if (f7 != -1.0f || s6 > this.f17516L) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", s6);
                    C1682sF sFVar = this.f17532Z;
                    sFVar.getClass();
                    sFVar.o(bundle);
                    this.f17536d0 = s6;
                }
            }
        }
        return true;
    }

    public abstract int J(C1712t1 t1Var, WG wg);

    public abstract C1944yD K(C1770uF uFVar, WG wg, WG wg2);

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0080, code lost:
        if (F() == false) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ae, code lost:
        if (F() == false) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c0, code lost:
        if (F() == false) goto L_0x00d7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00ea A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.C1944yD L(com.google.android.gms.internal.ads.Xr r13) {
        /*
            r12 = this;
            r0 = 1
            r12.f17511I0 = r0
            java.lang.Object r1 = r13.f12763r
            com.google.android.gms.internal.ads.WG r1 = (com.google.android.gms.internal.ads.WG) r1
            r1.getClass()
            r2 = 0
            java.lang.String r3 = r1.f12553m
            if (r3 == 0) goto L_0x00f9
            java.lang.String r4 = "video/av01"
            boolean r3 = r3.equals(r4)
            r4 = 0
            if (r3 == 0) goto L_0x002c
            java.util.List r3 = r1.f12556p
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x002c
            com.google.android.gms.internal.ads.yG r3 = new com.google.android.gms.internal.ads.yG
            r3.<init>(r1)
            r3.f17744o = r4
            com.google.android.gms.internal.ads.WG r1 = new com.google.android.gms.internal.ads.WG
            r1.<init>(r3)
        L_0x002c:
            r8 = r1
            java.lang.Object r13 = r13.f12764s
            com.google.android.gms.internal.ads.iq r13 = (com.google.android.gms.internal.ads.C1262iq) r13
            r12.O0 = r13
            r12.f17527T = r8
            boolean r13 = r12.f17555u0
            if (r13 == 0) goto L_0x003c
            r12.f17559w0 = r0
            return r4
        L_0x003c:
            com.google.android.gms.internal.ads.sF r13 = r12.f17532Z
            if (r13 != 0) goto L_0x0046
            r12.f17537e0 = r4
            r12.u()
            return r4
        L_0x0046:
            com.google.android.gms.internal.ads.uF r1 = r12.f17539g0
            r1.getClass()
            com.google.android.gms.internal.ads.WG r7 = r12.f17533a0
            r7.getClass()
            com.google.android.gms.internal.ads.iq r3 = r12.f17521N0
            com.google.android.gms.internal.ads.iq r4 = r12.O0
            if (r3 != r4) goto L_0x00eb
            if (r4 == r3) goto L_0x005a
            r3 = r0
            goto L_0x005b
        L_0x005a:
            r3 = r2
        L_0x005b:
            if (r3 == 0) goto L_0x005f
            int r4 = com.google.android.gms.internal.ads.So.f11890a
        L_0x005f:
            com.google.android.gms.internal.ads.yD r4 = r12.K(r1, r7, r8)
            int r5 = r4.f17718d
            r6 = 3
            if (r5 == 0) goto L_0x00d3
            r9 = 16
            r10 = 2
            if (r5 == r0) goto L_0x00b1
            if (r5 == r10) goto L_0x0085
            boolean r0 = r12.I(r8)
            if (r0 != 0) goto L_0x0078
        L_0x0075:
            r10 = r9
            goto L_0x00d7
        L_0x0078:
            r12.f17533a0 = r8
            if (r3 == 0) goto L_0x0083
            boolean r0 = r12.F()
            if (r0 != 0) goto L_0x0083
            goto L_0x00d7
        L_0x0083:
            r10 = r2
            goto L_0x00d7
        L_0x0085:
            boolean r11 = r12.I(r8)
            if (r11 != 0) goto L_0x008c
            goto L_0x0075
        L_0x008c:
            r12.f17561x0 = r0
            r12.f17563y0 = r0
            int r9 = r12.f17540h0
            if (r9 == r10) goto L_0x00a4
            if (r9 != r0) goto L_0x00a3
            int r9 = r8.f12560t
            int r11 = r7.f12560t
            if (r9 != r11) goto L_0x00a3
            int r9 = r8.f12561u
            int r11 = r7.f12561u
            if (r9 != r11) goto L_0x00a3
            goto L_0x00a4
        L_0x00a3:
            r0 = r2
        L_0x00a4:
            r12.k0 = r0
            r12.f17533a0 = r8
            if (r3 == 0) goto L_0x0083
            boolean r0 = r12.F()
            if (r0 != 0) goto L_0x0083
            goto L_0x00d7
        L_0x00b1:
            boolean r11 = r12.I(r8)
            if (r11 != 0) goto L_0x00b8
            goto L_0x0075
        L_0x00b8:
            r12.f17533a0 = r8
            if (r3 == 0) goto L_0x00c3
            boolean r0 = r12.F()
            if (r0 != 0) goto L_0x0083
            goto L_0x00d7
        L_0x00c3:
            boolean r3 = r12.f17499B0
            if (r3 == 0) goto L_0x0083
            r12.f17565z0 = r0
            boolean r3 = r12.f17542j0
            if (r3 == 0) goto L_0x00d0
            r12.f17497A0 = r6
            goto L_0x00d7
        L_0x00d0:
            r12.f17497A0 = r0
            goto L_0x0083
        L_0x00d3:
            r12.N()
            goto L_0x0083
        L_0x00d7:
            if (r5 == 0) goto L_0x00ea
            com.google.android.gms.internal.ads.sF r0 = r12.f17532Z
            if (r0 != r13) goto L_0x00e1
            int r13 = r12.f17497A0
            if (r13 != r6) goto L_0x00ea
        L_0x00e1:
            com.google.android.gms.internal.ads.yD r5 = new com.google.android.gms.internal.ads.yD
            r9 = 0
            java.lang.String r6 = r1.f16909a
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L_0x00ea:
            return r4
        L_0x00eb:
            r12.N()
            com.google.android.gms.internal.ads.yD r5 = new com.google.android.gms.internal.ads.yD
            r10 = 128(0x80, float:1.794E-43)
            java.lang.String r6 = r1.f16909a
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L_0x00f9:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Sample MIME type is null."
            r13.<init>(r0)
            r0 = 4005(0xfa5, float:5.612E-42)
            com.google.android.gms.internal.ads.DD r13 = r12.d0(r13, r1, r2, r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1902xF.L(com.google.android.gms.internal.ads.Xr):com.google.android.gms.internal.ads.yD");
    }

    public final void M() {
        this.f17559w0 = false;
        this.f17523P.d();
        this.f17522O.d();
        this.f17557v0 = false;
        this.f17555u0 = false;
        C0966c1 c1Var = this.f17526S;
        c1Var.getClass();
        c1Var.f13617t = C1120ff.f14163a;
        c1Var.f13616s = 0;
        c1Var.f13615r = 2;
    }

    public final void N() {
        if (this.f17499B0) {
            this.f17565z0 = 1;
            this.f17497A0 = 3;
            return;
        }
        x();
        u();
    }

    public abstract C0153n O(C1770uF uFVar, WG wg, float f6);

    public abstract ArrayList P(C1712t1 t1Var, WG wg);

    public final void Q() {
        try {
            C1682sF sFVar = this.f17532Z;
            C7.I(sFVar);
            sFVar.i();
        } finally {
            y();
        }
    }

    public final void R() {
        int i6 = this.f17497A0;
        if (i6 == 1) {
            Q();
        } else if (i6 == 2) {
            Q();
            C1262iq iqVar = this.O0;
            iqVar.getClass();
            this.f17521N0 = iqVar;
            this.f17565z0 = 0;
            this.f17497A0 = 0;
        } else if (i6 != 3) {
            this.f17510H0 = true;
            Y();
        } else {
            x();
            u();
        }
    }

    public abstract void S(C1856wD wDVar);

    public abstract void T(Exception exc);

    public abstract void U(long j, long j5, String str);

    public abstract void V(String str);

    public abstract void W(WG wg, MediaFormat mediaFormat);

    public abstract void X();

    public abstract void Y();

    public abstract boolean Z(long j, long j5, C1682sF sFVar, ByteBuffer byteBuffer, int i6, int i7, int i8, long j6, boolean z3, boolean z6, WG wg);

    public boolean a0(WG wg) {
        return false;
    }

    public final int c0(Xr xr, C1856wD wDVar, int i6) {
        C1639rG rGVar = this.f17564z;
        rGVar.getClass();
        int a6 = rGVar.a(xr, wDVar, i6);
        if (a6 != -4) {
            if (a6 == -5) {
                WG wg = (WG) xr.f12763r;
                wg.getClass();
                long j = wg.f12558r;
                if (j != Long.MAX_VALUE) {
                    C1947yG yGVar = new C1947yG(wg);
                    yGVar.f17746q = j + this.f17498B;
                    xr.f12763r = new WG(yGVar);
                    return -5;
                }
            }
            return a6;
        } else if (wDVar.a(4)) {
            this.f17502D = Long.MIN_VALUE;
            if (this.E) {
                return -4;
            }
            return -3;
        } else {
            long j5 = wDVar.f17343g + this.f17498B;
            wDVar.f17343g = j5;
            this.f17502D = Math.max(this.f17502D, j5);
            return a6;
        }
    }

    public abstract void d();

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.DD d0(java.lang.Exception r12, com.google.android.gms.internal.ads.WG r13, boolean r14, int r15) {
        /*
            r11 = this;
            r0 = 4
            if (r13 == 0) goto L_0x001a
            boolean r1 = r11.f17505F
            if (r1 != 0) goto L_0x001a
            r1 = 1
            r11.f17505F = r1
            r1 = 0
            int r2 = r11.r(r13)     // Catch:{ DD -> 0x0018, all -> 0x0014 }
            r2 = r2 & 7
            r11.f17505F = r1
            goto L_0x001b
        L_0x0014:
            r0 = move-exception
            r11.f17505F = r1
            throw r0
        L_0x0018:
            r11.f17505F = r1
        L_0x001a:
            r2 = r0
        L_0x001b:
            java.lang.String r5 = r11.n()
            int r6 = r11.f17556v
            com.google.android.gms.internal.ads.WF r9 = r11.f17509H
            com.google.android.gms.internal.ads.DD r1 = new com.google.android.gms.internal.ads.DD
            if (r13 != 0) goto L_0x0029
            r8 = r0
            goto L_0x002a
        L_0x0029:
            r8 = r2
        L_0x002a:
            r2 = 1
            r3 = r12
            r7 = r13
            r10 = r14
            r4 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1902xF.d0(java.lang.Exception, com.google.android.gms.internal.ads.WG, boolean, int):com.google.android.gms.internal.ads.DD");
    }

    public abstract void e();

    public final An e0() {
        An an = this.f17560x;
        an.getClass();
        return an;
    }

    public abstract void f();

    public ZD f0() {
        return null;
    }

    public abstract void g();

    public final void g0() {
        this.f17554u.getClass();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0034, code lost:
        if (r4 >= r0) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(com.google.android.gms.internal.ads.WG[] r13, long r14, long r16, com.google.android.gms.internal.ads.WF r18) {
        /*
            r12 = this;
            com.google.android.gms.internal.ads.wF r13 = r12.f17515K0
            long r0 = r13.f17349c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x001e
            com.google.android.gms.internal.ads.wF r4 = new com.google.android.gms.internal.ads.wF
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.E(r4)
            return
        L_0x001e:
            java.util.ArrayDeque r13 = r12.f17525R
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L_0x0052
            long r0 = r12.f17504E0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0036
            long r4 = r12.f17517L0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x0052
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0052
        L_0x0036:
            com.google.android.gms.internal.ads.wF r5 = new com.google.android.gms.internal.ads.wF
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.E(r5)
            com.google.android.gms.internal.ads.wF r13 = r12.f17515K0
            long r13 = r13.f17349c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x0051
            r12.X()
        L_0x0051:
            return
        L_0x0052:
            com.google.android.gms.internal.ads.wF r5 = new com.google.android.gms.internal.ads.wF
            long r6 = r12.f17504E0
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1902xF.h(com.google.android.gms.internal.ads.WG[], long, long, com.google.android.gms.internal.ads.WF):void");
    }

    public final void h0() {
        synchronized (this.f17548r) {
            this.I = null;
        }
    }

    public void j0() {
        this.f17527T = null;
        E(C1858wF.f17346e);
        this.f17525R.clear();
        A();
    }

    public final void k(WG[] wgArr, C1639rG rGVar, long j, long j5, WF wf) {
        C7.k0(!this.E);
        this.f17564z = rGVar;
        this.f17509H = wf;
        if (this.f17502D == Long.MIN_VALUE) {
            this.f17502D = j;
        }
        this.f17496A = wgArr;
        this.f17498B = j5;
        h(wgArr, j, j5, wf);
    }

    public abstract void k0(boolean z3, boolean z6);

    public void l(float f6, float f7) {
        this.f17530X = f6;
        this.f17531Y = f7;
        I(this.f17533a0);
    }

    public void l0(long j, boolean z3) {
        this.f17508G0 = false;
        this.f17510H0 = false;
        if (this.f17555u0) {
            this.f17523P.d();
            this.f17522O.d();
            this.f17557v0 = false;
            C0966c1 c1Var = this.f17526S;
            c1Var.getClass();
            c1Var.f13617t = C1120ff.f14163a;
            c1Var.f13616s = 0;
            c1Var.f13615r = 2;
        } else if (A()) {
            u();
        }
        g gVar = this.f17515K0.f17350d;
        if (gVar.e() > 0) {
            this.f17511I0 = true;
        }
        synchronized (gVar) {
            gVar.f6453b = 0;
            gVar.f6454c = 0;
            Arrays.fill((Object[]) gVar.f6456e, (Object) null);
        }
        this.f17525R.clear();
    }

    public final boolean m() {
        if (this.f17502D == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public abstract String n();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v20, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v23, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v38, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v24, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v26, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v44, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v46, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v49, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v54, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v30, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v57, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v59, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v42, resolved type: com.google.android.gms.internal.ads.wD} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v66, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v68, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v69, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v70, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v71, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v72, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v73, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v74, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v75, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v76, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v77, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v78, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v79, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v80, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v81, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v82, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v83, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v84, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v85, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v86, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v44, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v27, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v46, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v48, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v51, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v87, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v88, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v89, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v90, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v91, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v92, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v93, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v52, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v53, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v54, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v55, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v57, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v36, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v60, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v61, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v64, resolved type: com.google.android.gms.internal.ads.wD} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v38, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v96, resolved type: com.google.android.gms.internal.ads.sF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v69, resolved type: com.google.android.gms.internal.ads.wD} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v70, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v71, resolved type: com.google.android.gms.internal.ads.wD} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v72, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v101, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v102, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v103, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v104, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v105, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v106, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v107, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v108, resolved type: long} */
    /* JADX WARNING: type inference failed for: r4v1 */
    /* JADX WARNING: type inference failed for: r4v5 */
    /* JADX WARNING: type inference failed for: r12v1 */
    /* JADX WARNING: type inference failed for: r12v2 */
    /* JADX WARNING: type inference failed for: r14v1, types: [java.lang.Throwable, java.lang.Object, java.nio.ByteBuffer] */
    /* JADX WARNING: type inference failed for: r4v26 */
    /* JADX WARNING: type inference failed for: r4v34 */
    /* JADX WARNING: type inference failed for: r4v35 */
    /* JADX WARNING: type inference failed for: r14v2 */
    /* JADX WARNING: type inference failed for: r12v13 */
    /* JADX WARNING: type inference failed for: r14v5 */
    /* JADX WARNING: type inference failed for: r14v6 */
    /* JADX WARNING: type inference failed for: r14v7 */
    /* JADX WARNING: type inference failed for: r14v8 */
    /* JADX WARNING: type inference failed for: r2v36, types: [java.lang.Throwable, android.media.MediaFormat, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v37 */
    /* JADX WARNING: type inference failed for: r2v40, types: [java.lang.Throwable] */
    /* JADX WARNING: type inference failed for: r2v43 */
    /* JADX WARNING: type inference failed for: r11v45 */
    /* JADX WARNING: type inference failed for: r4v94 */
    /* JADX WARNING: type inference failed for: r11v68 */
    /* JADX WARNING: type inference failed for: r14v12 */
    /* JADX WARNING: type inference failed for: r4v98 */
    /* JADX WARNING: type inference failed for: r4v100 */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0013, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01f4, code lost:
        r1.f17557v0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0229, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x022a, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x0336, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0337, code lost:
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x0344, code lost:
        if (r1.U != null) goto L_0x0346;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x0411, code lost:
        if (r1.f17544m0 != false) goto L_0x0428;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x0413, code lost:
        r1.f17501C0 = true;
        r4.q(r1.f17546p0, 0, 0, 4);
        r1.f17546p0 = r3;
        r15.f17341e = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x0423, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x0426, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0428, code lost:
        r1.f17565z0 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0460, code lost:
        r0 = e;
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0468, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0469, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0083, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0084, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:324:0x04b7, code lost:
        if (m() == false) goto L_0x04bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x04b9, code lost:
        r1.f17506F0 = r1.f17504E0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:?, code lost:
        r1.f17506F0 = r1.f17504E0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:338:0x04ec, code lost:
        if (r1.f17563y0 != 2) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:339:0x04ee, code lost:
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:340:?, code lost:
        r15.d();
        r1.f17563y0 = 1;
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:?, code lost:
        r1.f17508G0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:343:0x04f7, code lost:
        if (r1.f17499B0 != false) goto L_0x04fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:344:0x04f9, code lost:
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:345:?, code lost:
        R();
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:348:0x04ff, code lost:
        if (r1.f17544m0 != false) goto L_0x04bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:349:0x0501, code lost:
        r1.f17501C0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0089, code lost:
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:351:0x0505, code lost:
        r12 = r12;
        r11 = r11;
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:353:0x0507, code lost:
        r12 = true;
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:354:0x0512, code lost:
        r11 = r11;
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:355:?, code lost:
        r8.q(r1.f17546p0, 0, 0, 4);
        r1.f17546p0 = r3;
        r15.f17341e = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:358:0x0524, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x0525, code lost:
        r12 = r12;
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:360:0x0526, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:361:0x0527, code lost:
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:362:0x0528, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:363:0x0529, code lost:
        r12 = true;
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:364:0x052d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:365:0x052e, code lost:
        r11 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0097, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:424:0x05fd, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:425:0x05fe, code lost:
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        r1.f17510H0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:450:0x066d, code lost:
        r3 = r0.getStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:458:0x0690, code lost:
        r2 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:459:0x0692, code lost:
        r2 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:461:0x0695, code lost:
        x();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:464:0x06a4, code lost:
        r3 = 4006;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:465:0x06a7, code lost:
        r3 = 4003;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:468:0x06b0, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00b1, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00b2, code lost:
        r4 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00b4, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00b5, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        r0 = e;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:52:0x00aa, B:193:0x02e0] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:52:0x00aa, B:421:0x05ea] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01a2 A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01ce A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01d8 A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01d9 A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x01f0 A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }, LOOP:1: B:70:0x00eb->B:123:0x01f0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x03b6 A[Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }] */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x03cc A[Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }, LOOP:2: B:142:0x0247->B:258:0x03cc, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x0468 A[Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }, ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r5 
      PHI: (r5v28 boolean) = (r5v9 boolean), (r5v9 boolean), (r5v9 boolean), (r5v9 boolean), (r5v9 boolean), (r5v32 boolean), (r5v32 boolean) binds: [B:344:0x04f9, B:345:?, B:339:0x04ee, B:340:?, B:322:0x04b3, B:287:0x0433, B:292:0x044a] A[DONT_GENERATE, DONT_INLINE], Splitter:B:287:0x0433] */
    /* JADX WARNING: Removed duplicated region for block: B:360:0x0526 A[Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }, ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r11 
      PHI: (r11v13 com.google.android.gms.internal.ads.wD) = (r11v46 com.google.android.gms.internal.ads.wD), (r11v48 com.google.android.gms.internal.ads.wD), (r11v52 com.google.android.gms.internal.ads.wD), (r11v53 com.google.android.gms.internal.ads.wD), (r11v54 com.google.android.gms.internal.ads.wD), (r11v55 com.google.android.gms.internal.ads.wD), (r11v57 com.google.android.gms.internal.ads.wD), (r11v66 com.google.android.gms.internal.ads.wD) binds: [B:336:0x04e6, B:351:0x0505, B:385:0x0564, B:386:?, B:389:0x056c, B:383:0x0561, B:384:?, B:354:0x0512] A[DONT_GENERATE, DONT_INLINE], Splitter:B:354:0x0512] */
    /* JADX WARNING: Removed duplicated region for block: B:413:0x05bc A[Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }] */
    /* JADX WARNING: Removed duplicated region for block: B:416:0x05c7 A[Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }] */
    /* JADX WARNING: Removed duplicated region for block: B:417:0x05d5 A[Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }] */
    /* JADX WARNING: Removed duplicated region for block: B:438:0x0633 A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }, LOOP:3: B:260:0x03df->B:438:0x0633, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:450:0x066d  */
    /* JADX WARNING: Removed duplicated region for block: B:458:0x0690  */
    /* JADX WARNING: Removed duplicated region for block: B:459:0x0692  */
    /* JADX WARNING: Removed duplicated region for block: B:461:0x0695  */
    /* JADX WARNING: Removed duplicated region for block: B:464:0x06a4  */
    /* JADX WARNING: Removed duplicated region for block: B:465:0x06a7  */
    /* JADX WARNING: Removed duplicated region for block: B:476:0x0097 A[EDGE_INSN: B:476:0x0097->B:41:0x0097 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:482:0x01ef A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:492:0x03cb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:494:0x063f A[EDGE_INSN: B:494:0x063f->B:441:0x063f ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00b1 A[Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }, ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), PHI: r4 
      PHI: (r4v44 boolean) = (r4v22 boolean), (r4v59 boolean), (r4v66 boolean), (r4v68 boolean), (r4v69 boolean), (r4v70 boolean), (r4v71 boolean), (r4v72 boolean), (r4v73 boolean), (r4v74 boolean), (r4v75 boolean), (r4v77 boolean), (r4v79 boolean), (r4v81 boolean), (r4v83 boolean), (r4v85 boolean), (r4v87 boolean), (r4v101 boolean), (r4v104 boolean), (r4v106 boolean) binds: [B:421:0x05ea, B:52:0x00aa, B:150:0x025c, B:181:0x02c8, B:182:?, B:186:0x02d2, B:187:?, B:193:0x02e0, B:194:?, B:198:0x02f9, B:196:0x02ea, B:197:?, B:189:0x02d6, B:184:0x02cc, B:185:?, B:155:0x0265, B:318:0x04ac, B:19:0x0035, B:38:0x0093, B:91:0x014a] A[DONT_GENERATE, DONT_INLINE], Splitter:B:52:0x00aa] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x014a A[SYNTHETIC, Splitter:B:91:0x014a] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0012 A[Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }, EDGE_INSN: B:43:?->B:9:0x0012 ?: BREAK  , ExcHandler: CryptoException (e android.media.MediaCodec$CryptoException), Splitter:B:1:0x0005] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:193:0x02e0=Splitter:B:193:0x02e0, B:38:0x0093=Splitter:B:38:0x0093, B:198:0x02f9=Splitter:B:198:0x02f9} */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:38:0x0093=Splitter:B:38:0x0093, B:403:0x0596=Splitter:B:403:0x0596} */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(long r35, long r37) {
        /*
            r34 = this;
            r1 = r34
            com.google.android.gms.internal.ads.qF r0 = r1.f17523P
            r3 = 1
            boolean r4 = r1.f17510H0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            if (r4 == 0) goto L_0x0016
            r1.Y()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            return
        L_0x000d:
            r0 = move-exception
            r5 = r3
        L_0x000f:
            r4 = 0
            goto L_0x0668
        L_0x0012:
            r0 = move-exception
            r4 = 0
            goto L_0x06b1
        L_0x0016:
            com.google.android.gms.internal.ads.WG r4 = r1.f17527T     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            r5 = 2
            if (r4 != 0) goto L_0x0021
            boolean r4 = r1.H(r5)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            if (r4 == 0) goto L_0x0667
        L_0x0021:
            r1.u()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            boolean r4 = r1.f17555u0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            com.google.android.gms.internal.ads.wD r6 = r1.f17520N
            r7 = 268435456(0x10000000, float:2.5243549E-29)
            r8 = 536870912(0x20000000, float:1.0842022E-19)
            com.google.android.gms.internal.ads.Xr r9 = r1.f17552t
            r10 = 4
            r11 = 0
            r12 = -5
            if (r4 == 0) goto L_0x022d
            java.lang.String r4 = "bypassRender"
            android.os.Trace.beginSection(r4)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
        L_0x0038:
            boolean r4 = r1.f17510H0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
            r4 = r4 ^ r3
            com.google.android.gms.internal.ads.C7.k0(r4)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
            boolean r4 = r0.k()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
            if (r4 == 0) goto L_0x008e
            r4 = r7
            java.nio.ByteBuffer r7 = r0.f17341e     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r5 = r8
            int r8 = r1.f17547q0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            int r13 = r0.i()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r14 = r11
            r15 = r12
            long r11 = r0.f17343g     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            long r2 = r1.f17500C     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            long r4 = r0.j     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            boolean r2 = r1.G(r2, r4)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r3 = r14
            boolean r14 = r0.a(r10)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r4 = r15
            com.google.android.gms.internal.ads.WG r15 = r1.U     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r15 == 0) goto L_0x008c
            r5 = r6
            r6 = 0
            r20 = r9
            r9 = 0
            r23 = r5
            r10 = r13
            r26 = r20
            r4 = r37
            r13 = r2
            r2 = r35
            boolean r6 = r1.Z(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r6 == 0) goto L_0x0088
            long r2 = r0.j     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r1.v(r2)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r0.d()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r2 = 0
            goto L_0x0093
        L_0x0083:
            r0 = move-exception
            r4 = 0
        L_0x0085:
            r5 = 1
            goto L_0x0668
        L_0x0088:
            r3 = 1
        L_0x0089:
            r4 = 0
            goto L_0x0223
        L_0x008c:
            r2 = r3
            throw r2     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
        L_0x008e:
            r23 = r6
            r26 = r9
            r2 = r11
        L_0x0093:
            boolean r3 = r1.f17508G0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0229 }
            if (r3 == 0) goto L_0x009b
            r3 = 1
            r1.f17510H0 = r3     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x000d }
            goto L_0x0089
        L_0x009b:
            r3 = 1
            boolean r4 = r1.f17557v0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
            com.google.android.gms.internal.ads.wD r5 = r1.f17522O
            if (r4 == 0) goto L_0x00b7
            boolean r4 = r0.j(r5)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
            com.google.android.gms.internal.ads.C7.k0(r4)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x00b4 }
            r4 = 0
            r1.f17557v0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x00b8
        L_0x00ad:
            r0 = move-exception
        L_0x00ae:
            r5 = r3
            goto L_0x0668
        L_0x00b1:
            r0 = move-exception
            goto L_0x06b1
        L_0x00b4:
            r0 = move-exception
        L_0x00b5:
            r4 = 0
            goto L_0x00ae
        L_0x00b7:
            r4 = 0
        L_0x00b8:
            boolean r6 = r1.f17559w0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r6 == 0) goto L_0x00dc
            boolean r6 = r0.k()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r6 != 0) goto L_0x00cf
            r1.M()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.f17559w0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.u()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r6 = r1.f17555u0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r6 == 0) goto L_0x0223
            goto L_0x00dc
        L_0x00cf:
            r11 = r2
            r6 = r23
            r9 = r26
            r7 = 268435456(0x10000000, float:2.5243549E-29)
            r8 = 536870912(0x20000000, float:1.0842022E-19)
            r10 = 4
            r12 = -5
            goto L_0x0038
        L_0x00dc:
            boolean r6 = r1.f17508G0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r6 = r6 ^ r3
            com.google.android.gms.internal.ads.C7.k0(r6)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r6 = r26
            r6.f12764s = r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r6.f12763r = r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r5.d()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x00eb:
            r5.d()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r7 = r1.c0(r6, r5, r4)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r8 = -5
            if (r7 == r8) goto L_0x01f7
            r9 = -4
            if (r7 == r9) goto L_0x010c
            boolean r5 = r1.m()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r5 == 0) goto L_0x0102
            long r9 = r1.f17504E0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.f17506F0 = r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x0102:
            r11 = r23
            r9 = 268435456(0x10000000, float:2.5243549E-29)
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            r27 = 4
            goto L_0x0202
        L_0x010c:
            r7 = 4
            boolean r9 = r5.a(r7)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r9 == 0) goto L_0x0123
            r1.f17508G0 = r3     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r9 = r1.f17504E0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.f17506F0 = r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r27 = r7
            r11 = r23
            r9 = 268435456(0x10000000, float:2.5243549E-29)
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0202
        L_0x0123:
            long r9 = r1.f17504E0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r11 = r5.f17343g     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r9 = java.lang.Math.max(r9, r11)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.f17504E0 = r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r11 = r1.m()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r11 != 0) goto L_0x013e
            r11 = r23
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            boolean r13 = r11.a(r12)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r13 == 0) goto L_0x0144
            goto L_0x0142
        L_0x013e:
            r11 = r23
            r12 = 536870912(0x20000000, float:1.0842022E-19)
        L_0x0142:
            r1.f17506F0 = r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x0144:
            boolean r9 = r1.f17511I0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.lang.String r10 = "audio/opus"
            if (r9 == 0) goto L_0x0193
            com.google.android.gms.internal.ads.WG r9 = r1.f17527T     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r9 == 0) goto L_0x0192
            r1.U = r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.lang.String r9 = r9.f12553m     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r9 = java.util.Objects.equals(r9, r10)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r9 == 0) goto L_0x018a
            com.google.android.gms.internal.ads.WG r9 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.util.List r9 = r9.f12556p     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r9 = r9.isEmpty()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r9 != 0) goto L_0x018a
            com.google.android.gms.internal.ads.WG r9 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.util.List r9 = r9.f12556p     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.lang.Object r9 = r9.get(r4)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            byte[] r9 = (byte[]) r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r13 = 11
            byte r13 = r9[r13]     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r13 = r13 & 255(0xff, float:3.57E-43)
            r14 = 10
            byte r9 = r9[r14]     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 8
            r9 = r9 | r13
            com.google.android.gms.internal.ads.WG r13 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            com.google.android.gms.internal.ads.yG r13 = r13.a()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r13.b(r9)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            com.google.android.gms.internal.ads.WG r9 = r13.e()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.U = r9     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x018a:
            com.google.android.gms.internal.ads.WG r9 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.W(r9, r2)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.f17511I0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x0193
        L_0x0192:
            throw r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x0193:
            r5.f()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            com.google.android.gms.internal.ads.WG r9 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r9 == 0) goto L_0x01ce
            java.lang.String r9 = r9.f12553m     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r9 = java.util.Objects.equals(r9, r10)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r9 == 0) goto L_0x01ce
            r9 = 268435456(0x10000000, float:2.5243549E-29)
            boolean r10 = r5.a(r9)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r10 == 0) goto L_0x01b1
            com.google.android.gms.internal.ads.WG r10 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r5.f17339c = r10     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.S(r5)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x01b1:
            long r13 = r1.f17500C     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r27 = r7
            long r7 = r5.f17343g     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r13 = r13 - r7
            r7 = 80000(0x13880, double:3.95253E-319)
            int r7 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x01c1
            r7 = r3
            goto L_0x01c2
        L_0x01c1:
            r7 = r4
        L_0x01c2:
            if (r7 == 0) goto L_0x01d2
            com.google.android.gms.internal.ads.c1 r7 = r1.f17526S     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            com.google.android.gms.internal.ads.WG r8 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.util.List r8 = r8.f12556p     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r7.c(r5, r8)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x01d2
        L_0x01ce:
            r27 = r7
            r9 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x01d2:
            boolean r7 = r0.k()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r7 != 0) goto L_0x01d9
            goto L_0x01e9
        L_0x01d9:
            long r7 = r1.f17500C     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r13 = r0.j     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r10 = r1.G(r7, r13)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r13 = r5.f17343g     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            boolean r7 = r1.G(r7, r13)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r10 != r7) goto L_0x01f4
        L_0x01e9:
            boolean r7 = r0.j(r5)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r7 != 0) goto L_0x01f0
            goto L_0x01f4
        L_0x01f0:
            r23 = r11
            goto L_0x00eb
        L_0x01f4:
            r1.f17557v0 = r3     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x0202
        L_0x01f7:
            r11 = r23
            r9 = 268435456(0x10000000, float:2.5243549E-29)
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            r27 = 4
            r1.L(r6)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x0202:
            boolean r5 = r0.k()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r5 == 0) goto L_0x020b
            r0.f()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x020b:
            boolean r5 = r0.k()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r5 != 0) goto L_0x0219
            boolean r5 = r1.f17508G0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r5 != 0) goto L_0x0219
            boolean r5 = r1.f17559w0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r5 == 0) goto L_0x0223
        L_0x0219:
            r7 = r9
            r8 = r12
            r10 = r27
            r12 = -5
            r9 = r6
            r6 = r11
            r11 = r2
            goto L_0x0038
        L_0x0223:
            android.os.Trace.endSection()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r5 = r3
            goto L_0x0662
        L_0x0229:
            r0 = move-exception
            r3 = 1
            goto L_0x00b5
        L_0x022d:
            r12 = r8
            r27 = r10
            r2 = r11
            r4 = 0
            r11 = r6
            r6 = r9
            r9 = r7
            com.google.android.gms.internal.ads.sF r0 = r1.f17532Z     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r0 == 0) goto L_0x064a
            r1.e0()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r16 = android.os.SystemClock.elapsedRealtime()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.lang.String r0 = "drainAndFeed"
            android.os.Trace.beginSection(r0)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r20 = r6
        L_0x0247:
            com.google.android.gms.internal.ads.sF r6 = r1.f17532Z     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r6 == 0) goto L_0x0647
            int r0 = r1.f17547q0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r0 < 0) goto L_0x0251
            r0 = r3
            goto L_0x0252
        L_0x0251:
            r0 = r4
        L_0x0252:
            r18 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = -1
            android.media.MediaCodec$BufferInfo r8 = r1.f17524Q
            if (r0 != 0) goto L_0x0356
            int r0 = r6.g(r8)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r0 >= 0) goto L_0x02c8
            r6 = -2
            if (r0 != r6) goto L_0x0297
            r1.f17503D0 = r3     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            com.google.android.gms.internal.ads.sF r0 = r1.f17532Z     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r0 == 0) goto L_0x0296
            android.media.MediaFormat r0 = r0.j()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r6 = r1.f17540h0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r6 == 0) goto L_0x0291
            java.lang.String r6 = "width"
            int r6 = r0.getInteger(r6)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r8 = 32
            if (r6 != r8) goto L_0x0291
            java.lang.String r6 = "height"
            int r6 = r0.getInteger(r6)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r6 != r8) goto L_0x0291
            r1.f17543l0 = r3     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x0287:
            r14 = r2
            r3 = r7
            r31 = r11
            r32 = r20
            r7 = r27
            goto L_0x03b0
        L_0x0291:
            r1.f17534b0 = r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r1.f17535c0 = r3     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x0287
        L_0x0296:
            throw r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x0297:
            boolean r0 = r1.f17544m0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r0 == 0) goto L_0x02a6
            boolean r0 = r1.f17508G0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r0 != 0) goto L_0x02a3
            int r0 = r1.f17565z0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            if (r0 != r5) goto L_0x02a6
        L_0x02a3:
            r1.R()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x02a6:
            long r13 = r1.n0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r0 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x02be
            r21 = 100
            long r13 = r13 + r21
            r1.e0()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            long r21 = java.lang.System.currentTimeMillis()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r0 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r0 >= 0) goto L_0x02be
            r1.R()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x02be:
            r14 = r2
            r3 = r7
            r31 = r11
            r32 = r20
            r7 = r27
            goto L_0x03df
        L_0x02c8:
            boolean r10 = r1.f17543l0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r10 == 0) goto L_0x02d2
            r1.f17543l0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r6.h(r0)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x0287
        L_0x02d2:
            int r10 = r8.size     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r10 != 0) goto L_0x02e0
            int r10 = r8.flags     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r10 = r10 & 4
            if (r10 == 0) goto L_0x02e0
            r1.R()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            goto L_0x02be
        L_0x02e0:
            r1.f17547q0 = r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            java.nio.ByteBuffer r0 = r6.w(r0)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r1.f17549r0 = r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r0 == 0) goto L_0x02f9
            int r10 = r8.offset     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            r0.position(r10)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            java.nio.ByteBuffer r0 = r1.f17549r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r10 = r8.offset     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r13 = r8.size     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
            int r10 = r10 + r13
            r0.limit(r10)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x00ad }
        L_0x02f9:
            long r13 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r28 = r2
            long r2 = r1.f17500C     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0305
            r2 = 1
            goto L_0x0306
        L_0x0305:
            r2 = r4
        L_0x0306:
            r1.f17551s0 = r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            long r2 = r1.f17506F0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x0314
            int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r0 > 0) goto L_0x0314
            r2 = 1
            goto L_0x0315
        L_0x0314:
            r2 = r4
        L_0x0315:
            r1.f17553t0 = r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            com.google.android.gms.internal.ads.wF r0 = r1.f17515K0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            W3.g r0 = r0.f17350d     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            java.lang.Object r0 = r0.h(r13)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            com.google.android.gms.internal.ads.WG r0 = (com.google.android.gms.internal.ads.WG) r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r0 != 0) goto L_0x0339
            boolean r2 = r1.f17519M0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r2 == 0) goto L_0x0339
            android.media.MediaFormat r2 = r1.f17534b0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r2 == 0) goto L_0x0339
            com.google.android.gms.internal.ads.wF r0 = r1.f17515K0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            W3.g r0 = r0.f17350d     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            java.lang.Object r0 = r0.g()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            com.google.android.gms.internal.ads.WG r0 = (com.google.android.gms.internal.ads.WG) r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            goto L_0x0339
        L_0x0336:
            r0 = move-exception
            goto L_0x0085
        L_0x0339:
            if (r0 == 0) goto L_0x033e
            r1.U = r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            goto L_0x0346
        L_0x033e:
            boolean r0 = r1.f17535c0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r0 == 0) goto L_0x0353
            com.google.android.gms.internal.ads.WG r0 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r0 == 0) goto L_0x0353
        L_0x0346:
            com.google.android.gms.internal.ads.WG r0 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r0 == 0) goto L_0x0355
            android.media.MediaFormat r2 = r1.f17534b0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r1.W(r0, r2)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r1.f17535c0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r1.f17519M0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
        L_0x0353:
            r2 = r7
            goto L_0x0359
        L_0x0355:
            throw r28     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
        L_0x0356:
            r28 = r2
            goto L_0x0353
        L_0x0359:
            java.nio.ByteBuffer r7 = r1.f17549r0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            int r0 = r1.f17547q0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r24 = r9
            int r9 = r8.flags     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r23 = r11
            r25 = r12
            long r11 = r8.presentationTimeUs     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            boolean r13 = r1.f17551s0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            boolean r14 = r1.f17553t0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            r29 = -5
            com.google.android.gms.internal.ads.WG r15 = r1.U     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x0336 }
            if (r15 == 0) goto L_0x0643
            r10 = 1
            r2 = r8
            r8 = r0
            r0 = r2
            r2 = r35
            r4 = r37
            r32 = r20
            r31 = r23
            boolean r6 = r1.Z(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r6 == 0) goto L_0x03dc
            long r2 = r0.presentationTimeUs     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r1.v(r2)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            int r0 = r0.flags     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r7 = 4
            r0 = r0 & r7
            if (r0 == 0) goto L_0x0390
            r2 = 1
            goto L_0x0391
        L_0x0390:
            r2 = 0
        L_0x0391:
            if (r2 != 0) goto L_0x03a4
            boolean r0 = r1.f17501C0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 == 0) goto L_0x03a4
            boolean r0 = r1.f17553t0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 == 0) goto L_0x03a4
            r1.e0()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r1.n0 = r3     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
        L_0x03a4:
            r3 = -1
            r1.f17547q0 = r3     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r14 = 0
            r1.f17549r0 = r14     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r2 == 0) goto L_0x03b0
            r1.R()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            goto L_0x03df
        L_0x03b0:
            long r4 = r1.f17529W     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            int r0 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x03c8
            com.google.android.gms.internal.ads.An r0 = r1.f17560x     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r0.getClass()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            long r8 = r8 - r16
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x03c6
            goto L_0x03c8
        L_0x03c6:
            r2 = 0
            goto L_0x03c9
        L_0x03c8:
            r2 = 1
        L_0x03c9:
            if (r2 != 0) goto L_0x03cc
            goto L_0x03df
        L_0x03cc:
            r27 = r7
            r2 = r14
            r11 = r31
            r20 = r32
            r3 = 1
            r4 = 0
            r5 = 2
            r9 = 268435456(0x10000000, float:2.5243549E-29)
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0247
        L_0x03dc:
            r3 = -1
            r7 = 4
            r14 = 0
        L_0x03df:
            com.google.android.gms.internal.ads.sF r4 = r1.f17532Z     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r4 == 0) goto L_0x03ec
            int r0 = r1.f17565z0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r2 = 2
            if (r0 == r2) goto L_0x03ec
            boolean r0 = r1.f17508G0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 == 0) goto L_0x03f0
        L_0x03ec:
            r4 = 0
            r5 = 1
            goto L_0x063f
        L_0x03f0:
            int r0 = r1.f17546p0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 >= 0) goto L_0x0408
            int r0 = r4.a()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r1.f17546p0 = r0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 < 0) goto L_0x03ec
            java.nio.ByteBuffer r0 = r4.e(r0)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r15 = r31
            r15.f17341e = r0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r15.d()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            goto L_0x040a
        L_0x0408:
            r15 = r31
        L_0x040a:
            int r0 = r1.f17565z0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r10 = 1
            if (r0 != r10) goto L_0x042e
            boolean r0 = r1.f17544m0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            if (r0 != 0) goto L_0x0428
            r1.f17501C0 = r10     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            int r5 = r1.f17546p0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            r9 = 4
            r6 = 0
            r7 = 0
            r4.q(r5, r6, r7, r9)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            r1.f17546p0 = r3     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            r15.f17341e = r14     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            goto L_0x0428
        L_0x0423:
            r5 = r10
            goto L_0x000f
        L_0x0426:
            r0 = move-exception
            goto L_0x0423
        L_0x0428:
            r1.f17565z0 = r2     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            r5 = r10
            r4 = 0
            goto L_0x063f
        L_0x042e:
            boolean r0 = r1.k0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0426 }
            if (r0 == 0) goto L_0x0471
            r5 = 0
            r1.k0 = r5     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x046c }
            java.nio.ByteBuffer r0 = r15.f17341e     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x046c }
            if (r0 == 0) goto L_0x046f
            byte[] r6 = f17495P0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x046c }
            r0.put(r6)     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x046c }
            int r9 = r1.f17546p0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x046c }
            r13 = 0
            r22 = r10
            r10 = 38
            r11 = 0
            r8 = r4
            r4 = r22
            r8.q(r9, r10, r11, r13)     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r1.f17546p0 = r3     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r15.f17341e = r14     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r1.f17499B0 = r4     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r6 = r5
            r5 = r4
            r4 = r6
            r6 = r32
            r24 = 268435456(0x10000000, float:2.5243549E-29)
            r25 = 536870912(0x20000000, float:1.0842022E-19)
            r29 = -5
            goto L_0x0618
        L_0x0460:
            r0 = move-exception
        L_0x0461:
            r33 = r5
            r5 = r4
            r4 = r33
            goto L_0x0668
        L_0x0468:
            r0 = move-exception
            r4 = r5
            goto L_0x06b1
        L_0x046c:
            r0 = move-exception
            r4 = r10
            goto L_0x0461
        L_0x046f:
            r4 = r10
            throw r14     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
        L_0x0471:
            r8 = r4
            r4 = r10
            r5 = 0
            int r0 = r1.f17563y0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r0 != r4) goto L_0x049e
            r0 = r5
        L_0x0479:
            com.google.android.gms.internal.ads.WG r6 = r1.f17533a0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r6 == 0) goto L_0x049d
            java.util.List r6 = r6.f12556p     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            int r6 = r6.size()     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r0 >= r6) goto L_0x049a
            com.google.android.gms.internal.ads.WG r6 = r1.f17533a0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            java.util.List r6 = r6.f12556p     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            java.lang.Object r6 = r6.get(r0)     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            byte[] r6 = (byte[]) r6     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            java.nio.ByteBuffer r9 = r15.f17341e     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r9 == 0) goto L_0x0499
            r9.put(r6)     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            int r0 = r0 + 1
            goto L_0x0479
        L_0x0499:
            throw r14     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
        L_0x049a:
            r1.f17563y0 = r2     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            goto L_0x049e
        L_0x049d:
            throw r14     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
        L_0x049e:
            java.nio.ByteBuffer r0 = r15.f17341e     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r0 == 0) goto L_0x0639
            int r0 = r0.position()     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r6 = r32
            r6.f12764s = r14     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r6.f12763r = r14     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            int r9 = r1.c0(r6, r15, r5)     // Catch:{ vD -> 0x0603 }
            r10 = -3
            if (r9 != r10) goto L_0x04c4
            boolean r0 = r1.m()     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r0 == 0) goto L_0x04bd
            long r2 = r1.f17504E0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r1.f17506F0 = r2     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
        L_0x04bd:
            r33 = r5
            r5 = r4
            r4 = r33
            goto L_0x063f
        L_0x04c4:
            r10 = -5
            if (r9 != r10) goto L_0x04e0
            int r0 = r1.f17563y0     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r0 != r2) goto L_0x04d0
            r15.d()     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r1.f17563y0 = r4     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
        L_0x04d0:
            r1.L(r6)     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r24 = r5
            r5 = r4
            r4 = r24
            r29 = r10
        L_0x04da:
            r24 = 268435456(0x10000000, float:2.5243549E-29)
            r25 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0618
        L_0x04e0:
            boolean r9 = r15.a(r7)     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            if (r9 == 0) goto L_0x0538
            long r6 = r1.f17504E0     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            r1.f17506F0 = r6     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            int r0 = r1.f17563y0     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            if (r0 != r2) goto L_0x04f3
            r15.d()     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            r1.f17563y0 = r4     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
        L_0x04f3:
            r1.f17508G0 = r4     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            boolean r0 = r1.f17499B0     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            if (r0 != 0) goto L_0x04fd
            r1.R()     // Catch:{ CryptoException -> 0x0468, IllegalStateException -> 0x0460 }
            goto L_0x04bd
        L_0x04fd:
            boolean r0 = r1.f17544m0     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            if (r0 != 0) goto L_0x04bd
            r1.f17501C0 = r4     // Catch:{ CryptoException -> 0x0535, IllegalStateException -> 0x0531 }
            r30 = r5
            int r5 = r1.f17546p0     // Catch:{ CryptoException -> 0x052d, IllegalStateException -> 0x0528 }
            r9 = 4
            r6 = 0
            r22 = r4
            r4 = r8
            r7 = 0
            r12 = r22
            r11 = r30
            r4.q(r5, r6, r7, r9)     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            r1.f17546p0 = r3     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            r15.f17341e = r14     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            r4 = r11
            r5 = r12
            goto L_0x063f
        L_0x051d:
            r4 = r11
            r5 = r12
            goto L_0x0668
        L_0x0521:
            r4 = r11
            goto L_0x06b1
        L_0x0524:
            r0 = move-exception
            goto L_0x051d
        L_0x0526:
            r0 = move-exception
            goto L_0x0521
        L_0x0528:
            r0 = move-exception
            r12 = r4
            r11 = r30
            goto L_0x051d
        L_0x052d:
            r0 = move-exception
            r11 = r30
            goto L_0x0521
        L_0x0531:
            r0 = move-exception
            r12 = r4
            r11 = r5
            goto L_0x051d
        L_0x0535:
            r0 = move-exception
            r11 = r5
            goto L_0x0521
        L_0x0538:
            r12 = r4
            r11 = r5
            r4 = r8
            boolean r5 = r1.f17499B0     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            if (r5 != 0) goto L_0x0553
            boolean r5 = r15.c()     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            if (r5 != 0) goto L_0x0553
            r15.d()     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            int r0 = r1.f17563y0     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            if (r0 != r2) goto L_0x054e
            r1.f17563y0 = r12     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
        L_0x054e:
            r29 = r10
            r4 = r11
            r5 = r12
            goto L_0x04da
        L_0x0553:
            boolean r5 = r1.C(r15)     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            if (r5 != 0) goto L_0x054e
            boolean r5 = r15.g()     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
            com.google.android.gms.internal.ads.XC r8 = r15.f17340d
            if (r5 == 0) goto L_0x0564
            r8.a(r0)     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0524 }
        L_0x0564:
            long r12 = r15.f17343g     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            boolean r0 = r1.f17511I0     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            if (r0 == 0) goto L_0x0596
            java.util.ArrayDeque r0 = r1.f17525R
            boolean r9 = r0.isEmpty()     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            if (r9 != 0) goto L_0x0587
            java.lang.Object r0 = r0.peekLast()     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            com.google.android.gms.internal.ads.wF r0 = (com.google.android.gms.internal.ads.C1858wF) r0     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            W3.g r0 = r0.f17350d     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            com.google.android.gms.internal.ads.WG r9 = r1.f17527T     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            if (r9 == 0) goto L_0x0586
            r0.j(r9, r12)     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            goto L_0x0592
        L_0x0582:
            r0 = move-exception
            r4 = r11
            goto L_0x0085
        L_0x0586:
            throw r14     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
        L_0x0587:
            com.google.android.gms.internal.ads.wF r0 = r1.f17515K0     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            W3.g r0 = r0.f17350d     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            com.google.android.gms.internal.ads.WG r9 = r1.f17527T     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            if (r9 == 0) goto L_0x0595
            r0.j(r9, r12)     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
        L_0x0592:
            r1.f17511I0 = r11     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
            goto L_0x0596
        L_0x0595:
            throw r14     // Catch:{ CryptoException -> 0x0526, IllegalStateException -> 0x0582 }
        L_0x0596:
            long r10 = r1.f17504E0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            long r9 = java.lang.Math.max(r10, r12)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r1.f17504E0 = r9     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            boolean r0 = r1.m()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 != 0) goto L_0x05ad
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            boolean r0 = r15.a(r11)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 == 0) goto L_0x05b1
            goto L_0x05af
        L_0x05ad:
            r11 = 536870912(0x20000000, float:1.0842022E-19)
        L_0x05af:
            r1.f17506F0 = r9     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
        L_0x05b1:
            r15.f()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r9 = 268435456(0x10000000, float:2.5243549E-29)
            boolean r0 = r15.a(r9)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 == 0) goto L_0x05bf
            r1.S(r15)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
        L_0x05bf:
            r1.w()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r1.b0()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r5 == 0) goto L_0x05d5
            int r0 = r1.f17546p0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r4.f(r0, r8, r12)     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r24 = r9
            r25 = r11
            r4 = 0
            r5 = 1
            r29 = -5
            goto L_0x05ed
        L_0x05d5:
            r24 = r9
            int r9 = r1.f17546p0     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            java.nio.ByteBuffer r0 = r15.f17341e     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            if (r0 == 0) goto L_0x0600
            int r10 = r0.limit()     // Catch:{ CryptoException -> 0x0012, IllegalStateException -> 0x0083 }
            r25 = r11
            r11 = r12
            r13 = 0
            r8 = r4
            r4 = 0
            r5 = 1
            r29 = -5
            r8.q(r9, r10, r11, r13)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x05ed:
            r1.f17546p0 = r3     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r15.f17341e = r14     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r1.f17499B0 = r5     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r1.f17563y0 = r4     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            com.google.android.gms.internal.ads.xD r0 = r1.f17513J0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            int r8 = r0.f17485c     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            int r8 = r8 + r5
            r0.f17485c = r8     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            goto L_0x0618
        L_0x05fd:
            r0 = move-exception
            goto L_0x0668
        L_0x0600:
            r4 = 0
            r5 = 1
            throw r14     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x0603:
            r0 = move-exception
            r24 = r5
            r5 = r4
            r4 = r24
            r24 = 268435456(0x10000000, float:2.5243549E-29)
            r25 = 536870912(0x20000000, float:1.0842022E-19)
            r29 = -5
            r1.T(r0)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r1.H(r4)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r1.Q()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x0618:
            long r8 = r1.f17529W     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            int r0 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x0630
            com.google.android.gms.internal.ads.An r0 = r1.f17560x     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r0.getClass()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            long r10 = r10 - r16
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x062e
            goto L_0x0630
        L_0x062e:
            r0 = r4
            goto L_0x0631
        L_0x0630:
            r0 = r5
        L_0x0631:
            if (r0 == 0) goto L_0x063f
            r32 = r6
            r31 = r15
            goto L_0x03df
        L_0x0639:
            r33 = r5
            r5 = r4
            r4 = r33
            throw r14     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x063f:
            android.os.Trace.endSection()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            goto L_0x0662
        L_0x0643:
            r14 = r28
            r5 = 1
            throw r14     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x0647:
            r14 = r2
            r5 = r3
            throw r14     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x064a:
            r5 = r3
            com.google.android.gms.internal.ads.xD r0 = r1.f17513J0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            int r2 = r0.f17486d     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            com.google.android.gms.internal.ads.rG r3 = r1.f17564z     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r3.getClass()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            long r6 = r1.f17498B     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            long r6 = r35 - r6
            int r3 = r3.c(r6)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            int r2 = r2 + r3
            r0.f17486d = r2     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r1.H(r5)     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x0662:
            com.google.android.gms.internal.ads.xD r0 = r1.f17513J0     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
            r0.a()     // Catch:{ CryptoException -> 0x00b1, IllegalStateException -> 0x05fd }
        L_0x0667:
            return
        L_0x0668:
            boolean r2 = r0 instanceof android.media.MediaCodec.CodecException
            if (r2 == 0) goto L_0x066d
            goto L_0x0682
        L_0x066d:
            java.lang.StackTraceElement[] r3 = r0.getStackTrace()
            int r6 = r3.length
            if (r6 <= 0) goto L_0x06b0
            r3 = r3[r4]
            java.lang.String r3 = r3.getClassName()
            java.lang.String r6 = "android.media.MediaCodec"
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L_0x06b0
        L_0x0682:
            r1.T(r0)
            if (r2 == 0) goto L_0x0692
            r2 = r0
            android.media.MediaCodec$CodecException r2 = (android.media.MediaCodec.CodecException) r2
            boolean r2 = r2.isRecoverable()
            if (r2 == 0) goto L_0x0692
            r2 = r5
            goto L_0x0693
        L_0x0692:
            r2 = r4
        L_0x0693:
            if (r2 == 0) goto L_0x0698
            r1.x()
        L_0x0698:
            com.google.android.gms.internal.ads.uF r3 = r1.f17539g0
            com.google.android.gms.internal.ads.tF r0 = r1.t(r0, r3)
            int r3 = r0.f16711r
            r4 = 1101(0x44d, float:1.543E-42)
            if (r3 != r4) goto L_0x06a7
            r3 = 4006(0xfa6, float:5.614E-42)
            goto L_0x06a9
        L_0x06a7:
            r3 = 4003(0xfa3, float:5.61E-42)
        L_0x06a9:
            com.google.android.gms.internal.ads.WG r4 = r1.f17527T
            com.google.android.gms.internal.ads.DD r0 = r1.d0(r0, r4, r2, r3)
            throw r0
        L_0x06b0:
            throw r0
        L_0x06b1:
            com.google.android.gms.internal.ads.WG r2 = r1.f17527T
            int r3 = r0.getErrorCode()
            int r3 = com.google.android.gms.internal.ads.So.p(r3)
            com.google.android.gms.internal.ads.DD r0 = r1.d0(r0, r2, r4, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1902xF.o(long, long):void");
    }

    public abstract boolean p();

    public boolean q() {
        boolean z3;
        if (this.f17527T == null) {
            return false;
        }
        if (m()) {
            z3 = this.E;
        } else {
            C1639rG rGVar = this.f17564z;
            rGVar.getClass();
            z3 = rGVar.b();
        }
        if (z3 || this.f17547q0 >= 0) {
            return true;
        }
        if (this.f17545o0 == -9223372036854775807L) {
            return false;
        }
        this.f17560x.getClass();
        if (SystemClock.elapsedRealtime() >= this.f17545o0) {
            return false;
        }
        return true;
    }

    public final int r(WG wg) {
        try {
            return J(this.f17514K, wg);
        } catch (C1990zF e4) {
            throw d0(e4, wg, false, 4002);
        }
    }

    public abstract float s(float f6, WG[] wgArr);

    public C1726tF t(IllegalStateException illegalStateException, C1770uF uFVar) {
        return new C1726tF(illegalStateException, uFVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v1, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v2, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v3, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v4, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.util.ArrayDeque} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v5, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v25, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v10, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v45, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v46, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v49, resolved type: java.util.ArrayDeque} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v19, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v20, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v21, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v50, resolved type: java.util.ArrayDeque} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v24, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v25, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v27, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v29, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v30, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v31, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v32, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v33, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v34, resolved type: com.google.android.gms.internal.ads.vF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v57, resolved type: int} */
    /* JADX WARNING: type inference failed for: r2v5, types: [java.util.ArrayDeque] */
    /* JADX WARNING: type inference failed for: r9v8 */
    /* JADX WARNING: type inference failed for: r9v9 */
    /* JADX WARNING: type inference failed for: r9v12 */
    /* JADX WARNING: type inference failed for: r24v8 */
    /* JADX WARNING: type inference failed for: r24v9 */
    /* JADX WARNING: type inference failed for: r9v17 */
    /* JADX WARNING: type inference failed for: r24v12 */
    /* JADX WARNING: type inference failed for: r24v13 */
    /* JADX WARNING: type inference failed for: r24v14 */
    /* JADX WARNING: type inference failed for: r24v15 */
    /* JADX WARNING: type inference failed for: r24v16 */
    /* JADX WARNING: type inference failed for: r24v17 */
    /* JADX WARNING: type inference failed for: r24v23 */
    /* JADX WARNING: type inference failed for: r24v26 */
    /* JADX WARNING: type inference failed for: r24v35 */
    /* JADX WARNING: type inference failed for: r24v36 */
    /* JADX WARNING: type inference failed for: r9v58 */
    /* JADX WARNING: type inference failed for: r9v60 */
    /* JADX WARNING: type inference failed for: r9v61 */
    /* JADX WARNING: type inference failed for: r9v62 */
    /* JADX WARNING: type inference failed for: r9v63 */
    /* JADX WARNING: type inference failed for: r9v64 */
    /* JADX WARNING: type inference failed for: r9v65 */
    /* JADX WARNING: type inference failed for: r24v38 */
    /* JADX WARNING: type inference failed for: r9v69 */
    /* JADX WARNING: type inference failed for: r9v70 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x04ce A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:311:0x04d1 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:316:0x04e0 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x04e3 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x04ea A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x0540 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0541 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x0548 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:376:0x05b7 A[Catch:{ zF -> 0x0082, vF -> 0x007f }] */
    /* JADX WARNING: Removed duplicated region for block: B:377:0x05ba A[Catch:{ zF -> 0x0082, vF -> 0x007f }] */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x05dd A[Catch:{ zF -> 0x0082, vF -> 0x007f }] */
    /* JADX WARNING: Removed duplicated region for block: B:398:0x057a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:399:0x05de A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u() {
        /*
            r30 = this;
            r1 = r30
            r7 = 32
            r9 = 1
            java.lang.String r10 = "MediaCodecRenderer"
            com.google.android.gms.internal.ads.sF r0 = r1.f17532Z
            if (r0 != 0) goto L_0x05fe
            boolean r0 = r1.f17555u0
            if (r0 != 0) goto L_0x05fe
            com.google.android.gms.internal.ads.WG r11 = r1.f17527T
            if (r11 != 0) goto L_0x0015
            goto L_0x05fe
        L_0x0015:
            com.google.android.gms.internal.ads.iq r0 = r1.O0
            r12 = 0
            if (r0 != 0) goto L_0x0022
            boolean r0 = r1.a0(r11)
            if (r0 == 0) goto L_0x0022
            r0 = r9
            goto L_0x0023
        L_0x0022:
            r0 = r12
        L_0x0023:
            if (r0 == 0) goto L_0x004c
            r1.M()
            java.lang.String r0 = "audio/mp4a-latm"
            java.lang.String r2 = r11.f12553m
            boolean r0 = r0.equals(r2)
            com.google.android.gms.internal.ads.qF r3 = r1.f17523P
            if (r0 != 0) goto L_0x0047
            java.lang.String r0 = "audio/mpeg"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0047
            java.lang.String r0 = "audio/opus"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0047
            r3.f16066l = r9
            goto L_0x0049
        L_0x0047:
            r3.f16066l = r7
        L_0x0049:
            r1.f17555u0 = r9
            return
        L_0x004c:
            com.google.android.gms.internal.ads.iq r0 = r1.O0
            r1.f17521N0 = r0
            if (r0 == 0) goto L_0x0054
            int r0 = com.google.android.gms.internal.ads.C1245iF.f14548a
        L_0x0054:
            com.google.android.gms.internal.ads.WG r13 = r1.f17527T     // Catch:{ vF -> 0x007f }
            r14 = 0
            if (r13 == 0) goto L_0x05f4
            java.util.ArrayDeque r0 = r1.f17537e0     // Catch:{ vF -> 0x007f }
            if (r0 != 0) goto L_0x0090
            com.google.android.gms.internal.ads.t1 r0 = r1.f17514K     // Catch:{ zF -> 0x0082 }
            java.util.ArrayList r0 = r1.P(r0, r13)     // Catch:{ zF -> 0x0082 }
            r0.isEmpty()     // Catch:{ zF -> 0x0082 }
            java.util.ArrayDeque r2 = new java.util.ArrayDeque     // Catch:{ zF -> 0x0082 }
            r2.<init>()     // Catch:{ zF -> 0x0082 }
            r1.f17537e0 = r2     // Catch:{ zF -> 0x0082 }
            boolean r2 = r0.isEmpty()     // Catch:{ zF -> 0x0082 }
            if (r2 != 0) goto L_0x0084
            java.util.ArrayDeque r2 = r1.f17537e0     // Catch:{ zF -> 0x0082 }
            java.lang.Object r0 = r0.get(r12)     // Catch:{ zF -> 0x0082 }
            com.google.android.gms.internal.ads.uF r0 = (com.google.android.gms.internal.ads.C1770uF) r0     // Catch:{ zF -> 0x0082 }
            r2.add(r0)     // Catch:{ zF -> 0x0082 }
            goto L_0x0084
        L_0x007f:
            r0 = move-exception
            goto L_0x05f6
        L_0x0082:
            r0 = move-exception
            goto L_0x0087
        L_0x0084:
            r1.f17538f0 = r14     // Catch:{ zF -> 0x0082 }
            goto L_0x0090
        L_0x0087:
            com.google.android.gms.internal.ads.vF r2 = new com.google.android.gms.internal.ads.vF     // Catch:{ vF -> 0x007f }
            r3 = -49998(0xffffffffffff3cb2, float:NaN)
            r2.<init>((com.google.android.gms.internal.ads.WG) r13, (com.google.android.gms.internal.ads.C1990zF) r0, (int) r3)     // Catch:{ vF -> 0x007f }
            throw r2     // Catch:{ vF -> 0x007f }
        L_0x0090:
            java.util.ArrayDeque r0 = r1.f17537e0     // Catch:{ vF -> 0x007f }
            boolean r0 = r0.isEmpty()     // Catch:{ vF -> 0x007f }
            if (r0 != 0) goto L_0x05ea
            java.util.ArrayDeque r15 = r1.f17537e0     // Catch:{ vF -> 0x007f }
            if (r15 == 0) goto L_0x05e8
        L_0x009c:
            com.google.android.gms.internal.ads.sF r0 = r1.f17532Z     // Catch:{ vF -> 0x007f }
            if (r0 != 0) goto L_0x05e4
            java.lang.Object r0 = r15.peekFirst()     // Catch:{ vF -> 0x007f }
            r2 = r0
            com.google.android.gms.internal.ads.uF r2 = (com.google.android.gms.internal.ads.C1770uF) r2     // Catch:{ vF -> 0x007f }
            if (r2 == 0) goto L_0x05e1
            r1.B(r13)     // Catch:{ vF -> 0x007f }
            boolean r0 = r1.D(r2)     // Catch:{ vF -> 0x007f }
            if (r0 == 0) goto L_0x05fe
            com.google.android.gms.internal.ads.WG r0 = r1.f17527T     // Catch:{ Exception -> 0x058e }
            if (r0 == 0) goto L_0x0593
            float r3 = r0.f12564x
            java.lang.String r6 = r2.f16909a     // Catch:{ Exception -> 0x058e }
            int r4 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x058e }
            float r4 = r1.f17531Y     // Catch:{ Exception -> 0x058e }
            com.google.android.gms.internal.ads.WG[] r5 = r1.f17496A     // Catch:{ Exception -> 0x058e }
            r5.getClass()     // Catch:{ Exception -> 0x058e }
            float r4 = r1.s(r4, r5)     // Catch:{ Exception -> 0x058e }
            float r5 = r1.f17516L     // Catch:{ Exception -> 0x058e }
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r16 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r5 > 0) goto L_0x00d1
            r4 = r16
        L_0x00d1:
            com.google.android.gms.internal.ads.An r5 = r1.f17560x     // Catch:{ Exception -> 0x058e }
            r5.getClass()     // Catch:{ Exception -> 0x058e }
            long r17 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x058e }
            M1.n r5 = r1.O(r2, r0, r4)     // Catch:{ Exception -> 0x058e }
            r19 = r7
            int r7 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x0588 }
            r20 = r9
            r9 = 31
            if (r7 < r9) goto L_0x011a
            com.google.android.gms.internal.ads.GE r7 = r1.f17558w     // Catch:{ Exception -> 0x010e }
            r7.getClass()     // Catch:{ Exception -> 0x010e }
            monitor-enter(r7)     // Catch:{ Exception -> 0x010e }
            com.google.android.gms.internal.ads.Wt r9 = r7.f9728b     // Catch:{ all -> 0x0117 }
            if (r9 == 0) goto L_0x0116
            java.lang.Object r9 = r9.f12653r     // Catch:{ all -> 0x0117 }
            android.media.metrics.LogSessionId r9 = (android.media.metrics.LogSessionId) r9     // Catch:{ all -> 0x0117 }
            monitor-exit(r7)     // Catch:{ Exception -> 0x010e }
            android.media.metrics.LogSessionId unused = android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE     // Catch:{ Exception -> 0x010e }
            boolean r7 = r9.equals(android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE)     // Catch:{ Exception -> 0x010e }
            if (r7 != 0) goto L_0x011a
            java.lang.Object r7 = r5.f3023t     // Catch:{ Exception -> 0x010e }
            android.media.MediaFormat r7 = (android.media.MediaFormat) r7     // Catch:{ Exception -> 0x010e }
            java.lang.String r12 = "log-session-id"
            java.lang.String r9 = r9.getStringId()     // Catch:{ Exception -> 0x010e }
            r7.setString(r12, r9)     // Catch:{ Exception -> 0x010e }
            goto L_0x011a
        L_0x010e:
            r0 = move-exception
            r8 = r2
        L_0x0110:
            r23 = r14
            r9 = r15
            r7 = 2
            goto L_0x059d
        L_0x0116:
            throw r14     // Catch:{ all -> 0x0117 }
        L_0x0117:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0117 }
            throw r0     // Catch:{ Exception -> 0x010e }
        L_0x011a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x057e }
            r7.<init>()     // Catch:{ all -> 0x057e }
            java.lang.String r9 = "createCodec:"
            r7.append(r9)     // Catch:{ all -> 0x057e }
            r7.append(r6)     // Catch:{ all -> 0x057e }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x057e }
            android.os.Trace.beginSection(r7)     // Catch:{ all -> 0x057e }
            com.google.android.gms.internal.ads.ss r7 = r1.f17512J     // Catch:{ all -> 0x057e }
            com.google.android.gms.internal.ads.sF r5 = r7.b(r5)     // Catch:{ all -> 0x057e }
            r1.f17532Z = r5     // Catch:{ all -> 0x057e }
            com.google.android.gms.internal.ads.sr r7 = new com.google.android.gms.internal.ads.sr     // Catch:{ all -> 0x057e }
            r9 = 12
            r7.<init>((int) r9, (java.lang.Object) r1)     // Catch:{ all -> 0x057e }
            r5.l(r7)     // Catch:{ all -> 0x057e }
            android.os.Trace.endSection()     // Catch:{ Exception -> 0x010e }
            com.google.android.gms.internal.ads.An r5 = r1.f17560x     // Catch:{ Exception -> 0x010e }
            r5.getClass()     // Catch:{ Exception -> 0x010e }
            long r21 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x010e }
            boolean r5 = r2.c(r0)     // Catch:{ Exception -> 0x010e }
            if (r5 != 0) goto L_0x0447
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x043f }
            r5.<init>()     // Catch:{ Exception -> 0x043f }
            java.lang.String r7 = "id="
            r5.append(r7)     // Catch:{ Exception -> 0x043f }
            java.lang.String r7 = r0.f12542a     // Catch:{ Exception -> 0x043f }
            r5.append(r7)     // Catch:{ Exception -> 0x043f }
            java.lang.String r7 = ", mimeType="
            r5.append(r7)     // Catch:{ Exception -> 0x043f }
            java.lang.String r7 = r0.f12553m     // Catch:{ Exception -> 0x043f }
            r5.append(r7)     // Catch:{ Exception -> 0x043f }
            java.lang.String r7 = r0.f12552l
            if (r7 == 0) goto L_0x0177
            java.lang.String r9 = ", container="
            r5.append(r9)     // Catch:{ Exception -> 0x010e }
            r5.append(r7)     // Catch:{ Exception -> 0x010e }
        L_0x0177:
            int r7 = r0.f12550i
            r9 = -1
            if (r7 == r9) goto L_0x0184
            java.lang.String r12 = ", bitrate="
            r5.append(r12)     // Catch:{ Exception -> 0x010e }
            r5.append(r7)     // Catch:{ Exception -> 0x010e }
        L_0x0184:
            java.lang.String r7 = r0.j
            if (r7 == 0) goto L_0x0190
            java.lang.String r12 = ", codecs="
            r5.append(r12)     // Catch:{ Exception -> 0x010e }
            r5.append(r7)     // Catch:{ Exception -> 0x010e }
        L_0x0190:
            com.google.android.gms.internal.ads.lF r7 = r0.f12557q
            if (r7 == 0) goto L_0x0236
            java.util.LinkedHashSet r12 = new java.util.LinkedHashSet     // Catch:{ Exception -> 0x0230 }
            r12.<init>()     // Catch:{ Exception -> 0x0230 }
            r23 = r14
            r14 = 0
            r24 = 2
        L_0x019e:
            int r8 = r7.f15011u     // Catch:{ Exception -> 0x01b8 }
            if (r14 >= r8) goto L_0x021c
            com.google.android.gms.internal.ads.ZE[] r8 = r7.f15008r     // Catch:{ Exception -> 0x01b8 }
            r8 = r8[r14]     // Catch:{ Exception -> 0x01b8 }
            java.util.UUID r8 = r8.f13054s     // Catch:{ Exception -> 0x01b8 }
            java.util.UUID r9 = com.google.android.gms.internal.ads.C1284jC.f14674b     // Catch:{ Exception -> 0x01b8 }
            boolean r9 = r8.equals(r9)     // Catch:{ Exception -> 0x01b8 }
            if (r9 == 0) goto L_0x01bf
            java.lang.String r8 = "cenc"
            r12.add(r8)     // Catch:{ Exception -> 0x01b8 }
        L_0x01b5:
            r26 = r7
            goto L_0x0216
        L_0x01b8:
            r0 = move-exception
        L_0x01b9:
            r8 = r2
            r9 = r15
        L_0x01bb:
            r7 = r24
            goto L_0x059d
        L_0x01bf:
            java.util.UUID r9 = com.google.android.gms.internal.ads.C1284jC.f14675c     // Catch:{ Exception -> 0x01b8 }
            boolean r9 = r8.equals(r9)     // Catch:{ Exception -> 0x01b8 }
            if (r9 == 0) goto L_0x01cd
            java.lang.String r8 = "clearkey"
            r12.add(r8)     // Catch:{ Exception -> 0x01b8 }
            goto L_0x01b5
        L_0x01cd:
            java.util.UUID r9 = com.google.android.gms.internal.ads.C1284jC.f14677e     // Catch:{ Exception -> 0x01b8 }
            boolean r9 = r8.equals(r9)     // Catch:{ Exception -> 0x01b8 }
            if (r9 == 0) goto L_0x01db
            java.lang.String r8 = "playready"
            r12.add(r8)     // Catch:{ Exception -> 0x01b8 }
            goto L_0x01b5
        L_0x01db:
            java.util.UUID r9 = com.google.android.gms.internal.ads.C1284jC.f14676d     // Catch:{ Exception -> 0x01b8 }
            boolean r9 = r8.equals(r9)     // Catch:{ Exception -> 0x01b8 }
            if (r9 == 0) goto L_0x01e9
            java.lang.String r8 = "widevine"
            r12.add(r8)     // Catch:{ Exception -> 0x01b8 }
            goto L_0x01b5
        L_0x01e9:
            java.util.UUID r9 = com.google.android.gms.internal.ads.C1284jC.f14673a     // Catch:{ Exception -> 0x01b8 }
            boolean r9 = r8.equals(r9)     // Catch:{ Exception -> 0x01b8 }
            if (r9 == 0) goto L_0x01f7
            java.lang.String r8 = "universal"
            r12.add(r8)     // Catch:{ Exception -> 0x01b8 }
            goto L_0x01b5
        L_0x01f7:
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x01b8 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b8 }
            r9.<init>()     // Catch:{ Exception -> 0x01b8 }
            r26 = r7
            java.lang.String r7 = "unknown ("
            r9.append(r7)     // Catch:{ Exception -> 0x01b8 }
            r9.append(r8)     // Catch:{ Exception -> 0x01b8 }
            java.lang.String r7 = ")"
            r9.append(r7)     // Catch:{ Exception -> 0x01b8 }
            java.lang.String r7 = r9.toString()     // Catch:{ Exception -> 0x01b8 }
            r12.add(r7)     // Catch:{ Exception -> 0x01b8 }
        L_0x0216:
            int r14 = r14 + 1
            r7 = r26
            r9 = -1
            goto L_0x019e
        L_0x021c:
            java.lang.String r7 = ", drm=["
            r5.append(r7)     // Catch:{ Exception -> 0x01b8 }
            java.lang.String r7 = ","
            java.util.Iterator r8 = r12.iterator()     // Catch:{ Exception -> 0x01b8 }
            com.google.android.gms.internal.ads.I7.I(r5, r8, r7)     // Catch:{ Exception -> 0x01b8 }
            r7 = 93
            r5.append(r7)     // Catch:{ Exception -> 0x01b8 }
            goto L_0x023a
        L_0x0230:
            r0 = move-exception
            r23 = r14
            r24 = 2
            goto L_0x01b9
        L_0x0236:
            r23 = r14
            r24 = 2
        L_0x023a:
            int r7 = r0.f12560t
            r8 = -1
            if (r7 == r8) goto L_0x0253
            int r9 = r0.f12561u
            if (r9 == r8) goto L_0x0253
            java.lang.String r8 = ", res="
            r5.append(r8)     // Catch:{ Exception -> 0x01b8 }
            r5.append(r7)     // Catch:{ Exception -> 0x01b8 }
            java.lang.String r7 = "x"
            r5.append(r7)     // Catch:{ Exception -> 0x01b8 }
            r5.append(r9)     // Catch:{ Exception -> 0x01b8 }
        L_0x0253:
            double r7 = (double) r3
            int r9 = com.google.android.gms.internal.ads.C2013zv.f18091a     // Catch:{ Exception -> 0x043b }
            r26 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r28 = r7
            double r7 = r28 + r26
            r9 = r15
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = java.lang.Math.copySign(r7, r14)     // Catch:{ Exception -> 0x027d }
            r26 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r7 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r7 <= 0) goto L_0x0299
            int r7 = (r28 > r14 ? 1 : (r28 == r14 ? 0 : -1))
            if (r7 == 0) goto L_0x0299
            boolean r7 = java.lang.Double.isNaN(r28)     // Catch:{ Exception -> 0x027d }
            if (r7 == 0) goto L_0x0281
            boolean r7 = java.lang.Double.isNaN(r14)     // Catch:{ Exception -> 0x027d }
            if (r7 != 0) goto L_0x0299
            goto L_0x0281
        L_0x027d:
            r0 = move-exception
        L_0x027e:
            r8 = r2
            goto L_0x01bb
        L_0x0281:
            java.lang.String r7 = ", par="
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
            java.lang.String r7 = "%.3f"
            java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch:{ Exception -> 0x027d }
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch:{ Exception -> 0x027d }
            java.util.Locale r8 = java.util.Locale.US     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = java.lang.String.format(r8, r7, r3)     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x0299:
            com.google.android.gms.internal.ads.SD r3 = r0.f12533A
            if (r3 == 0) goto L_0x02be
            int r7 = r3.f11788e     // Catch:{ Exception -> 0x027d }
            r8 = -1
            if (r7 == r8) goto L_0x02a9
            int r7 = r3.f11789f     // Catch:{ Exception -> 0x027d }
            if (r7 == r8) goto L_0x02a9
            r7 = r20
            goto L_0x02aa
        L_0x02a9:
            r7 = 0
        L_0x02aa:
            if (r7 != 0) goto L_0x02b2
            boolean r7 = r3.d()     // Catch:{ Exception -> 0x027d }
            if (r7 == 0) goto L_0x02be
        L_0x02b2:
            java.lang.String r7 = ", color="
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = r3.c()     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x02be:
            float r3 = r0.f12562v
            int r7 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r7 == 0) goto L_0x02cc
            java.lang.String r7 = ", fps="
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x02cc:
            int r3 = r0.f12534B
            r8 = -1
            if (r3 == r8) goto L_0x02d9
            java.lang.String r7 = ", maxSubLayers="
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x02d9:
            int r3 = r0.f12535C     // Catch:{ Exception -> 0x027d }
            r8 = -1
            if (r3 == r8) goto L_0x02e8
            java.lang.String r3 = ", channels="
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            int r3 = r0.f12535C     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x02e8:
            int r3 = r0.f12536D     // Catch:{ Exception -> 0x027d }
            r8 = -1
            if (r3 == r8) goto L_0x02f7
            java.lang.String r3 = ", sample_rate="
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            int r3 = r0.f12536D     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x02f7:
            java.lang.String r3 = r0.f12545d     // Catch:{ Exception -> 0x027d }
            if (r3 == 0) goto L_0x0305
            java.lang.String r3 = ", language="
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = r0.f12545d     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x0305:
            com.google.android.gms.internal.ads.Mu r3 = r0.f12544c     // Catch:{ Exception -> 0x027d }
            boolean r3 = r3.isEmpty()     // Catch:{ Exception -> 0x027d }
            java.lang.String r7 = "]"
            if (r3 != 0) goto L_0x032d
            java.lang.String r3 = ", labels=["
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.Mu r3 = r0.f12544c     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.p1 r8 = new com.google.android.gms.internal.ads.p1     // Catch:{ Exception -> 0x027d }
            r12 = 22
            r8.<init>(r12)     // Catch:{ Exception -> 0x027d }
            java.util.AbstractList r3 = com.google.android.gms.internal.ads.C7.E(r3, r8)     // Catch:{ Exception -> 0x027d }
            java.lang.String r8 = ","
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.I7.I(r5, r3, r8)     // Catch:{ Exception -> 0x027d }
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
        L_0x032d:
            int r3 = r0.f12546e     // Catch:{ Exception -> 0x027d }
            if (r3 == 0) goto L_0x035b
            java.lang.String r3 = ", selectionFlags=["
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            int r3 = r0.f12546e     // Catch:{ Exception -> 0x027d }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ Exception -> 0x027d }
            r8.<init>()     // Catch:{ Exception -> 0x027d }
            r12 = r3 & 1
            if (r12 == 0) goto L_0x0346
            java.lang.String r12 = "default"
            r8.add(r12)     // Catch:{ Exception -> 0x027d }
        L_0x0346:
            r3 = r3 & 2
            if (r3 == 0) goto L_0x034f
            java.lang.String r3 = "forced"
            r8.add(r3)     // Catch:{ Exception -> 0x027d }
        L_0x034f:
            java.lang.String r3 = ","
            java.util.Iterator r8 = r8.iterator()     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.I7.I(r5, r8, r3)     // Catch:{ Exception -> 0x027d }
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
        L_0x035b:
            int r3 = r0.f12547f
            r8 = 32768(0x8000, float:4.5918E-41)
            if (r3 == 0) goto L_0x0408
            java.lang.String r12 = ", roleFlags=["
            r5.append(r12)     // Catch:{ Exception -> 0x027d }
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ Exception -> 0x027d }
            r12.<init>()     // Catch:{ Exception -> 0x027d }
            r14 = r3 & 1
            if (r14 == 0) goto L_0x0375
            java.lang.String r14 = "main"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x0375:
            r14 = r3 & 2
            if (r14 == 0) goto L_0x037e
            java.lang.String r14 = "alt"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x037e:
            r14 = r3 & 4
            if (r14 == 0) goto L_0x0387
            java.lang.String r14 = "supplementary"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x0387:
            r14 = r3 & 8
            if (r14 == 0) goto L_0x0390
            java.lang.String r14 = "commentary"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x0390:
            r14 = r3 & 16
            if (r14 == 0) goto L_0x0399
            java.lang.String r14 = "dub"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x0399:
            r14 = r3 & 32
            if (r14 == 0) goto L_0x03a2
            java.lang.String r14 = "emergency"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03a2:
            r14 = r3 & 64
            if (r14 == 0) goto L_0x03ab
            java.lang.String r14 = "caption"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03ab:
            r14 = r3 & 128(0x80, float:1.794E-43)
            if (r14 == 0) goto L_0x03b4
            java.lang.String r14 = "subtitle"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03b4:
            r14 = r3 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L_0x03bd
            java.lang.String r14 = "sign"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03bd:
            r14 = r3 & 512(0x200, float:7.175E-43)
            if (r14 == 0) goto L_0x03c6
            java.lang.String r14 = "describes-video"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03c6:
            r14 = r3 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x03cf
            java.lang.String r14 = "describes-music"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03cf:
            r14 = r3 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x03d8
            java.lang.String r14 = "enhanced-intelligibility"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03d8:
            r14 = r3 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x03e1
            java.lang.String r14 = "transcribes-dialog"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03e1:
            r14 = r3 & 8192(0x2000, float:1.14794E-41)
            if (r14 == 0) goto L_0x03ea
            java.lang.String r14 = "easy-read"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03ea:
            r14 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r14 == 0) goto L_0x03f3
            java.lang.String r14 = "trick-play"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03f3:
            r14 = r3 & r8
            if (r14 == 0) goto L_0x03fc
            java.lang.String r14 = "auxiliary"
            r12.add(r14)     // Catch:{ Exception -> 0x027d }
        L_0x03fc:
            java.lang.String r14 = ","
            java.util.Iterator r12 = r12.iterator()     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.I7.I(r5, r12, r14)     // Catch:{ Exception -> 0x027d }
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
        L_0x0408:
            r3 = r3 & r8
            if (r3 == 0) goto L_0x0415
            java.lang.String r3 = ", auxiliaryTrackType="
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = "undefined"
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
        L_0x0415:
            java.lang.String r3 = r5.toString()     // Catch:{ Exception -> 0x027d }
            java.util.Locale r5 = java.util.Locale.US     // Catch:{ Exception -> 0x027d }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x027d }
            r5.<init>()     // Catch:{ Exception -> 0x027d }
            java.lang.String r8 = "Format exceeds selected codec's capabilities ["
            r5.append(r8)     // Catch:{ Exception -> 0x027d }
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = ", "
            r5.append(r3)     // Catch:{ Exception -> 0x027d }
            r5.append(r6)     // Catch:{ Exception -> 0x027d }
            r5.append(r7)     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = r5.toString()     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.Ih.M(r10, r3)     // Catch:{ Exception -> 0x027d }
            goto L_0x044c
        L_0x043b:
            r0 = move-exception
            r9 = r15
            goto L_0x027e
        L_0x043f:
            r0 = move-exception
            r23 = r14
            r9 = r15
            r24 = 2
            goto L_0x027e
        L_0x0447:
            r23 = r14
            r9 = r15
            r24 = 2
        L_0x044c:
            r1.f17539g0 = r2     // Catch:{ Exception -> 0x027d }
            r1.f17536d0 = r4     // Catch:{ Exception -> 0x027d }
            r1.f17533a0 = r0     // Catch:{ Exception -> 0x027d }
            int r0 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x027d }
            r3 = 25
            if (r0 > r3) goto L_0x0485
            java.lang.String r4 = "OMX.Exynos.avc.dec.secure"
            boolean r4 = r4.equals(r6)     // Catch:{ Exception -> 0x027d }
            if (r4 == 0) goto L_0x0485
            java.lang.String r4 = android.os.Build.MODEL     // Catch:{ Exception -> 0x027d }
            java.lang.String r5 = "SM-T585"
            boolean r5 = r4.startsWith(r5)     // Catch:{ Exception -> 0x027d }
            if (r5 != 0) goto L_0x0482
            java.lang.String r5 = "SM-A510"
            boolean r5 = r4.startsWith(r5)     // Catch:{ Exception -> 0x027d }
            if (r5 != 0) goto L_0x0482
            java.lang.String r5 = "SM-A520"
            boolean r5 = r4.startsWith(r5)     // Catch:{ Exception -> 0x027d }
            if (r5 != 0) goto L_0x0482
            java.lang.String r5 = "SM-J700"
            boolean r4 = r4.startsWith(r5)     // Catch:{ Exception -> 0x027d }
            if (r4 == 0) goto L_0x0485
        L_0x0482:
            r4 = r24
            goto L_0x04c0
        L_0x0485:
            r4 = 24
            if (r0 >= r4) goto L_0x049a
            java.lang.String r4 = "OMX.Nvidia.h264.decode"
            boolean r4 = r4.equals(r6)     // Catch:{ Exception -> 0x027d }
            if (r4 != 0) goto L_0x049c
            java.lang.String r4 = "OMX.Nvidia.h264.decode.secure"
            boolean r4 = r4.equals(r6)     // Catch:{ Exception -> 0x027d }
            if (r4 == 0) goto L_0x049a
            goto L_0x049c
        L_0x049a:
            r4 = 0
            goto L_0x04c0
        L_0x049c:
            java.lang.String r4 = "flounder"
            java.lang.String r5 = android.os.Build.DEVICE     // Catch:{ Exception -> 0x027d }
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r4 != 0) goto L_0x04be
            java.lang.String r4 = "flounder_lte"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r4 != 0) goto L_0x04be
            java.lang.String r4 = "grouper"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r4 != 0) goto L_0x04be
            java.lang.String r4 = "tilapia"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r4 == 0) goto L_0x049a
        L_0x04be:
            r4 = r20
        L_0x04c0:
            r1.f17540h0 = r4     // Catch:{ Exception -> 0x027d }
            r4 = 29
            if (r0 != r4) goto L_0x04d1
            java.lang.String r5 = "c2.android.aac.decoder"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x027d }
            if (r5 == 0) goto L_0x04d1
            r5 = r20
            goto L_0x04d2
        L_0x04d1:
            r5 = 0
        L_0x04d2:
            r1.f17541i0 = r5     // Catch:{ Exception -> 0x027d }
            r5 = 23
            if (r0 > r5) goto L_0x04e3
            java.lang.String r5 = "OMX.google.vorbis.decoder"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x027d }
            if (r5 == 0) goto L_0x04e3
            r5 = r20
            goto L_0x04e4
        L_0x04e3:
            r5 = 0
        L_0x04e4:
            r1.f17542j0 = r5     // Catch:{ Exception -> 0x027d }
            java.lang.String r5 = r2.f16909a     // Catch:{ Exception -> 0x027d }
            if (r0 > r3) goto L_0x04f6
            java.lang.String r3 = "OMX.rk.video_decoder.avc"
            boolean r3 = r3.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r3 != 0) goto L_0x04f3
            goto L_0x04f6
        L_0x04f3:
            r0 = r20
            goto L_0x0542
        L_0x04f6:
            if (r0 > r4) goto L_0x0528
            java.lang.String r0 = "OMX.broadcom.video_decoder.tunnel"
            boolean r0 = r0.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r0 != 0) goto L_0x04f3
            java.lang.String r0 = "OMX.broadcom.video_decoder.tunnel.secure"
            boolean r0 = r0.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r0 != 0) goto L_0x04f3
            java.lang.String r0 = "OMX.bcm.vdec.avc.tunnel"
            boolean r0 = r0.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r0 != 0) goto L_0x04f3
            java.lang.String r0 = "OMX.bcm.vdec.avc.tunnel.secure"
            boolean r0 = r0.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r0 != 0) goto L_0x04f3
            java.lang.String r0 = "OMX.bcm.vdec.hevc.tunnel"
            boolean r0 = r0.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r0 != 0) goto L_0x04f3
            java.lang.String r0 = "OMX.bcm.vdec.hevc.tunnel.secure"
            boolean r0 = r0.equals(r5)     // Catch:{ Exception -> 0x027d }
            if (r0 != 0) goto L_0x04f3
        L_0x0528:
            java.lang.String r0 = "Amazon"
            java.lang.String r3 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x027d }
            boolean r0 = r0.equals(r3)     // Catch:{ Exception -> 0x027d }
            if (r0 == 0) goto L_0x0541
            java.lang.String r0 = "AFTS"
            java.lang.String r3 = android.os.Build.MODEL     // Catch:{ Exception -> 0x027d }
            boolean r0 = r0.equals(r3)     // Catch:{ Exception -> 0x027d }
            if (r0 == 0) goto L_0x0541
            boolean r0 = r2.f16914f     // Catch:{ Exception -> 0x027d }
            if (r0 == 0) goto L_0x0541
            goto L_0x04f3
        L_0x0541:
            r0 = 0
        L_0x0542:
            r1.f17544m0 = r0     // Catch:{ Exception -> 0x027d }
            com.google.android.gms.internal.ads.sF r0 = r1.f17532Z     // Catch:{ Exception -> 0x027d }
            if (r0 == 0) goto L_0x057a
            int r0 = r1.f17562y     // Catch:{ Exception -> 0x027d }
            r7 = r24
            if (r0 != r7) goto L_0x055e
            r1.e0()     // Catch:{ Exception -> 0x055b }
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x055b }
            r14 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 + r14
            r1.f17545o0 = r3     // Catch:{ Exception -> 0x055b }
            goto L_0x055e
        L_0x055b:
            r0 = move-exception
            r8 = r2
            goto L_0x059d
        L_0x055e:
            com.google.android.gms.internal.ads.xD r0 = r1.f17513J0     // Catch:{ Exception -> 0x055b }
            int r3 = r0.f17483a     // Catch:{ Exception -> 0x055b }
            int r3 = r3 + 1
            r0.f17483a = r3     // Catch:{ Exception -> 0x055b }
            long r4 = r21 - r17
            r8 = r2
            r2 = r21
            r1.U(r2, r4, r6)     // Catch:{ Exception -> 0x0578 }
        L_0x056e:
            r15 = r9
            r7 = r19
            r9 = r20
            r14 = r23
            r12 = 0
            goto L_0x009c
        L_0x0578:
            r0 = move-exception
            goto L_0x059d
        L_0x057a:
            r8 = r2
            r7 = r24
            throw r23     // Catch:{ Exception -> 0x0578 }
        L_0x057e:
            r0 = move-exception
            r8 = r2
            r23 = r14
            r9 = r15
            r7 = 2
            android.os.Trace.endSection()     // Catch:{ Exception -> 0x0578 }
            throw r0     // Catch:{ Exception -> 0x0578 }
        L_0x0588:
            r0 = move-exception
            r8 = r2
        L_0x058a:
            r20 = r9
            goto L_0x0110
        L_0x058e:
            r0 = move-exception
            r8 = r2
            r19 = r7
            goto L_0x058a
        L_0x0593:
            r8 = r2
            r19 = r7
            r20 = r9
            r23 = r14
            r9 = r15
            r7 = 2
            throw r23     // Catch:{ Exception -> 0x0578 }
        L_0x059d:
            java.lang.String r2 = r8.f16909a     // Catch:{ vF -> 0x007f }
            java.lang.String r3 = "Failed to initialize decoder: "
            java.lang.String r2 = r3.concat(r2)     // Catch:{ vF -> 0x007f }
            com.google.android.gms.internal.ads.Ih.P(r10, r2, r0)     // Catch:{ vF -> 0x007f }
            r9.removeFirst()     // Catch:{ vF -> 0x007f }
            com.google.android.gms.internal.ads.vF r2 = new com.google.android.gms.internal.ads.vF     // Catch:{ vF -> 0x007f }
            r2.<init>((com.google.android.gms.internal.ads.WG) r13, (java.lang.Exception) r0, (com.google.android.gms.internal.ads.C1770uF) r8)     // Catch:{ vF -> 0x007f }
            r1.T(r2)     // Catch:{ vF -> 0x007f }
            com.google.android.gms.internal.ads.vF r0 = r1.f17538f0     // Catch:{ vF -> 0x007f }
            if (r0 != 0) goto L_0x05ba
            r1.f17538f0 = r2     // Catch:{ vF -> 0x007f }
            goto L_0x05d7
        L_0x05ba:
            com.google.android.gms.internal.ads.uF r2 = r0.f17199s     // Catch:{ vF -> 0x007f }
            com.google.android.gms.internal.ads.vF r24 = new com.google.android.gms.internal.ads.vF     // Catch:{ vF -> 0x007f }
            java.lang.String r25 = r0.getMessage()     // Catch:{ vF -> 0x007f }
            java.lang.Throwable r26 = r0.getCause()     // Catch:{ vF -> 0x007f }
            java.lang.String r3 = r0.f17198r     // Catch:{ vF -> 0x007f }
            java.lang.String r0 = r0.f17200t     // Catch:{ vF -> 0x007f }
            r29 = r0
            r28 = r2
            r27 = r3
            r24.<init>(r25, r26, r27, r28, r29)     // Catch:{ vF -> 0x007f }
            r0 = r24
            r1.f17538f0 = r0     // Catch:{ vF -> 0x007f }
        L_0x05d7:
            boolean r0 = r9.isEmpty()     // Catch:{ vF -> 0x007f }
            if (r0 != 0) goto L_0x05de
            goto L_0x056e
        L_0x05de:
            com.google.android.gms.internal.ads.vF r0 = r1.f17538f0     // Catch:{ vF -> 0x007f }
            throw r0     // Catch:{ vF -> 0x007f }
        L_0x05e1:
            r23 = r14
            throw r23     // Catch:{ vF -> 0x007f }
        L_0x05e4:
            r2 = r14
            r1.f17537e0 = r2     // Catch:{ vF -> 0x007f }
            goto L_0x05fe
        L_0x05e8:
            r2 = r14
            throw r2     // Catch:{ vF -> 0x007f }
        L_0x05ea:
            r2 = r14
            com.google.android.gms.internal.ads.vF r0 = new com.google.android.gms.internal.ads.vF     // Catch:{ vF -> 0x007f }
            r3 = -49999(0xffffffffffff3cb1, float:NaN)
            r0.<init>((com.google.android.gms.internal.ads.WG) r13, (com.google.android.gms.internal.ads.C1990zF) r2, (int) r3)     // Catch:{ vF -> 0x007f }
            throw r0     // Catch:{ vF -> 0x007f }
        L_0x05f4:
            r2 = r14
            throw r2     // Catch:{ vF -> 0x007f }
        L_0x05f6:
            r2 = 4001(0xfa1, float:5.607E-42)
            r3 = 0
            com.google.android.gms.internal.ads.DD r0 = r1.d0(r0, r11, r3, r2)
            throw r0
        L_0x05fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1902xF.u():void");
    }

    public void v(long j) {
        this.f17517L0 = j;
        while (true) {
            ArrayDeque arrayDeque = this.f17525R;
            if (!arrayDeque.isEmpty() && j >= ((C1858wF) arrayDeque.peek()).f17347a) {
                C1858wF wFVar = (C1858wF) arrayDeque.poll();
                wFVar.getClass();
                E(wFVar);
                X();
            } else {
                return;
            }
        }
    }

    public final void x() {
        try {
            C1682sF sFVar = this.f17532Z;
            if (sFVar != null) {
                sFVar.m();
                this.f17513J0.f17484b++;
                C1770uF uFVar = this.f17539g0;
                if (uFVar != null) {
                    V(uFVar.f16909a);
                } else {
                    throw null;
                }
            }
        } finally {
            this.f17532Z = null;
            this.f17521N0 = null;
            z();
        }
    }

    public void y() {
        this.f17546p0 = -1;
        this.f17520N.f17341e = null;
        this.f17547q0 = -1;
        this.f17549r0 = null;
        this.f17545o0 = -9223372036854775807L;
        this.f17501C0 = false;
        this.n0 = -9223372036854775807L;
        this.f17499B0 = false;
        this.k0 = false;
        this.f17543l0 = false;
        this.f17551s0 = false;
        this.f17553t0 = false;
        this.f17504E0 = -9223372036854775807L;
        this.f17506F0 = -9223372036854775807L;
        this.f17517L0 = -9223372036854775807L;
        this.f17565z0 = 0;
        this.f17497A0 = 0;
        this.f17563y0 = this.f17561x0 ? 1 : 0;
    }

    public final void z() {
        y();
        this.f17537e0 = null;
        this.f17539g0 = null;
        this.f17533a0 = null;
        this.f17534b0 = null;
        this.f17535c0 = false;
        this.f17503D0 = false;
        this.f17536d0 = -1.0f;
        this.f17540h0 = 0;
        this.f17541i0 = false;
        this.f17542j0 = false;
        this.f17544m0 = false;
        this.f17561x0 = false;
        this.f17563y0 = 0;
    }

    public void b0() {
    }

    public void i0() {
    }

    public void w() {
    }

    public void B(WG wg) {
    }
}

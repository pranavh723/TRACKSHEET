package com.google.android.gms.internal.ads;

import A.d;
import B2.C0080w1;
import B2.i2;
import M1.C0153n;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import com.google.firebase.messaging.u;
import f3.C2269b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

public final class PD extends C1416mC {

    /* renamed from: q0  reason: collision with root package name */
    public static final /* synthetic */ int f11312q0 = 0;

    /* renamed from: A  reason: collision with root package name */
    public final MG f11313A;

    /* renamed from: B  reason: collision with root package name */
    public final Yn f11314B;

    /* renamed from: C  reason: collision with root package name */
    public final UD f11315C;

    /* renamed from: D  reason: collision with root package name */
    public final Nk f11316D;
    public final CopyOnWriteArraySet E;

    /* renamed from: F  reason: collision with root package name */
    public final Q9 f11317F;

    /* renamed from: G  reason: collision with root package name */
    public final ArrayList f11318G;

    /* renamed from: H  reason: collision with root package name */
    public final boolean f11319H;
    public final AE I;

    /* renamed from: J  reason: collision with root package name */
    public final Looper f11320J;

    /* renamed from: K  reason: collision with root package name */
    public final VG f11321K;

    /* renamed from: L  reason: collision with root package name */
    public final An f11322L;

    /* renamed from: M  reason: collision with root package name */
    public final MD f11323M;

    /* renamed from: N  reason: collision with root package name */
    public final ND f11324N;

    /* renamed from: O  reason: collision with root package name */
    public final C1578pz f11325O;

    /* renamed from: P  reason: collision with root package name */
    public final C2269b f11326P;

    /* renamed from: Q  reason: collision with root package name */
    public final C2269b f11327Q;

    /* renamed from: R  reason: collision with root package name */
    public final long f11328R;

    /* renamed from: S  reason: collision with root package name */
    public final u f11329S;

    /* renamed from: T  reason: collision with root package name */
    public int f11330T;
    public int U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f11331V;

    /* renamed from: W  reason: collision with root package name */
    public final C1681sE f11332W;

    /* renamed from: X  reason: collision with root package name */
    public final FD f11333X;

    /* renamed from: Y  reason: collision with root package name */
    public T7 f11334Y;

    /* renamed from: Z  reason: collision with root package name */
    public C1979z4 f11335Z;

    /* renamed from: a0  reason: collision with root package name */
    public Surface f11336a0;

    /* renamed from: b0  reason: collision with root package name */
    public Surface f11337b0;

    /* renamed from: c0  reason: collision with root package name */
    public final int f11338c0;

    /* renamed from: d0  reason: collision with root package name */
    public C1610qn f11339d0;

    /* renamed from: e0  reason: collision with root package name */
    public final C1960ym f11340e0;

    /* renamed from: f0  reason: collision with root package name */
    public float f11341f0;

    /* renamed from: g0  reason: collision with root package name */
    public boolean f11342g0;

    /* renamed from: h0  reason: collision with root package name */
    public final boolean f11343h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f11344i0;

    /* renamed from: j0  reason: collision with root package name */
    public final int f11345j0;
    public C1979z4 k0;

    /* renamed from: l0  reason: collision with root package name */
    public C1374lE f11346l0;

    /* renamed from: m0  reason: collision with root package name */
    public int f11347m0;
    public long n0;

    /* renamed from: o0  reason: collision with root package name */
    public final Wt f11348o0;

    /* renamed from: p0  reason: collision with root package name */
    public C1727tG f11349p0;

    /* renamed from: t  reason: collision with root package name */
    public final PG f11350t;

    /* renamed from: u  reason: collision with root package name */
    public final T7 f11351u;

    /* renamed from: v  reason: collision with root package name */
    public final C2269b f11352v = new C2269b(4);

    /* renamed from: w  reason: collision with root package name */
    public final Context f11353w;

    /* renamed from: x  reason: collision with root package name */
    public final C1725tE f11354x;

    /* renamed from: y  reason: collision with root package name */
    public final C1902xF[] f11355y;

    /* renamed from: z  reason: collision with root package name */
    public final C1902xF[] f11356z;

    static {
        O3.a("media3.exoplayer");
    }

    /* JADX WARNING: type inference failed for: r10v1, types: [com.google.android.gms.internal.ads.ND, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PD(ED ed, C1725tE tEVar) {
        super(5);
        ED ed2 = ed;
        boolean z3 = false;
        try {
            Ih.I("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.0-beta01] [" + So.f11891b + "]");
            Context context = ed2.f9455a;
            Looper looper = ed2.f9462h;
            this.f11353w = context.getApplicationContext();
            An an = ed2.f9456b;
            this.I = new AE(an);
            this.f11345j0 = ed2.f9463i;
            this.f11340e0 = ed2.j;
            this.f11338c0 = ed2.f9464k;
            this.f11342g0 = false;
            this.f11328R = ed2.f9468o;
            MD md = new MD(this);
            this.f11323M = md;
            this.f11324N = new Object();
            this.f11355y = C0697Ae.s((C0697Ae) ((X4) ed2.f9457c.f15305s).f12678s, new Handler(looper), md, md);
            this.f11356z = new C1902xF[2];
            int i6 = 0;
            while (true) {
                C1902xF[] xFVarArr = this.f11356z;
                int length = xFVarArr.length;
                if (i6 >= 2) {
                    break;
                }
                boolean z6 = z3;
                C1902xF xFVar = this.f11355y[i6];
                xFVarArr[i6] = null;
                i6++;
                z3 = z6;
            }
            boolean z7 = z3;
            this.f11313A = (MG) ed2.f9459e.a();
            Context context2 = ed2.f9458d.f8948r;
            new G();
            new Xr(context2, 3);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            hashMap.clear();
            hashMap2.clear();
            this.f11321K = VG.a(ed2.f9461g.f17480r);
            this.f11319H = ed2.f9465l;
            this.f11332W = ed2.f9466m;
            this.f11320J = looper;
            this.f11322L = an;
            this.f11354x = tEVar;
            this.f11316D = new Nk(looper, an, new C1578pz(28));
            this.E = new CopyOnWriteArraySet();
            this.f11318G = new ArrayList();
            this.f11349p0 = new C1727tG();
            this.f11333X = FD.f9588a;
            int length2 = this.f11355y.length;
            this.f11350t = new PG(new C1637rE[2], new OG[2], C1730tc.f16718b, (C0153n) null);
            this.f11317F = new Q9();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i7 = z7; i7 < 20; i7++) {
                int i8 = iArr[i7];
                C7.k0(!z7);
                sparseBooleanArray.append(i8, true);
            }
            this.f11313A.getClass();
            C7.k0(!z7);
            sparseBooleanArray.append(29, true);
            C7.k0(!z7);
            C0892aG aGVar = new C0892aG(sparseBooleanArray);
            this.f11351u = new T7(aGVar);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i9 = z7; i9 < aGVar.f13236a.size(); i9++) {
                int a6 = aGVar.a(i9);
                C7.k0(!z7);
                sparseBooleanArray2.append(a6, true);
            }
            C7.k0(!z7);
            sparseBooleanArray2.append(4, true);
            C7.k0(!z7);
            sparseBooleanArray2.append(10, true);
            C7.k0(!z7);
            this.f11334Y = new T7(new C0892aG(sparseBooleanArray2));
            this.f11314B = this.f11322L.a(this.f11320J, (Handler.Callback) null);
            Wt wt = new Wt(this);
            this.f11348o0 = wt;
            this.f11346l0 = C1374lE.h(this.f11350t);
            this.I.f(this.f11354x, this.f11320J);
            GE ge = new GE(ed2.f9471r);
            C1902xF[] xFVarArr2 = this.f11355y;
            C1902xF[] xFVarArr3 = this.f11356z;
            MG mg = this.f11313A;
            PG pg = this.f11350t;
            VG vg = this.f11321K;
            AE ae = this.I;
            C1681sE sEVar = this.f11332W;
            C1988zD zDVar = ed2.f9472s;
            long j = ed2.f9467n;
            PG pg2 = pg;
            GE ge2 = ge;
            C1902xF[] xFVarArr4 = xFVarArr2;
            C1988zD zDVar2 = zDVar;
            C1902xF[] xFVarArr5 = xFVarArr3;
            VG vg2 = vg;
            AE ae2 = ae;
            MG mg2 = mg;
            UD ud = new UD(xFVarArr4, xFVarArr5, mg2, pg2, (WD) ed2.f9460f.a(), vg2, ae2, sEVar, zDVar2, j, this.f11320J, this.f11322L, wt, ge2, this.f11333X);
            GE ge3 = ge2;
            Looper looper2 = ud.f12116A;
            this.f11315C = ud;
            this.f11341f0 = 1.0f;
            C1979z4 z4Var = C1979z4.f17939B;
            this.f11335Z = z4Var;
            this.k0 = z4Var;
            this.f11347m0 = -1;
            int i10 = C1910xg.f17630a;
            this.f11343h0 = true;
            AE ae3 = this.I;
            Nk nk = this.f11316D;
            if (ae3 != null) {
                nk.a(ae3);
                VG vg3 = this.f11321K;
                Handler handler = new Handler(this.f11320J);
                AE ae4 = this.I;
                vg3.getClass();
                ae4.getClass();
                C1701sr srVar = vg3.f12393t;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) srVar.f16645s;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    SG sg = (SG) it.next();
                    if (sg.f11830b == ae4) {
                        sg.f11831c = true;
                        copyOnWriteArrayList.remove(sg);
                    }
                }
                ((CopyOnWriteArrayList) srVar.f16645s).add(new SG(handler, ae4));
                this.E.add(this.f11323M);
                if (So.f11890a >= 31) {
                    this.f11322L.a(looper2, (Handler.Callback) null).b(new C0080w1(this.f11353w, ed2.f9469p, this, ge3));
                }
                Integer valueOf = Integer.valueOf(z7 ? 1 : 0);
                u uVar = new u(looper2, this.f11320J, this.f11322L, new C1262iq(9, this));
                this.f11329S = uVar;
                ((Yn) uVar.f18908s).b(new Tl(19, (Object) this));
                An an2 = this.f11322L;
                context.getApplicationContext();
                an2.a(looper2, (Handler.Callback) null);
                new i2(6, an2.a(looper, (Handler.Callback) null));
                C1578pz pzVar = new C1578pz(22);
                C7.i(new G7(context, 2));
                this.f11325O = pzVar;
                J7.r((Object) null, (Object) null);
                An an3 = this.f11322L;
                C2269b bVar = new C2269b(6);
                context.getApplicationContext();
                an3.a(looper2, (Handler.Callback) null);
                this.f11326P = bVar;
                An an4 = this.f11322L;
                C2269b bVar2 = new C2269b(7);
                context.getApplicationContext();
                an4.a(looper2, (Handler.Callback) null);
                this.f11327Q = bVar2;
                int i11 = C1989zE.f18006a;
                C1207he heVar = C1207he.f14409d;
                this.f11339d0 = C1610qn.f16151c;
                ud.f12158y.a(31, this.f11340e0).a();
                x1(1, this.f11340e0, 3);
                x1(2, Integer.valueOf(this.f11338c0), 4);
                x1(2, valueOf, 5);
                x1(1, Boolean.valueOf(this.f11342g0), 9);
                x1(2, this.f11324N, 7);
                x1(6, this.f11324N, 8);
                x1(-1, Integer.valueOf(this.f11345j0), 16);
                this.f11352v.b();
                return;
            }
            throw null;
        } catch (Throwable th) {
            this.f11352v.b();
            throw th;
        }
    }

    public static long s1(C1374lE lEVar) {
        C1115fa faVar = new C1115fa();
        Q9 q9 = new Q9();
        lEVar.f14990a.n(lEVar.f14991b.f12527a, q9);
        long j = lEVar.f14992c;
        if (j != -9223372036854775807L) {
            return j;
        }
        lEVar.f14990a.e(q9.f11488c, faVar, 0).getClass();
        return 0;
    }

    public static C1374lE u1(C1374lE lEVar, int i6) {
        C1374lE f6 = lEVar.f(i6);
        if (i6 == 1 || i6 == 4) {
            return f6.a(false);
        }
        return f6;
    }

    public final void A1(boolean z3) {
        C1374lE lEVar = this.f11346l0;
        if (lEVar.f15000l != z3 || lEVar.f15002n != 0 || lEVar.f15001m != 1) {
            this.f11330T++;
            C1374lE d6 = lEVar.d(1, z3, 0);
            Yn yn = this.f11315C.f12158y;
            yn.getClass();
            Jn e4 = Yn.e();
            e4.f10452a = yn.f12948a.obtainMessage(1, z3 ? 1 : 0, 1);
            e4.a();
            B1(d6, 0, false, 5, -9223372036854775807L, -1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:140:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x026e  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0356  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0388  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x03a0  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x03ad  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0162  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B1(com.google.android.gms.internal.ads.C1374lE r33, int r34, boolean r35, int r36, long r37, int r39) {
        /*
            r32 = this;
            r0 = r32
            r1 = r33
            r2 = r36
            com.google.android.gms.internal.ads.lE r4 = r0.f11346l0
            r0.f11346l0 = r1
            com.google.android.gms.internal.ads.qa r5 = r4.f14990a
            com.google.android.gms.internal.ads.qa r6 = r1.f14990a
            boolean r5 = r5.equals(r6)
            com.google.android.gms.internal.ads.qa r6 = r4.f14990a
            com.google.android.gms.internal.ads.qa r7 = r1.f14990a
            boolean r8 = r7.o()
            r9 = -1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r12 = 3
            r13 = 0
            r15 = 1
            r3 = 0
            if (r8 == 0) goto L_0x0039
            boolean r8 = r6.o()
            if (r8 == 0) goto L_0x0039
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.<init>(r7, r10)
        L_0x0033:
            r8 = r6
            r6 = r2
            r2 = r35
            goto L_0x00dd
        L_0x0039:
            boolean r8 = r7.o()
            boolean r9 = r6.o()
            if (r8 == r9) goto L_0x004f
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            java.lang.Integer r8 = java.lang.Integer.valueOf(r12)
            r6.<init>(r7, r8)
            goto L_0x0033
        L_0x004f:
            com.google.android.gms.internal.ads.WF r8 = r4.f14991b
            java.lang.Object r8 = r8.f12527a
            com.google.android.gms.internal.ads.Q9 r9 = r0.f11317F
            com.google.android.gms.internal.ads.Q9 r8 = r6.n(r8, r9)
            int r8 = r8.f11488c
            java.lang.Object r9 = r0.f15191r
            com.google.android.gms.internal.ads.fa r9 = (com.google.android.gms.internal.ads.C1115fa) r9
            com.google.android.gms.internal.ads.fa r6 = r6.e(r8, r9, r13)
            java.lang.Object r6 = r6.f14142a
            com.google.android.gms.internal.ads.WF r8 = r1.f14991b
            java.lang.Object r8 = r8.f12527a
            com.google.android.gms.internal.ads.Q9 r9 = r0.f11317F
            com.google.android.gms.internal.ads.Q9 r8 = r7.n(r8, r9)
            int r8 = r8.f11488c
            java.lang.Object r9 = r0.f15191r
            com.google.android.gms.internal.ads.fa r9 = (com.google.android.gms.internal.ads.C1115fa) r9
            com.google.android.gms.internal.ads.fa r7 = r7.e(r8, r9, r13)
            java.lang.Object r7 = r7.f14142a
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x00af
            if (r35 == 0) goto L_0x008c
            if (r2 != 0) goto L_0x0089
            r2 = r3
            r6 = r15
            r7 = r6
            goto L_0x0098
        L_0x0089:
            r6 = r15
        L_0x008a:
            r7 = r6
            goto L_0x008e
        L_0x008c:
            r6 = r3
            goto L_0x008a
        L_0x008e:
            if (r6 == 0) goto L_0x0095
            if (r2 != r15) goto L_0x0095
            r6 = r7
            r7 = 2
            goto L_0x0098
        L_0x0095:
            if (r5 != 0) goto L_0x00a9
            r7 = r12
        L_0x0098:
            android.util.Pair r8 = new android.util.Pair
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8.<init>(r9, r7)
            r31 = r6
            r6 = r2
            r2 = r31
            goto L_0x00dd
        L_0x00a9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x00af:
            if (r35 == 0) goto L_0x00d3
            if (r2 != 0) goto L_0x00d1
            com.google.android.gms.internal.ads.WF r2 = r4.f14991b
            long r6 = r2.f12530d
            com.google.android.gms.internal.ads.WF r2 = r1.f14991b
            long r8 = r2.f12530d
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 >= 0) goto L_0x00ce
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6.<init>(r2, r7)
            r8 = r6
            r2 = r15
            r6 = r3
            goto L_0x00dd
        L_0x00ce:
            r6 = r3
        L_0x00cf:
            r2 = r15
            goto L_0x00d5
        L_0x00d1:
            r6 = r2
            goto L_0x00cf
        L_0x00d3:
            r6 = r2
            r2 = r3
        L_0x00d5:
            android.util.Pair r7 = new android.util.Pair
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.<init>(r8, r10)
            r8 = r7
        L_0x00dd:
            java.lang.Object r7 = r8.first
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.Object r8 = r8.second
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            if (r7 == 0) goto L_0x0114
            com.google.android.gms.internal.ads.qa r8 = r1.f14990a
            boolean r8 = r8.o()
            if (r8 != 0) goto L_0x0110
            com.google.android.gms.internal.ads.qa r8 = r1.f14990a
            com.google.android.gms.internal.ads.WF r9 = r1.f14991b
            java.lang.Object r9 = r9.f12527a
            com.google.android.gms.internal.ads.Q9 r10 = r0.f11317F
            com.google.android.gms.internal.ads.Q9 r8 = r8.n(r9, r10)
            int r8 = r8.f11488c
            com.google.android.gms.internal.ads.qa r9 = r1.f14990a
            java.lang.Object r10 = r0.f15191r
            com.google.android.gms.internal.ads.fa r10 = (com.google.android.gms.internal.ads.C1115fa) r10
            com.google.android.gms.internal.ads.fa r8 = r9.e(r8, r10, r13)
            com.google.android.gms.internal.ads.B3 r8 = r8.f14143b
        L_0x0110:
            com.google.android.gms.internal.ads.z4 r8 = com.google.android.gms.internal.ads.C1979z4.f17939B
            r0.k0 = r8
        L_0x0114:
            if (r7 != 0) goto L_0x0124
            java.util.List r8 = r4.j
            java.util.List r9 = r1.j
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0121
            goto L_0x0124
        L_0x0121:
            r17 = r15
            goto L_0x0154
        L_0x0124:
            com.google.android.gms.internal.ads.z4 r8 = r0.k0
            com.google.android.gms.internal.ads.d4 r8 = r8.a()
            java.util.List r9 = r1.j
            r10 = r3
            r17 = r15
        L_0x012f:
            int r15 = r9.size()
            if (r10 >= r15) goto L_0x014d
            java.lang.Object r15 = r9.get(r10)
            com.google.android.gms.internal.ads.a5 r15 = (com.google.android.gms.internal.ads.C0881a5) r15
        L_0x013b:
            com.google.android.gms.internal.ads.M4[] r12 = r15.f13194a
            int r11 = r12.length
            if (r3 >= r11) goto L_0x0148
            r11 = r12[r3]
            r11.a(r8)
            int r3 = r3 + 1
            goto L_0x013b
        L_0x0148:
            int r10 = r10 + 1
            r3 = 0
            r12 = 3
            goto L_0x012f
        L_0x014d:
            com.google.android.gms.internal.ads.z4 r3 = new com.google.android.gms.internal.ads.z4
            r3.<init>(r8)
            r0.k0 = r3
        L_0x0154:
            com.google.android.gms.internal.ads.qa r3 = r0.j1()
            boolean r8 = r3.o()
            if (r8 == 0) goto L_0x0162
            com.google.android.gms.internal.ads.z4 r3 = r0.k0
            goto L_0x022f
        L_0x0162:
            int r8 = r0.c1()
            java.lang.Object r9 = r0.f15191r
            com.google.android.gms.internal.ads.fa r9 = (com.google.android.gms.internal.ads.C1115fa) r9
            com.google.android.gms.internal.ads.fa r3 = r3.e(r8, r9, r13)
            com.google.android.gms.internal.ads.B3 r3 = r3.f14143b
            com.google.android.gms.internal.ads.z4 r8 = r0.k0
            com.google.android.gms.internal.ads.d4 r8 = r8.a()
            com.google.android.gms.internal.ads.z4 r3 = r3.f8946d
            if (r3 != 0) goto L_0x017c
            goto L_0x022a
        L_0x017c:
            java.lang.CharSequence r9 = r3.f17941a
            if (r9 == 0) goto L_0x0182
            r8.f13810a = r9
        L_0x0182:
            java.lang.CharSequence r9 = r3.f17942b
            if (r9 == 0) goto L_0x0188
            r8.f13811b = r9
        L_0x0188:
            java.lang.CharSequence r9 = r3.f17943c
            if (r9 == 0) goto L_0x018e
            r8.f13812c = r9
        L_0x018e:
            java.lang.CharSequence r9 = r3.f17944d
            if (r9 == 0) goto L_0x0194
            r8.f13813d = r9
        L_0x0194:
            java.lang.CharSequence r9 = r3.f17945e
            if (r9 == 0) goto L_0x019a
            r8.f13814e = r9
        L_0x019a:
            byte[] r9 = r3.f17946f
            if (r9 == 0) goto L_0x01aa
            java.lang.Object r9 = r9.clone()
            byte[] r9 = (byte[]) r9
            r8.f13815f = r9
            java.lang.Integer r9 = r3.f17947g
            r8.f13816g = r9
        L_0x01aa:
            java.lang.Integer r9 = r3.f17948h
            if (r9 == 0) goto L_0x01b0
            r8.f13817h = r9
        L_0x01b0:
            java.lang.Integer r9 = r3.f17949i
            if (r9 == 0) goto L_0x01b6
            r8.f13818i = r9
        L_0x01b6:
            java.lang.Integer r9 = r3.j
            if (r9 == 0) goto L_0x01bc
            r8.j = r9
        L_0x01bc:
            java.lang.Boolean r9 = r3.f17950k
            if (r9 == 0) goto L_0x01c2
            r8.f13819k = r9
        L_0x01c2:
            java.lang.Integer r9 = r3.f17951l
            if (r9 == 0) goto L_0x01c8
            r8.f13820l = r9
        L_0x01c8:
            java.lang.Integer r9 = r3.f17952m
            if (r9 == 0) goto L_0x01ce
            r8.f13820l = r9
        L_0x01ce:
            java.lang.Integer r9 = r3.f17953n
            if (r9 == 0) goto L_0x01d4
            r8.f13821m = r9
        L_0x01d4:
            java.lang.Integer r9 = r3.f17954o
            if (r9 == 0) goto L_0x01da
            r8.f13822n = r9
        L_0x01da:
            java.lang.Integer r9 = r3.f17955p
            if (r9 == 0) goto L_0x01e0
            r8.f13823o = r9
        L_0x01e0:
            java.lang.Integer r9 = r3.f17956q
            if (r9 == 0) goto L_0x01e6
            r8.f13824p = r9
        L_0x01e6:
            java.lang.Integer r9 = r3.f17957r
            if (r9 == 0) goto L_0x01ec
            r8.f13825q = r9
        L_0x01ec:
            java.lang.CharSequence r9 = r3.f17958s
            if (r9 == 0) goto L_0x01f2
            r8.f13826r = r9
        L_0x01f2:
            java.lang.CharSequence r9 = r3.f17959t
            if (r9 == 0) goto L_0x01f8
            r8.f13827s = r9
        L_0x01f8:
            java.lang.CharSequence r9 = r3.f17960u
            if (r9 == 0) goto L_0x01fe
            r8.f13828t = r9
        L_0x01fe:
            java.lang.Integer r9 = r3.f17961v
            if (r9 == 0) goto L_0x0204
            r8.f13829u = r9
        L_0x0204:
            java.lang.Integer r9 = r3.f17962w
            if (r9 == 0) goto L_0x020a
            r8.f13830v = r9
        L_0x020a:
            java.lang.CharSequence r9 = r3.f17963x
            if (r9 == 0) goto L_0x0210
            r8.f13831w = r9
        L_0x0210:
            java.lang.CharSequence r9 = r3.f17964y
            if (r9 == 0) goto L_0x0216
            r8.f13832x = r9
        L_0x0216:
            java.lang.Integer r9 = r3.f17965z
            if (r9 == 0) goto L_0x021c
            r8.f13833y = r9
        L_0x021c:
            com.google.android.gms.internal.ads.Mu r3 = r3.f17940A
            boolean r9 = r3.isEmpty()
            if (r9 != 0) goto L_0x022a
            com.google.android.gms.internal.ads.Mu r3 = com.google.android.gms.internal.ads.Mu.p(r3)
            r8.f13834z = r3
        L_0x022a:
            com.google.android.gms.internal.ads.z4 r3 = new com.google.android.gms.internal.ads.z4
            r3.<init>(r8)
        L_0x022f:
            com.google.android.gms.internal.ads.z4 r8 = r0.f11335Z
            boolean r8 = r3.equals(r8)
            r0.f11335Z = r3
            boolean r3 = r4.f15000l
            boolean r9 = r1.f15000l
            if (r3 == r9) goto L_0x0240
            r3 = r17
            goto L_0x0241
        L_0x0240:
            r3 = 0
        L_0x0241:
            int r9 = r4.f14994e
            int r10 = r1.f14994e
            if (r9 == r10) goto L_0x024a
            r9 = r17
            goto L_0x024b
        L_0x024a:
            r9 = 0
        L_0x024b:
            if (r9 != 0) goto L_0x024f
            if (r3 == 0) goto L_0x028c
        L_0x024f:
            int r10 = r0.f()
            f3.b r11 = r0.f11327Q
            f3.b r12 = r0.f11326P
            r15 = 2
            if (r10 == r15) goto L_0x026e
            r15 = 3
            if (r10 == r15) goto L_0x026e
            boolean r10 = r12.f19456s
            if (r10 != 0) goto L_0x0263
            r10 = 0
            goto L_0x0266
        L_0x0263:
            r10 = 0
            r12.f19456s = r10
        L_0x0266:
            boolean r12 = r11.f19456s
            if (r12 != 0) goto L_0x026b
            goto L_0x028c
        L_0x026b:
            r11.f19456s = r10
            goto L_0x028c
        L_0x026e:
            r0.C1()
            com.google.android.gms.internal.ads.lE r10 = r0.f11346l0
            r10.getClass()
            boolean r10 = r0.H1()
            boolean r15 = r12.f19456s
            if (r15 != r10) goto L_0x027f
            goto L_0x0281
        L_0x027f:
            r12.f19456s = r10
        L_0x0281:
            boolean r10 = r0.H1()
            boolean r12 = r11.f19456s
            if (r12 != r10) goto L_0x028a
            goto L_0x028c
        L_0x028a:
            r11.f19456s = r10
        L_0x028c:
            boolean r10 = r4.f14996g
            boolean r11 = r1.f14996g
            if (r10 == r11) goto L_0x0295
            r10 = r17
            goto L_0x0296
        L_0x0295:
            r10 = 0
        L_0x0296:
            if (r5 != 0) goto L_0x02a5
            com.google.android.gms.internal.ads.Nk r5 = r0.f11316D
            com.google.android.gms.internal.ads.GD r11 = new com.google.android.gms.internal.ads.GD
            r12 = r34
            r11.<init>(r1, r12)
            r12 = 0
            r5.c(r12, r11)
        L_0x02a5:
            if (r2 == 0) goto L_0x03cf
            com.google.android.gms.internal.ads.Q9 r2 = new com.google.android.gms.internal.ads.Q9
            r2.<init>()
            com.google.android.gms.internal.ads.qa r11 = r4.f14990a
            boolean r11 = r11.o()
            if (r11 != 0) goto L_0x02e4
            com.google.android.gms.internal.ads.WF r11 = r4.f14991b
            java.lang.Object r11 = r11.f12527a
            com.google.android.gms.internal.ads.qa r15 = r4.f14990a
            r15.n(r11, r2)
            int r15 = r2.f11488c
            com.google.android.gms.internal.ads.qa r12 = r4.f14990a
            int r12 = r12.a(r11)
            com.google.android.gms.internal.ads.qa r5 = r4.f14990a
            r36 = r3
            java.lang.Object r3 = r0.f15191r
            com.google.android.gms.internal.ads.fa r3 = (com.google.android.gms.internal.ads.C1115fa) r3
            com.google.android.gms.internal.ads.fa r3 = r5.e(r15, r3, r13)
            java.lang.Object r3 = r3.f14142a
            java.lang.Object r5 = r0.f15191r
            com.google.android.gms.internal.ads.fa r5 = (com.google.android.gms.internal.ads.C1115fa) r5
            com.google.android.gms.internal.ads.B3 r5 = r5.f14143b
            r20 = r3
            r22 = r5
            r23 = r11
            r24 = r12
            r21 = r15
            goto L_0x02f0
        L_0x02e4:
            r36 = r3
            r21 = r39
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = -1
        L_0x02f0:
            if (r6 != 0) goto L_0x031b
            com.google.android.gms.internal.ads.WF r3 = r4.f14991b
            boolean r3 = r3.b()
            if (r3 == 0) goto L_0x0309
            com.google.android.gms.internal.ads.WF r3 = r4.f14991b
            int r5 = r3.f12528b
            int r3 = r3.f12529c
            long r2 = r2.a(r5, r3)
            long r11 = s1(r4)
            goto L_0x032d
        L_0x0309:
            com.google.android.gms.internal.ads.WF r3 = r4.f14991b
            int r3 = r3.f12531e
            r5 = -1
            if (r3 == r5) goto L_0x0318
            com.google.android.gms.internal.ads.lE r2 = r0.f11346l0
            long r2 = s1(r2)
        L_0x0316:
            r11 = r2
            goto L_0x032d
        L_0x0318:
            long r2 = r2.f11489d
            goto L_0x0316
        L_0x031b:
            com.google.android.gms.internal.ads.WF r2 = r4.f14991b
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x032a
            long r2 = r4.f15006r
            long r11 = s1(r4)
            goto L_0x032d
        L_0x032a:
            long r2 = r4.f15006r
            goto L_0x0316
        L_0x032d:
            com.google.android.gms.internal.ads.E8 r19 = new com.google.android.gms.internal.ads.E8
            int r5 = com.google.android.gms.internal.ads.So.f11890a
            com.google.android.gms.internal.ads.WF r5 = r4.f14991b
            int r15 = r5.f12528b
            int r5 = r5.f12529c
            long r25 = com.google.android.gms.internal.ads.So.w(r2)
            long r27 = com.google.android.gms.internal.ads.So.w(r11)
            r30 = r5
            r29 = r15
            r19.<init>(r20, r21, r22, r23, r24, r25, r27, r29, r30)
            r2 = r19
            int r3 = r0.c1()
            com.google.android.gms.internal.ads.lE r5 = r0.f11346l0
            com.google.android.gms.internal.ads.qa r5 = r5.f14990a
            boolean r5 = r5.o()
            if (r5 != 0) goto L_0x0388
            com.google.android.gms.internal.ads.lE r5 = r0.f11346l0
            com.google.android.gms.internal.ads.WF r11 = r5.f14991b
            java.lang.Object r12 = r11.f12527a
            com.google.android.gms.internal.ads.qa r5 = r5.f14990a
            com.google.android.gms.internal.ads.Q9 r11 = r0.f11317F
            r5.n(r12, r11)
            com.google.android.gms.internal.ads.lE r5 = r0.f11346l0
            com.google.android.gms.internal.ads.qa r5 = r5.f14990a
            int r5 = r5.a(r12)
            com.google.android.gms.internal.ads.lE r11 = r0.f11346l0
            com.google.android.gms.internal.ads.qa r11 = r11.f14990a
            java.lang.Object r15 = r0.f15191r
            com.google.android.gms.internal.ads.fa r15 = (com.google.android.gms.internal.ads.C1115fa) r15
            com.google.android.gms.internal.ads.fa r11 = r11.e(r3, r15, r13)
            java.lang.Object r11 = r11.f14142a
            java.lang.Object r15 = r0.f15191r
            com.google.android.gms.internal.ads.fa r15 = (com.google.android.gms.internal.ads.C1115fa) r15
            com.google.android.gms.internal.ads.B3 r15 = r15.f14143b
            r24 = r5
            r20 = r11
            r23 = r12
            r22 = r15
            goto L_0x0390
        L_0x0388:
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = -1
        L_0x0390:
            long r25 = com.google.android.gms.internal.ads.So.w(r37)
            com.google.android.gms.internal.ads.E8 r19 = new com.google.android.gms.internal.ads.E8
            com.google.android.gms.internal.ads.lE r5 = r0.f11346l0
            com.google.android.gms.internal.ads.WF r5 = r5.f14991b
            boolean r5 = r5.b()
            if (r5 == 0) goto L_0x03ad
            com.google.android.gms.internal.ads.lE r5 = r0.f11346l0
            long r11 = s1(r5)
            long r11 = com.google.android.gms.internal.ads.So.w(r11)
            r27 = r11
            goto L_0x03af
        L_0x03ad:
            r27 = r25
        L_0x03af:
            com.google.android.gms.internal.ads.lE r5 = r0.f11346l0
            com.google.android.gms.internal.ads.WF r5 = r5.f14991b
            int r11 = r5.f12528b
            int r5 = r5.f12529c
            r21 = r3
            r30 = r5
            r29 = r11
            r19.<init>(r20, r21, r22, r23, r24, r25, r27, r29, r30)
            r3 = r19
            com.google.android.gms.internal.ads.Nk r5 = r0.f11316D
            com.google.android.gms.internal.ads.J3 r11 = new com.google.android.gms.internal.ads.J3
            r11.<init>((int) r6, (com.google.android.gms.internal.ads.E8) r2, (com.google.android.gms.internal.ads.E8) r3)
            r2 = 11
            r5.c(r2, r11)
            goto L_0x03d1
        L_0x03cf:
            r36 = r3
        L_0x03d1:
            if (r7 == 0) goto L_0x03e0
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.KD r3 = new com.google.android.gms.internal.ads.KD
            r12 = 0
            r3.<init>(r12)
            r5 = r17
            r2.c(r5, r3)
        L_0x03e0:
            com.google.android.gms.internal.ads.DD r2 = r4.f14995f
            com.google.android.gms.internal.ads.DD r3 = r1.f14995f
            r5 = 10
            if (r2 == r3) goto L_0x0402
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.JD r3 = new com.google.android.gms.internal.ads.JD
            r15 = 2
            r3.<init>(r1, r15)
            r2.c(r5, r3)
            com.google.android.gms.internal.ads.DD r2 = r1.f14995f
            if (r2 == 0) goto L_0x0402
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.GD r3 = new com.google.android.gms.internal.ads.GD
            r12 = 0
            r3.<init>(r1, r15, r12)
            r2.c(r5, r3)
        L_0x0402:
            com.google.android.gms.internal.ads.PG r2 = r4.f14998i
            com.google.android.gms.internal.ads.PG r3 = r1.f14998i
            if (r2 == r3) goto L_0x041a
            com.google.android.gms.internal.ads.MG r2 = r0.f11313A
            java.lang.Object r3 = r3.f11370v
            r2.getClass()
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.HD r3 = new com.google.android.gms.internal.ads.HD
            r15 = 2
            r3.<init>(r1, r15)
            r2.c(r15, r3)
        L_0x041a:
            if (r8 != 0) goto L_0x042a
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.pz r3 = new com.google.android.gms.internal.ads.pz
            r6 = 24
            r3.<init>(r6)
            r6 = 14
            r2.c(r6, r3)
        L_0x042a:
            if (r10 == 0) goto L_0x0439
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.HD r3 = new com.google.android.gms.internal.ads.HD
            r12 = 0
            r3.<init>(r1, r12)
            r15 = 3
            r2.c(r15, r3)
            goto L_0x043a
        L_0x0439:
            r12 = 0
        L_0x043a:
            if (r9 != 0) goto L_0x043e
            if (r36 == 0) goto L_0x0449
        L_0x043e:
            com.google.android.gms.internal.ads.Nk r2 = r0.f11316D
            com.google.android.gms.internal.ads.ID r3 = new com.google.android.gms.internal.ads.ID
            r3.<init>(r1, r12)
            r6 = -1
            r2.c(r6, r3)
        L_0x0449:
            r2 = 4
            if (r9 == 0) goto L_0x0456
            com.google.android.gms.internal.ads.Nk r3 = r0.f11316D
            com.google.android.gms.internal.ads.JD r6 = new com.google.android.gms.internal.ads.JD
            r6.<init>(r1, r12)
            r3.c(r2, r6)
        L_0x0456:
            r3 = 5
            if (r36 != 0) goto L_0x0462
            int r6 = r4.f15001m
            int r7 = r1.f15001m
            if (r6 == r7) goto L_0x0460
            goto L_0x0462
        L_0x0460:
            r8 = 1
            goto L_0x046e
        L_0x0462:
            com.google.android.gms.internal.ads.Nk r6 = r0.f11316D
            com.google.android.gms.internal.ads.GD r7 = new com.google.android.gms.internal.ads.GD
            r8 = 1
            r12 = 0
            r7.<init>(r1, r8, r12)
            r6.c(r3, r7)
        L_0x046e:
            int r6 = r4.f15002n
            int r7 = r1.f15002n
            r9 = 6
            if (r6 == r7) goto L_0x047f
            com.google.android.gms.internal.ads.Nk r6 = r0.f11316D
            com.google.android.gms.internal.ads.JD r7 = new com.google.android.gms.internal.ads.JD
            r7.<init>(r1, r8)
            r6.c(r9, r7)
        L_0x047f:
            boolean r6 = r4.i()
            boolean r7 = r1.i()
            if (r6 == r7) goto L_0x0494
            com.google.android.gms.internal.ads.Nk r6 = r0.f11316D
            com.google.android.gms.internal.ads.HD r7 = new com.google.android.gms.internal.ads.HD
            r7.<init>(r1, r8)
            r10 = 7
            r6.c(r10, r7)
        L_0x0494:
            com.google.android.gms.internal.ads.z6 r4 = r4.f15003o
            com.google.android.gms.internal.ads.z6 r6 = r1.f15003o
            boolean r4 = r4.equals(r6)
            r6 = 12
            if (r4 != 0) goto L_0x04aa
            com.google.android.gms.internal.ads.Nk r4 = r0.f11316D
            com.google.android.gms.internal.ads.ID r7 = new com.google.android.gms.internal.ads.ID
            r7.<init>(r1, r8)
            r4.c(r6, r7)
        L_0x04aa:
            com.google.android.gms.internal.ads.T7 r1 = r0.f11334Y
            com.google.android.gms.internal.ads.tE r4 = r0.f11354x
            com.google.android.gms.internal.ads.T7 r7 = r0.f11351u
            int r8 = com.google.android.gms.internal.ads.So.f11890a
            boolean r8 = r4.u1()
            com.google.android.gms.internal.ads.qa r10 = r4.j1()
            boolean r11 = r10.o()
            if (r11 != 0) goto L_0x04d2
            int r11 = r4.c1()
            java.lang.Object r12 = r4.f15191r
            com.google.android.gms.internal.ads.fa r12 = (com.google.android.gms.internal.ads.C1115fa) r12
            com.google.android.gms.internal.ads.fa r10 = r10.e(r11, r12, r13)
            boolean r10 = r10.f14147f
            if (r10 == 0) goto L_0x04d2
            r10 = 1
            goto L_0x04d3
        L_0x04d2:
            r10 = 0
        L_0x04d3:
            com.google.android.gms.internal.ads.qa r11 = r4.j1()
            boolean r12 = r11.o()
            if (r12 == 0) goto L_0x04e0
            r11 = 0
            r12 = -1
            goto L_0x04f4
        L_0x04e0:
            int r12 = r4.c1()
            r4.h1()
            r4.F()
            int r11 = r11.k(r12)
            r12 = -1
            if (r11 == r12) goto L_0x04f3
            r11 = 1
            goto L_0x04f4
        L_0x04f3:
            r11 = 0
        L_0x04f4:
            com.google.android.gms.internal.ads.qa r15 = r4.j1()
            boolean r16 = r15.o()
            if (r16 == 0) goto L_0x0502
            r5 = 0
            r18 = 0
            goto L_0x0518
        L_0x0502:
            int r6 = r4.c1()
            r4.h1()
            r4.F()
            r5 = 0
            int r6 = r15.j(r6, r5, r5)
            if (r6 == r12) goto L_0x0516
            r18 = 1
            goto L_0x0518
        L_0x0516:
            r18 = r5
        L_0x0518:
            com.google.android.gms.internal.ads.qa r6 = r4.j1()
            boolean r12 = r6.o()
            if (r12 != 0) goto L_0x0536
            int r12 = r4.c1()
            java.lang.Object r15 = r4.f15191r
            com.google.android.gms.internal.ads.fa r15 = (com.google.android.gms.internal.ads.C1115fa) r15
            com.google.android.gms.internal.ads.fa r6 = r6.e(r12, r15, r13)
            boolean r6 = r6.b()
            if (r6 == 0) goto L_0x0536
            r6 = 1
            goto L_0x0537
        L_0x0536:
            r6 = r5
        L_0x0537:
            com.google.android.gms.internal.ads.qa r12 = r4.j1()
            boolean r15 = r12.o()
            if (r15 != 0) goto L_0x0553
            int r15 = r4.c1()
            java.lang.Object r5 = r4.f15191r
            com.google.android.gms.internal.ads.fa r5 = (com.google.android.gms.internal.ads.C1115fa) r5
            com.google.android.gms.internal.ads.fa r5 = r12.e(r15, r5, r13)
            boolean r5 = r5.f14148g
            if (r5 == 0) goto L_0x0553
            r5 = 1
            goto L_0x0554
        L_0x0553:
            r5 = 0
        L_0x0554:
            com.google.android.gms.internal.ads.qa r4 = r4.j1()
            boolean r4 = r4.o()
            H2.h r12 = new H2.h
            r12.<init>()
            com.google.android.gms.internal.ads.aG r7 = r7.f11952a
            r13 = 0
        L_0x0564:
            android.util.SparseBooleanArray r14 = r7.f13236a
            int r14 = r14.size()
            if (r13 >= r14) goto L_0x0578
            int r14 = r7.a(r13)
            r12.b(r14)
            r17 = 1
            int r13 = r13 + 1
            goto L_0x0564
        L_0x0578:
            r17 = 1
            if (r8 != 0) goto L_0x057f
            r12.b(r2)
        L_0x057f:
            if (r10 == 0) goto L_0x0586
            if (r8 != 0) goto L_0x0586
            r2 = r17
            goto L_0x0587
        L_0x0586:
            r2 = 0
        L_0x0587:
            if (r2 == 0) goto L_0x058c
            r12.b(r3)
        L_0x058c:
            if (r11 == 0) goto L_0x0593
            if (r8 != 0) goto L_0x0593
            r2 = r17
            goto L_0x0594
        L_0x0593:
            r2 = 0
        L_0x0594:
            if (r2 == 0) goto L_0x0599
            r12.b(r9)
        L_0x0599:
            if (r4 != 0) goto L_0x05a2
            if (r11 != 0) goto L_0x05a4
            if (r6 == 0) goto L_0x05a4
            if (r10 == 0) goto L_0x05a2
            goto L_0x05a4
        L_0x05a2:
            r2 = 0
            goto L_0x05a8
        L_0x05a4:
            if (r8 != 0) goto L_0x05a2
            r2 = r17
        L_0x05a8:
            if (r2 == 0) goto L_0x05ae
            r2 = 7
            r12.b(r2)
        L_0x05ae:
            if (r18 == 0) goto L_0x05b5
            if (r8 != 0) goto L_0x05b5
            r2 = r17
            goto L_0x05b6
        L_0x05b5:
            r2 = 0
        L_0x05b6:
            if (r2 == 0) goto L_0x05bd
            r2 = 8
            r12.b(r2)
        L_0x05bd:
            if (r4 != 0) goto L_0x05c6
            if (r18 != 0) goto L_0x05c8
            if (r6 == 0) goto L_0x05c6
            if (r5 == 0) goto L_0x05c6
            goto L_0x05c8
        L_0x05c6:
            r2 = 0
            goto L_0x05cc
        L_0x05c8:
            if (r8 != 0) goto L_0x05c6
            r2 = r17
        L_0x05cc:
            if (r2 == 0) goto L_0x05d3
            r2 = 9
            r12.b(r2)
        L_0x05d3:
            if (r8 != 0) goto L_0x05da
            r2 = 10
            r12.b(r2)
        L_0x05da:
            if (r10 == 0) goto L_0x05e1
            if (r8 != 0) goto L_0x05e1
            r2 = r17
            goto L_0x05e2
        L_0x05e1:
            r2 = 0
        L_0x05e2:
            if (r2 == 0) goto L_0x05e9
            r2 = 11
            r12.b(r2)
        L_0x05e9:
            if (r10 == 0) goto L_0x05f0
            if (r8 != 0) goto L_0x05f0
            r15 = r17
            goto L_0x05f1
        L_0x05f0:
            r15 = 0
        L_0x05f1:
            if (r15 == 0) goto L_0x05f8
            r2 = 12
            r12.b(r2)
        L_0x05f8:
            com.google.android.gms.internal.ads.T7 r2 = new com.google.android.gms.internal.ads.T7
            com.google.android.gms.internal.ads.aG r3 = r12.c()
            r2.<init>(r3)
            r0.f11334Y = r2
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0616
            com.google.android.gms.internal.ads.Nk r1 = r0.f11316D
            com.google.android.gms.internal.ads.sr r2 = new com.google.android.gms.internal.ads.sr
            r10 = 7
            r2.<init>((int) r10, (java.lang.Object) r0)
            r3 = 13
            r1.c(r3, r2)
        L_0x0616:
            com.google.android.gms.internal.ads.Nk r1 = r0.f11316D
            r1.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.PD.B1(com.google.android.gms.internal.ads.lE, int, boolean, int, long, int):void");
    }

    public final void C1() {
        IllegalStateException illegalStateException;
        this.f11352v.a();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f11320J;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i6 = So.f11890a;
            Locale locale = Locale.US;
            String l5 = d.l("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f11343h0) {
                if (this.f11344i0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                Ih.P("ExoPlayerImpl", l5, illegalStateException);
                this.f11344i0 = true;
                return;
            }
            throw new IllegalStateException(l5);
        }
    }

    public final long D1() {
        C1();
        return So.w(r1(this.f11346l0));
    }

    public final long E1() {
        C1();
        if (!I1()) {
            C1597qa j12 = j1();
            if (j12.o()) {
                return -9223372036854775807L;
            }
            return So.w(j12.e(c1(), (C1115fa) this.f15191r, 0).j);
        }
        C1374lE lEVar = this.f11346l0;
        WF wf = lEVar.f14991b;
        Object obj = wf.f12527a;
        C1597qa qaVar = lEVar.f14990a;
        Q9 q9 = this.f11317F;
        qaVar.n(obj, q9);
        return So.w(q9.a(wf.f12528b, wf.f12529c));
    }

    public final void F() {
        C1();
    }

    public final void F1(boolean z3) {
        C1();
        f();
        A1(z3);
    }

    public final void G1(float f6) {
        C1();
        int i6 = So.f11890a;
        float max = Math.max(0.0f, Math.min(f6, 1.0f));
        if (this.f11341f0 != max) {
            this.f11341f0 = max;
            this.f11325O.getClass();
            this.f11315C.f12158y.a(32, Float.valueOf(max)).a();
            C1578pz pzVar = new C1578pz(25);
            Nk nk = this.f11316D;
            nk.c(22, pzVar);
            nk.b();
        }
    }

    public final boolean H1() {
        C1();
        return this.f11346l0.f15000l;
    }

    public final boolean I1() {
        C1();
        return this.f11346l0.f14991b.b();
    }

    public final void J1(C1857wE wEVar) {
        this.I.f8741f.a(wEVar);
    }

    public final void Z0(long j, int i6) {
        boolean z3;
        C1();
        if (i6 != -1) {
            if (i6 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.V(z3);
            C1597qa qaVar = this.f11346l0.f14990a;
            if (qaVar.o() || i6 < qaVar.c()) {
                AE ae = this.I;
                if (!ae.f8744i) {
                    C1813vE g6 = ae.g();
                    ae.f8744i = true;
                    ae.i(g6, -1, new C1945yE(2));
                }
                this.f11330T++;
                if (I1()) {
                    Ih.M("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    W2 w22 = new W2(this.f11346l0);
                    w22.a(1);
                    PD pd = (PD) this.f11348o0.f12653r;
                    pd.getClass();
                    pd.f11314B.b(new Km(14, pd, w22));
                    return;
                }
                C1374lE lEVar = this.f11346l0;
                int i7 = lEVar.f14994e;
                if (i7 == 3 || (i7 == 4 && !qaVar.o())) {
                    lEVar = this.f11346l0.f(2);
                }
                int c12 = c1();
                C1374lE v12 = v1(lEVar, qaVar, t1(qaVar, i6, j));
                long t4 = So.t(j);
                UD ud = this.f11315C;
                ud.getClass();
                ud.f12158y.a(3, new TD(qaVar, i6, t4)).a();
                B1(v12, 0, true, 1, r1(v12), c12);
            }
        }
    }

    public final int c1() {
        C1();
        int o1 = o1(this.f11346l0);
        if (o1 == -1) {
            return 0;
        }
        return o1;
    }

    public final int f() {
        C1();
        return this.f11346l0.f14994e;
    }

    public final void h1() {
        C1();
    }

    public final C1597qa j1() {
        C1();
        return this.f11346l0.f14990a;
    }

    public final void m1() {
        String str;
        boolean z3;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = So.f11891b;
        HashSet hashSet = O3.f11190a;
        synchronized (O3.class) {
            str = O3.f11191b;
        }
        Ih.I("ExoPlayerImpl", "Release " + hexString + " [AndroidXMedia3/1.6.0-beta01] [" + str2 + "] [" + str + "]");
        C1();
        C2269b bVar = this.f11326P;
        if (bVar.f19456s) {
            bVar.f19456s = false;
        }
        C2269b bVar2 = this.f11327Q;
        if (bVar2.f19456s) {
            bVar2.f19456s = false;
        }
        UD ud = this.f11315C;
        synchronized (ud) {
            if (!ud.f12131R) {
                if (ud.f12116A.getThread().isAlive()) {
                    ud.f12158y.c(7);
                    ud.L(new C1701sr(8, (Object) ud), ud.f12123J);
                    z3 = ud.f12131R;
                }
            }
            z3 = true;
        }
        if (!z3) {
            Nk nk = this.f11316D;
            nk.c(10, new C1578pz(27));
            nk.b();
        }
        this.f11316D.d();
        this.f11314B.f12948a.removeCallbacksAndMessages((Object) null);
        VG vg = this.f11321K;
        AE ae = this.I;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) vg.f12393t.f16645s;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            SG sg = (SG) it.next();
            if (sg.f11830b == ae) {
                sg.f11831c = true;
                copyOnWriteArrayList.remove(sg);
            }
        }
        this.f11346l0.getClass();
        C1374lE u12 = u1(this.f11346l0, 1);
        this.f11346l0 = u12;
        C1374lE b6 = u12.b(u12.f14991b);
        this.f11346l0 = b6;
        b6.f15004p = b6.f15006r;
        this.f11346l0.f15005q = 0;
        AE ae2 = this.I;
        Yn yn = ae2.f8743h;
        C7.I(yn);
        yn.b(new Tl(21, (Object) ae2));
        Surface surface = this.f11337b0;
        if (surface != null) {
            surface.release();
            this.f11337b0 = null;
        }
        int i6 = C1910xg.f17630a;
    }

    public final void n1(C0697Ae ae) {
        C1();
        Nk nk = this.I.f8741f;
        nk.e();
        CopyOnWriteArraySet copyOnWriteArraySet = nk.f11135d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            Hk hk = (Hk) it.next();
            if (hk.f10195a.equals(ae)) {
                hk.f10198d = true;
                if (hk.f10197c) {
                    hk.f10197c = false;
                    C0892aG c2 = hk.f10196b.c();
                    nk.f11134c.e(hk.f10195a, c2);
                }
                copyOnWriteArraySet.remove(hk);
            }
        }
    }

    public final int o1(C1374lE lEVar) {
        if (lEVar.f14990a.o()) {
            return this.f11347m0;
        }
        return lEVar.f14990a.n(lEVar.f14991b.f12527a, this.f11317F).f11488c;
    }

    public final long p1(C1374lE lEVar) {
        if (!lEVar.f14991b.b()) {
            return So.w(r1(lEVar));
        }
        Object obj = lEVar.f14991b.f12527a;
        Q9 q9 = this.f11317F;
        C1597qa qaVar = lEVar.f14990a;
        qaVar.n(obj, q9);
        long j = lEVar.f14992c;
        if (j == -9223372036854775807L) {
            qaVar.e(o1(lEVar), (C1115fa) this.f15191r, 0).getClass();
            return So.w(0);
        }
        return So.w(0) + So.w(j);
    }

    public final long r1(C1374lE lEVar) {
        if (lEVar.f14990a.o()) {
            return So.t(this.n0);
        }
        long j = lEVar.f15006r;
        if (lEVar.f14991b.b()) {
            return j;
        }
        lEVar.f14990a.n(lEVar.f14991b.f12527a, this.f11317F);
        return j;
    }

    public final Pair t1(C1597qa qaVar, int i6, long j) {
        if (qaVar.o()) {
            this.f11347m0 = i6;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.n0 = j;
            return null;
        }
        if (i6 == -1 || i6 >= qaVar.c()) {
            i6 = qaVar.g(false);
            qaVar.e(i6, (C1115fa) this.f15191r, 0).getClass();
            j = So.w(0);
        }
        return qaVar.l((C1115fa) this.f15191r, this.f11317F, i6, So.t(j));
    }

    public final void u() {
        C1();
        H1();
        z1((DD) null);
        int i6 = C1910xg.f17630a;
        C0960bv bvVar = C0960bv.f13573v;
        long j = this.f11346l0.f15006r;
        Mu.p(bvVar);
    }

    public final C1374lE v1(C1374lE lEVar, C1597qa qaVar, Pair pair) {
        boolean z3;
        WF wf;
        C1903xG xGVar;
        PG pg;
        List list;
        int i6;
        long j;
        C1597qa qaVar2 = qaVar;
        Pair pair2 = pair;
        if (qaVar2.o() || pair2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        C1597qa qaVar3 = lEVar.f14990a;
        long p12 = p1(lEVar);
        C1374lE g6 = lEVar.g(qaVar);
        if (qaVar2.o()) {
            WF wf2 = C1374lE.f14989t;
            long t4 = So.t(this.n0);
            C1374lE b6 = g6.c(wf2, t4, t4, t4, 0, C1903xG.f17566d, this.f11350t, C0960bv.f13573v).b(wf2);
            b6.f15004p = b6.f15006r;
            return b6;
        }
        Object obj = g6.f14991b.f12527a;
        int i7 = So.f11890a;
        boolean equals = obj.equals(pair2.first);
        if (!equals) {
            wf = new WF(pair2.first, -1);
        } else {
            wf = g6.f14991b;
        }
        long longValue = ((Long) pair2.second).longValue();
        long t6 = So.t(p12);
        if (!qaVar3.o()) {
            qaVar3.n(obj, this.f11317F);
        }
        if (!equals || longValue < t6) {
            boolean z6 = equals;
            WF wf3 = wf;
            long j5 = longValue;
            C7.k0(!wf3.b());
            if (!z6) {
                xGVar = C1903xG.f17566d;
            } else {
                xGVar = g6.f14997h;
            }
            C1903xG xGVar2 = xGVar;
            if (!z6) {
                pg = this.f11350t;
            } else {
                pg = g6.f14998i;
            }
            PG pg2 = pg;
            if (!z6) {
                Ku ku = Mu.f10874s;
                list = C0960bv.f13573v;
            } else {
                list = g6.j;
            }
            C1374lE b7 = g6.c(wf3, j5, j5, j5, 0, xGVar2, pg2, list).b(wf3);
            b7.f15004p = j5;
            return b7;
        } else if (i6 == 0) {
            int a6 = qaVar2.a(g6.f14999k.f12527a);
            if (a6 != -1 && qaVar2.d(a6, this.f11317F, false).f11488c == qaVar2.n(wf.f12527a, this.f11317F).f11488c) {
                return g6;
            }
            qaVar2.n(wf.f12527a, this.f11317F);
            if (wf.b()) {
                j = this.f11317F.a(wf.f12528b, wf.f12529c);
            } else {
                j = this.f11317F.f11489d;
            }
            WF wf4 = wf;
            C1374lE b8 = g6.c(wf4, g6.f15006r, g6.f15006r, g6.f14993d, j - g6.f15006r, g6.f14997h, g6.f14998i, g6.j).b(wf4);
            b8.f15004p = j;
            return b8;
        } else {
            WF wf5 = wf;
            C7.k0(!wf5.b());
            long max = Math.max(0, g6.f15005q - (longValue - t6));
            long j6 = g6.f15004p;
            if (g6.f14999k.equals(g6.f14991b)) {
                j6 = longValue + max;
            }
            long j7 = longValue;
            C1374lE c2 = g6.c(wf5, j7, j7, j7, max, g6.f14997h, g6.f14998i, g6.j);
            c2.f15004p = j6;
            return c2;
        }
    }

    public final void w1(int i6, int i7) {
        C1610qn qnVar = this.f11339d0;
        if (i6 != qnVar.f16152a || i7 != qnVar.f16153b) {
            this.f11339d0 = new C1610qn(i6, i7);
            C1578pz pzVar = new C1578pz(26);
            Nk nk = this.f11316D;
            nk.c(24, pzVar);
            nk.b();
            x1(2, new C1610qn(i6, i7), 14);
        }
    }

    public final void x1(int i6, Object obj, int i7) {
        UD ud;
        C1902xF[] xFVarArr = this.f11355y;
        int length = xFVarArr.length;
        int i8 = 0;
        while (true) {
            ud = this.f11315C;
            if (i8 >= 2) {
                break;
            }
            C1902xF xFVar = xFVarArr[i8];
            if (i6 == -1 || xFVar.f17550s == i6) {
                o1(this.f11346l0);
                C1597qa qaVar = this.f11346l0.f14990a;
                C1506oE oEVar = new C1506oE(ud, xFVar, ud.f12116A);
                C7.k0(!oEVar.f15529f);
                oEVar.f15526c = i7;
                C7.k0(!oEVar.f15529f);
                oEVar.f15527d = obj;
                oEVar.a();
            }
            i8++;
        }
        C1902xF[] xFVarArr2 = this.f11356z;
        int length2 = xFVarArr2.length;
        for (int i9 = 0; i9 < 2; i9++) {
            C1902xF xFVar2 = xFVarArr2[i9];
            if (xFVar2 != null && (i6 == -1 || xFVar2.f17550s == i6)) {
                o1(this.f11346l0);
                C1597qa qaVar2 = this.f11346l0.f14990a;
                C1506oE oEVar2 = new C1506oE(ud, xFVar2, ud.f12116A);
                C7.k0(!oEVar2.f15529f);
                oEVar2.f15526c = i7;
                C7.k0(!oEVar2.f15529f);
                oEVar2.f15527d = obj;
                oEVar2.a();
            }
        }
    }

    public final void y1(Surface surface) {
        long j;
        Surface surface2;
        Surface surface3 = this.f11336a0;
        boolean z3 = false;
        boolean z6 = true;
        if (!(surface3 == null || surface3 == surface)) {
            z3 = true;
        }
        if (z3) {
            j = this.f11328R;
        } else {
            j = -9223372036854775807L;
        }
        UD ud = this.f11315C;
        synchronized (ud) {
            if (!ud.f12131R) {
                if (ud.f12116A.getThread().isAlive()) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    ud.f12158y.a(30, new Pair(surface, atomicBoolean)).a();
                    if (j != -9223372036854775807L) {
                        ud.L(new C0721Ea(atomicBoolean), j);
                        z6 = atomicBoolean.get();
                    }
                }
            }
        }
        if (z3 && this.f11336a0 == (surface2 = this.f11337b0)) {
            surface2.release();
            this.f11337b0 = null;
        }
        this.f11336a0 = surface;
        if (!z6) {
            z1(new DD(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    public final void z1(DD dd) {
        C1374lE lEVar = this.f11346l0;
        C1374lE b6 = lEVar.b(lEVar.f14991b);
        b6.f15004p = b6.f15006r;
        b6.f15005q = 0;
        C1374lE u12 = u1(b6, 1);
        if (dd != null) {
            u12 = u12.e(dd);
        }
        C1374lE lEVar2 = u12;
        this.f11330T++;
        Yn yn = this.f11315C.f12158y;
        yn.getClass();
        Jn e4 = Yn.e();
        e4.f10452a = yn.f12948a.obtainMessage(6);
        e4.a();
        B1(lEVar2, 0, false, 5, -9223372036854775807L, -1);
    }
}

package com.google.android.gms.internal.ads;

import B2.H0;
import B2.W0;
import B2.i2;
import P1.y;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.fragment.app.C0564w;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class YE {

    /* renamed from: Z  reason: collision with root package name */
    public static final Object f12811Z = new Object();

    /* renamed from: a0  reason: collision with root package name */
    public static ScheduledExecutorService f12812a0;

    /* renamed from: b0  reason: collision with root package name */
    public static int f12813b0;

    /* renamed from: A  reason: collision with root package name */
    public long f12814A;

    /* renamed from: B  reason: collision with root package name */
    public long f12815B;

    /* renamed from: C  reason: collision with root package name */
    public int f12816C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f12817D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public long f12818F;

    /* renamed from: G  reason: collision with root package name */
    public float f12819G;

    /* renamed from: H  reason: collision with root package name */
    public ByteBuffer f12820H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public ByteBuffer f12821J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f12822K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f12823L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f12824M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f12825N;

    /* renamed from: O  reason: collision with root package name */
    public int f12826O;

    /* renamed from: P  reason: collision with root package name */
    public C1525oq f12827P;

    /* renamed from: Q  reason: collision with root package name */
    public C1262iq f12828Q;

    /* renamed from: R  reason: collision with root package name */
    public long f12829R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f12830S;

    /* renamed from: T  reason: collision with root package name */
    public Looper f12831T;
    public long U;

    /* renamed from: V  reason: collision with root package name */
    public long f12832V;

    /* renamed from: W  reason: collision with root package name */
    public Handler f12833W;

    /* renamed from: X  reason: collision with root package name */
    public final C1663rx f12834X;

    /* renamed from: Y  reason: collision with root package name */
    public final Xr f12835Y;

    /* renamed from: a  reason: collision with root package name */
    public final Context f12836a;

    /* renamed from: b  reason: collision with root package name */
    public final TE f12837b;

    /* renamed from: c  reason: collision with root package name */
    public final C1025dF f12838c;

    /* renamed from: d  reason: collision with root package name */
    public final C0960bv f12839d;

    /* renamed from: e  reason: collision with root package name */
    public final C0960bv f12840e;

    /* renamed from: f  reason: collision with root package name */
    public final SE f12841f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayDeque f12842g;

    /* renamed from: h  reason: collision with root package name */
    public C1663rx f12843h;

    /* renamed from: i  reason: collision with root package name */
    public final y f12844i;
    public final y j;

    /* renamed from: k  reason: collision with root package name */
    public GE f12845k;

    /* renamed from: l  reason: collision with root package name */
    public Wt f12846l;

    /* renamed from: m  reason: collision with root package name */
    public UE f12847m;

    /* renamed from: n  reason: collision with root package name */
    public UE f12848n;

    /* renamed from: o  reason: collision with root package name */
    public C1952ye f12849o;

    /* renamed from: p  reason: collision with root package name */
    public AudioTrack f12850p;

    /* renamed from: q  reason: collision with root package name */
    public IE f12851q;

    /* renamed from: r  reason: collision with root package name */
    public C0862Yb f12852r;

    /* renamed from: s  reason: collision with root package name */
    public C1663rx f12853s;

    /* renamed from: t  reason: collision with root package name */
    public C1960ym f12854t = C1960ym.f17882b;

    /* renamed from: u  reason: collision with root package name */
    public VE f12855u;

    /* renamed from: v  reason: collision with root package name */
    public VE f12856v;

    /* renamed from: w  reason: collision with root package name */
    public C1981z6 f12857w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f12858x;

    /* renamed from: y  reason: collision with root package name */
    public long f12859y;

    /* renamed from: z  reason: collision with root package name */
    public long f12860z;

    /* JADX WARNING: type inference failed for: r8v4, types: [com.google.android.gms.internal.ads.nf, com.google.android.gms.internal.ads.TE, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.nf, com.google.android.gms.internal.ads.dF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v9, types: [com.google.android.gms.internal.ads.oq, java.lang.Object] */
    public YE(C0913at atVar) {
        IE ie;
        Context context = (Context) atVar.f13321r;
        this.f12836a = context;
        if (context != null) {
            ie = null;
        } else {
            ie = (IE) atVar.f13323t;
        }
        this.f12851q = ie;
        this.f12834X = (C1663rx) atVar.f13324u;
        int i6 = So.f11890a;
        Xr xr = (Xr) atVar.f13325v;
        xr.getClass();
        this.f12835Y = xr;
        this.f12841f = new SE(new C1701sr(11, (Object) this));
        ? nfVar = new C1470nf();
        this.f12837b = nfVar;
        ? nfVar2 = new C1470nf();
        nfVar2.f13866m = So.f11892c;
        this.f12838c = nfVar2;
        C1470nf nfVar3 = new C1470nf();
        Ku ku = Mu.f10874s;
        Object[] objArr = {nfVar3, nfVar, nfVar2};
        J7.B(3, objArr);
        this.f12839d = Mu.n(3, objArr);
        this.f12840e = Mu.r(new C1470nf());
        this.f12819G = 1.0f;
        this.f12826O = 0;
        this.f12827P = new Object();
        C1981z6 z6Var = C1981z6.f17973d;
        this.f12856v = new VE(z6Var, 0, 0);
        this.f12857w = z6Var;
        this.f12858x = false;
        this.f12842g = new ArrayDeque();
        this.f12844i = new y();
        this.j = new y();
    }

    public static boolean m(AudioTrack audioTrack) {
        if (So.f11890a < 29 || !audioTrack.isOffloadedPlayback()) {
            return false;
        }
        return true;
    }

    public static final AudioTrack n(NE ne, C1960ym ymVar, int i6, WG wg) {
        RuntimeException runtimeException;
        WG wg2;
        try {
            int i7 = ne.f11110b;
            int i8 = ne.f11111c;
            int i9 = ne.f11109a;
            try {
                int i10 = So.f11890a;
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes((AudioAttributes) ymVar.a().f12678s).setAudioFormat(new AudioFormat.Builder().setSampleRate(i7).setChannelMask(i8).setEncoding(i9).build()).setTransferMode(1).setBufferSizeInBytes(ne.f11113e).setSessionId(i6);
                if (So.f11890a >= 29) {
                    try {
                        sessionId.setOffloadedPlayback(ne.f11112d);
                    } catch (IllegalArgumentException | UnsupportedOperationException e4) {
                        runtimeException = e4;
                        wg2 = wg;
                    }
                }
                AudioTrack build = sessionId.build();
                int state = build.getState();
                if (state == 1) {
                    return build;
                }
                try {
                    build.release();
                } catch (Exception unused) {
                }
                throw new PE(state, ne.f11110b, ne.f11111c, ne.f11109a, wg, ne.f11112d, (RuntimeException) null);
            } catch (IllegalArgumentException | UnsupportedOperationException e6) {
                e = e6;
                wg2 = wg;
                runtimeException = e;
                WG wg3 = wg2;
                throw new PE(0, ne.f11110b, ne.f11111c, ne.f11109a, wg3, ne.f11112d, runtimeException);
            }
        } catch (IllegalArgumentException | UnsupportedOperationException e7) {
            e = e7;
            wg2 = wg;
            runtimeException = e;
            WG wg32 = wg2;
            throw new PE(0, ne.f11110b, ne.f11111c, ne.f11109a, wg32, ne.f11112d, runtimeException);
        }
    }

    public final long a() {
        UE ue = this.f12848n;
        if (ue.f12162c == 0) {
            return this.f12859y / ((long) ue.f12161b);
        }
        return this.f12860z;
    }

    public final long b() {
        UE ue = this.f12848n;
        if (ue.f12162c != 0) {
            return this.f12815B;
        }
        long j5 = this.f12814A;
        long j6 = (long) ue.f12163d;
        int i6 = So.f11890a;
        return ((j5 + j6) - 1) / j6;
    }

    public final AudioTrack c(UE ue) {
        try {
            return n(ue.a(), this.f12854t, this.f12826O, ue.f12160a);
        } catch (PE e4) {
            Wt wt = this.f12846l;
            if (wt != null) {
                wt.a(e4);
            }
            throw e4;
        }
    }

    public final void d(long j5) {
        boolean z3;
        C1981z6 z6Var;
        boolean z6;
        boolean z7;
        UE ue = this.f12848n;
        boolean z8 = false;
        if (ue.f12162c == 0) {
            int i6 = ue.f12160a.E;
            z3 = true;
        } else {
            z3 = false;
        }
        C1663rx rxVar = this.f12834X;
        if (z3) {
            z6Var = this.f12857w;
            rxVar.getClass();
            float f6 = z6Var.f17974a;
            C0733Ff ff = (C0733Ff) rxVar.f16343s;
            ff.getClass();
            if (f6 > 0.0f) {
                z6 = true;
            } else {
                z6 = false;
            }
            C7.V(z6);
            if (ff.f9634c != f6) {
                ff.f9634c = f6;
                ff.f9640i = true;
            }
            float f7 = z6Var.f17975b;
            if (f7 > 0.0f) {
                z7 = true;
            } else {
                z7 = false;
            }
            C7.V(z7);
            if (ff.f9635d != f7) {
                ff.f9635d = f7;
                ff.f9640i = true;
            }
        } else {
            z6Var = C1981z6.f17973d;
        }
        C1981z6 z6Var2 = z6Var;
        this.f12857w = z6Var2;
        UE ue2 = this.f12848n;
        if (ue2.f12162c == 0) {
            int i7 = ue2.f12160a.E;
            z8 = this.f12858x;
            ((C0936bF) rxVar.f16342r).j = z8;
        }
        this.f12858x = z8;
        this.f12842g.add(new VE(z6Var2, Math.max(0, j5), So.u(b(), this.f12848n.f12164e)));
        C1952ye yeVar = this.f12848n.f12168i;
        this.f12849o = yeVar;
        yeVar.b();
        Wt wt = this.f12846l;
        if (wt != null) {
            boolean z9 = this.f12858x;
            C0956br brVar = ((C0891aF) wt.f12653r).f13224R0;
            Handler handler = (Handler) brVar.f13568s;
            if (handler != null) {
                handler.post(new W0(6, brVar, z9));
            }
        }
    }

    public final void e() {
        boolean z3;
        if (this.f12821J != null) {
            y yVar = this.j;
            boolean z6 = false;
            if (((Exception) yVar.f4600t) != null) {
                synchronized (f12811Z) {
                    if (f12813b0 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (z3 || SystemClock.elapsedRealtime() < yVar.f4599s) {
                    return;
                }
            }
            int remaining = this.f12821J.remaining();
            int write = this.f12850p.write(this.f12821J, remaining, 1);
            this.f12829R = SystemClock.elapsedRealtime();
            if (write < 0) {
                if ((So.f11890a >= 24 && write == -6) || write == -32) {
                    if (b() <= 0) {
                        if (m(this.f12850p)) {
                            if (this.f12848n.f12162c == 1) {
                                this.f12830S = true;
                            }
                        }
                    }
                    z6 = true;
                }
                QE qe = new QE(write, this.f12848n.f12160a, z6);
                Wt wt = this.f12846l;
                if (wt != null) {
                    wt.a(qe);
                }
                if (!qe.f11493s) {
                    yVar.b(qe);
                } else {
                    this.f12851q = IE.f10264c;
                    throw qe;
                }
            } else {
                yVar.f4600t = null;
                yVar.f4598r = -9223372036854775807L;
                yVar.f4599s = -9223372036854775807L;
                m(this.f12850p);
                int i6 = this.f12848n.f12162c;
                if (i6 == 0) {
                    this.f12814A += (long) write;
                }
                if (write == remaining) {
                    if (i6 != 0) {
                        if (this.f12821J == this.f12820H) {
                            z6 = true;
                        }
                        C7.k0(z6);
                        this.f12815B = (((long) this.f12816C) * ((long) this.I)) + this.f12815B;
                    }
                    this.f12821J = null;
                }
            }
        }
    }

    public final void f() {
        Context context;
        IE ie;
        if (this.f12852r == null && (context = this.f12836a) != null) {
            this.f12831T = Looper.myLooper();
            C0862Yb yb = new C0862Yb(context, new C1437mq(14, (Object) this), this.f12854t, this.f12828Q);
            this.f12852r = yb;
            if (yb.f12874t) {
                ie = (IE) yb.f12878x;
                ie.getClass();
            } else {
                yb.f12874t = true;
                KE ke = (KE) yb.f12873s;
                if (ke != null) {
                    ke.f10535a.registerContentObserver(ke.f10536b, false, ke);
                }
                int i6 = So.f11890a;
                Handler handler = (Handler) yb.f12875u;
                Context context2 = (Context) yb.f12872r;
                JE je = (JE) yb.f12876v;
                if (je != null) {
                    AudioManager audioManager = (AudioManager) context2.getSystemService("audio");
                    audioManager.getClass();
                    audioManager.registerAudioDeviceCallback(je, handler);
                }
                ie = IE.c(context2, context2.registerReceiver((i2) yb.f12877w, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), (String) null, handler), (C1960ym) yb.f12880z, (C1262iq) yb.f12879y);
                yb.f12878x = ie;
            }
            this.f12851q = ie;
        }
        this.f12851q.getClass();
    }

    public final void g() {
        if (!this.f12823L) {
            this.f12823L = true;
            long b6 = b();
            SE se = this.f12841f;
            se.f11817x = se.d();
            se.E.getClass();
            se.f11815v = So.t(SystemClock.elapsedRealtime());
            se.f11818y = b6;
            if (m(this.f12850p)) {
                this.f12824M = false;
            }
            this.f12850p.stop();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0052, code lost:
        r0 = r3.f12820H;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0054, code lost:
        if (r0 == null) goto L_0x0079;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005a, code lost:
        if (r0.hasRemaining() == false) goto L_0x0079;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005c, code lost:
        r0 = r3.f12849o;
        r1 = r3.f12820H;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0064, code lost:
        if (r0.d() == false) goto L_0x0011;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0068, code lost:
        if (r0.f17774d == false) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006b, code lost:
        r0.f(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r3 = this;
            r3.e()
            java.nio.ByteBuffer r0 = r3.f12821J
            if (r0 == 0) goto L_0x0009
            goto L_0x0079
        L_0x0009:
            com.google.android.gms.internal.ads.ye r0 = r3.f12849o
            boolean r0 = r0.d()
            if (r0 == 0) goto L_0x006f
        L_0x0011:
            com.google.android.gms.internal.ads.ye r0 = r3.f12849o
            boolean r0 = r0.c()
            if (r0 != 0) goto L_0x0079
        L_0x0019:
            com.google.android.gms.internal.ads.ye r0 = r3.f12849o
            boolean r1 = r0.d()
            if (r1 != 0) goto L_0x0024
            java.nio.ByteBuffer r0 = com.google.android.gms.internal.ads.C1120ff.f14163a
            goto L_0x0041
        L_0x0024:
            java.nio.ByteBuffer[] r1 = r0.f17773c
            int r2 = r0.e()
            r1 = r1[r2]
            boolean r2 = r1.hasRemaining()
            if (r2 == 0) goto L_0x0034
            r0 = r1
            goto L_0x0041
        L_0x0034:
            java.nio.ByteBuffer r1 = com.google.android.gms.internal.ads.C1120ff.f14163a
            r0.f(r1)
            java.nio.ByteBuffer[] r1 = r0.f17773c
            int r0 = r0.e()
            r0 = r1[r0]
        L_0x0041:
            boolean r1 = r0.hasRemaining()
            if (r1 == 0) goto L_0x0052
            r3.i(r0)
            r3.e()
            java.nio.ByteBuffer r0 = r3.f12821J
            if (r0 == 0) goto L_0x0019
            goto L_0x0079
        L_0x0052:
            java.nio.ByteBuffer r0 = r3.f12820H
            if (r0 == 0) goto L_0x0079
            boolean r0 = r0.hasRemaining()
            if (r0 == 0) goto L_0x0079
            com.google.android.gms.internal.ads.ye r0 = r3.f12849o
            java.nio.ByteBuffer r1 = r3.f12820H
            boolean r2 = r0.d()
            if (r2 == 0) goto L_0x0011
            boolean r2 = r0.f17774d
            if (r2 == 0) goto L_0x006b
            goto L_0x0011
        L_0x006b:
            r0.f(r1)
            goto L_0x0011
        L_0x006f:
            java.nio.ByteBuffer r0 = r3.f12820H
            if (r0 == 0) goto L_0x0079
            r3.i(r0)
            r3.e()
        L_0x0079:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.YE.h():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x004f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(java.nio.ByteBuffer r19) {
        /*
            r18 = this;
            r0 = r18
            java.nio.ByteBuffer r1 = r0.f12821J
            if (r1 != 0) goto L_0x0008
            r1 = 1
            goto L_0x0009
        L_0x0008:
            r1 = 0
        L_0x0009:
            com.google.android.gms.internal.ads.C7.k0(r1)
            boolean r1 = r19.hasRemaining()
            if (r1 == 0) goto L_0x0208
            com.google.android.gms.internal.ads.UE r1 = r0.f12848n
            int r1 = r1.f12162c
            if (r1 != 0) goto L_0x0204
            r1 = 20
            long r3 = com.google.android.gms.internal.ads.So.t(r1)
            com.google.android.gms.internal.ads.UE r1 = r0.f12848n
            int r1 = r1.f12164e
            java.math.RoundingMode r9 = java.math.RoundingMode.UP
            long r5 = (long) r1
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = com.google.android.gms.internal.ads.So.v(r3, r5, r7, r9)
            int r1 = (int) r1
            long r2 = r0.b()
            long r4 = (long) r1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x0204
            com.google.android.gms.internal.ads.UE r6 = r0.f12848n
            int r7 = r6.f12166g
            int r8 = r19.remaining()
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.allocateDirect(r8)
            java.nio.ByteOrder r9 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r8 = r8.order(r9)
            int r9 = r19.position()
            int r2 = (int) r2
        L_0x004f:
            boolean r3 = r19.hasRemaining()
            if (r3 == 0) goto L_0x01fa
            if (r2 >= r1) goto L_0x01fa
            r12 = 1342177280(0x50000000, float:8.5899346E9)
            r13 = 268435456(0x10000000, float:2.5243549E-29)
            r14 = 22
            r15 = 21
            r16 = 1325400064(0x4f000000, float:2.14748365E9)
            r3 = 4
            r17 = -822083584(0xffffffffcf000000, float:-2.14748365E9)
            r10 = 3
            r11 = 2
            if (r7 == r11) goto L_0x012d
            if (r7 == r10) goto L_0x0124
            if (r7 == r3) goto L_0x0107
            if (r7 == r15) goto L_0x00ee
            if (r7 == r14) goto L_0x00cf
            if (r7 == r13) goto L_0x00bd
            if (r7 == r12) goto L_0x00a1
            r12 = 1610612736(0x60000000, float:3.6893488E19)
            if (r7 != r12) goto L_0x009b
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            byte r13 = r19.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
            byte r14 = r19.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 8
            byte r15 = r19.get()
            r15 = r15 & 255(0xff, float:3.57E-43)
        L_0x0096:
            r12 = r12 | r13
            r12 = r12 | r14
            r12 = r12 | r15
            goto L_0x013e
        L_0x009b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x00a1:
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            byte r13 = r19.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
            byte r14 = r19.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 8
        L_0x00b9:
            r12 = r12 | r13
            r12 = r12 | r14
            goto L_0x013e
        L_0x00bd:
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            byte r13 = r19.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
        L_0x00cd:
            r12 = r12 | r13
            goto L_0x013e
        L_0x00cf:
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r13 = r19.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 8
            byte r14 = r19.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 16
            byte r15 = r19.get()
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 24
            goto L_0x0096
        L_0x00ee:
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 8
            byte r13 = r19.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
            byte r14 = r19.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 24
            goto L_0x00b9
        L_0x0107:
            float r12 = r19.getFloat()
            r13 = 1065353216(0x3f800000, float:1.0)
            float r12 = java.lang.Math.min(r12, r13)
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r12 = java.lang.Math.max(r13, r12)
            r13 = 0
            int r13 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r13 >= 0) goto L_0x0121
            float r12 = -r12
            float r12 = r12 * r17
        L_0x011f:
            int r12 = (int) r12
            goto L_0x013e
        L_0x0121:
            float r12 = r12 * r16
            goto L_0x011f
        L_0x0124:
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            goto L_0x013e
        L_0x012d:
            byte r12 = r19.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 16
            byte r13 = r19.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 24
            goto L_0x00cd
        L_0x013e:
            long r12 = (long) r12
            long r14 = (long) r2
            long r12 = r12 * r14
            long r12 = r12 / r4
            int r12 = (int) r12
            if (r7 == r11) goto L_0x01dd
            if (r7 == r10) goto L_0x01d6
            if (r7 == r3) goto L_0x01c5
            r3 = 21
            if (r7 == r3) goto L_0x01b2
            r3 = 22
            if (r7 == r3) goto L_0x019b
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            if (r7 == r3) goto L_0x018e
            r3 = 1342177280(0x50000000, float:8.5899346E9)
            if (r7 == r3) goto L_0x017b
            r3 = 1610612736(0x60000000, float:3.6893488E19)
            if (r7 != r3) goto L_0x0175
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r12 = (byte) r12
            byte r11 = (byte) r11
            r8.put(r11)
            byte r10 = (byte) r10
            r8.put(r10)
            byte r3 = (byte) r3
            r8.put(r3)
            r8.put(r12)
            goto L_0x01e9
        L_0x0175:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x017b:
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r11 = (byte) r11
            r8.put(r11)
            byte r10 = (byte) r10
            r8.put(r10)
            byte r3 = (byte) r3
            r8.put(r3)
            goto L_0x01e9
        L_0x018e:
            int r3 = r12 >> 16
            int r10 = r12 >> 24
            byte r10 = (byte) r10
            r8.put(r10)
            byte r3 = (byte) r3
            r8.put(r3)
            goto L_0x01e9
        L_0x019b:
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r12 = (byte) r12
            r8.put(r12)
            byte r3 = (byte) r3
            r8.put(r3)
            byte r3 = (byte) r10
            r8.put(r3)
            byte r3 = (byte) r11
            r8.put(r3)
            goto L_0x01e9
        L_0x01b2:
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r3 = (byte) r3
            r8.put(r3)
            byte r3 = (byte) r10
            r8.put(r3)
            byte r3 = (byte) r11
            r8.put(r3)
            goto L_0x01e9
        L_0x01c5:
            if (r12 >= 0) goto L_0x01cf
            float r3 = (float) r12
            float r3 = -r3
            float r3 = r3 / r17
            r8.putFloat(r3)
            goto L_0x01e9
        L_0x01cf:
            float r3 = (float) r12
            float r3 = r3 / r16
            r8.putFloat(r3)
            goto L_0x01e9
        L_0x01d6:
            int r3 = r12 >> 24
            byte r3 = (byte) r3
            r8.put(r3)
            goto L_0x01e9
        L_0x01dd:
            int r3 = r12 >> 16
            int r10 = r12 >> 24
            byte r3 = (byte) r3
            r8.put(r3)
            byte r3 = (byte) r10
            r8.put(r3)
        L_0x01e9:
            int r3 = r19.position()
            int r10 = r6.f12163d
            int r10 = r10 + r9
            if (r3 != r10) goto L_0x004f
            int r2 = r2 + 1
            int r9 = r19.position()
            goto L_0x004f
        L_0x01fa:
            r1 = r19
            r8.put(r1)
            r8.flip()
            r1 = r8
            goto L_0x0206
        L_0x0204:
            r1 = r19
        L_0x0206:
            r0.f12821J = r1
        L_0x0208:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.YE.i(java.nio.ByteBuffer):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j() {
        /*
            r4 = this;
            com.google.android.gms.internal.ads.ye r0 = r4.f12849o
            boolean r0 = r0.d()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0012
            r4.e()
            java.nio.ByteBuffer r0 = r4.f12821J
            if (r0 != 0) goto L_0x0043
            goto L_0x0042
        L_0x0012:
            com.google.android.gms.internal.ads.ye r0 = r4.f12849o
            boolean r3 = r0.d()
            if (r3 == 0) goto L_0x002c
            boolean r3 = r0.f17774d
            if (r3 == 0) goto L_0x001f
            goto L_0x002c
        L_0x001f:
            r0.f17774d = r2
            java.util.ArrayList r0 = r0.f17772b
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.ads.ff r0 = (com.google.android.gms.internal.ads.C1120ff) r0
            r0.h()
        L_0x002c:
            r4.h()
            com.google.android.gms.internal.ads.ye r0 = r4.f12849o
            boolean r0 = r0.c()
            if (r0 == 0) goto L_0x0043
            java.nio.ByteBuffer r0 = r4.f12821J
            if (r0 == 0) goto L_0x0042
            boolean r0 = r0.hasRemaining()
            if (r0 == 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            return r2
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.YE.j():boolean");
    }

    public final boolean k() {
        return this.f12850p != null;
    }

    public final int l(WG wg) {
        f();
        if ("audio/raw".equals(wg.f12553m)) {
            int i6 = wg.E;
            if (!So.c(i6)) {
                C0564w.o(i6, "Invalid PCM encoding: ", "DefaultAudioSink");
                return 0;
            } else if (i6 != 2) {
                return 1;
            } else {
                return 2;
            }
        } else if (this.f12851q.a(wg, this.f12854t) != null) {
            return 2;
        } else {
            return 0;
        }
    }

    /* JADX WARNING: type inference failed for: r10v7, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    public final void o(WG wg, int[] iArr) {
        C1952ye yeVar;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int u6;
        int t4;
        WG wg2 = wg;
        f();
        boolean equals = "audio/raw".equals(wg2.f12553m);
        int i16 = 2;
        int i17 = wg2.f12536D;
        if (equals) {
            int i18 = wg2.E;
            C7.V(So.c(i18));
            int o6 = So.o(i18);
            int i19 = wg2.f12535C;
            i8 = o6 * i19;
            ? gu = new Gu(4);
            gu.c(this.f12839d);
            C1120ff[] ffVarArr = (C1120ff[]) this.f12834X.f16344t;
            J7.B(2, ffVarArr);
            gu.e(2);
            System.arraycopy(ffVarArr, 0, gu.f9801a, gu.f9802b, 2);
            gu.f9802b += 2;
            C1952ye yeVar2 = new C1952ye(gu.f());
            if (yeVar2.equals(this.f12849o)) {
                yeVar2 = this.f12849o;
            }
            int i20 = wg2.f12537F;
            C1025dF dFVar = this.f12838c;
            dFVar.f13863i = i20;
            dFVar.j = wg2.f12538G;
            this.f12837b.f11958i = iArr;
            try {
                C0753Ie a6 = yeVar2.a(new C0753Ie(i17, i19, i18));
                int i21 = a6.f10284b;
                i7 = So.n(i21);
                i6 = a6.f10285c;
                int o7 = So.o(i6) * i21;
                i17 = a6.f10283a;
                i9 = o7;
                yeVar = yeVar2;
                i16 = 0;
            } catch (C0830Te e4) {
                throw new OE(e4, wg2);
            }
        } else {
            C1952ye yeVar3 = new C1952ye(C0960bv.f13573v);
            LE le = LE.f10665d;
            Pair a7 = this.f12851q.a(wg2, this.f12854t);
            if (a7 != null) {
                i6 = ((Integer) a7.first).intValue();
                i7 = ((Integer) a7.second).intValue();
                yeVar = yeVar3;
                i9 = -1;
                i8 = -1;
            } else {
                throw new OE("Unable to configure passthrough for: ".concat(String.valueOf(wg2)), wg2);
            }
        }
        if (i6 == 0) {
            throw new OE("Invalid output encoding (mode=" + i16 + ") for: " + String.valueOf(wg2), wg2);
        } else if (i7 != 0) {
            boolean equals2 = "audio/vnd.dts.hd;profile=lbr".equals(wg2.f12553m);
            int i22 = wg2.f12550i;
            if (equals2 && i22 == -1) {
                i22 = 768000;
            }
            int minBufferSize = AudioTrack.getMinBufferSize(i17, i7, i6);
            if (minBufferSize != -2) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.k0(z3);
            if (i9 != -1) {
                i10 = i9;
            } else {
                i10 = 1;
            }
            int i23 = 250000;
            if (i16 != 0) {
                if (i16 != 1) {
                    if (i6 == 5) {
                        i23 = 500000;
                    } else if (i6 == 8) {
                        i23 = 1000000;
                        i6 = 8;
                    }
                    if (i22 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        t4 = J7.t(i22, 8);
                    } else {
                        t4 = I7.t(i6);
                    }
                    i12 = i17;
                    i15 = i10;
                    u6 = J7.u((((long) i23) * ((long) t4)) / 1000000);
                } else {
                    i12 = i17;
                    i15 = i10;
                    u6 = J7.u((((long) I7.t(i6)) * 50000000) / 1000000);
                }
                i11 = i9;
                i13 = u6;
                i14 = i15;
            } else {
                i12 = i17;
                long j5 = (long) i12;
                i14 = i10;
                i11 = i9;
                long j6 = (long) i14;
                int u7 = J7.u(((((long) 250000) * j5) * j6) / 1000000);
                int u8 = J7.u(((((long) 750000) * j5) * j6) / 1000000);
                int i24 = So.f11890a;
                i13 = Math.max(u7, Math.min(minBufferSize * 4, u8));
            }
            this.f12830S = false;
            UE ue = new UE(wg, i8, i16, i11, i12, i7, i6, (((Math.max(minBufferSize, (int) ((double) i13)) + i14) - 1) / i14) * i14, yeVar);
            if (k()) {
                this.f12847m = ue;
            } else {
                this.f12848n = ue;
            }
        } else {
            throw new OE("Invalid output channel config (mode=" + i16 + ") for: " + String.valueOf(wg2), wg2);
        }
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public final void p() {
        C1663rx rxVar;
        if (k()) {
            this.f12859y = 0;
            this.f12860z = 0;
            this.f12814A = 0;
            this.f12815B = 0;
            this.f12816C = 0;
            this.f12856v = new VE(this.f12857w, 0, 0);
            this.f12818F = 0;
            this.f12855u = null;
            this.f12842g.clear();
            this.f12820H = null;
            this.I = 0;
            this.f12821J = null;
            this.f12823L = false;
            this.f12822K = false;
            this.f12824M = false;
            this.f12838c.f13868o = 0;
            C1952ye yeVar = this.f12848n.f12168i;
            this.f12849o = yeVar;
            yeVar.b();
            AudioTrack audioTrack = this.f12841f.f11797c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f12850p.pause();
            }
            if (m(this.f12850p)) {
                C1663rx rxVar2 = this.f12843h;
                rxVar2.getClass();
                this.f12850p.unregisterStreamEventCallback((XE) rxVar2.f16342r);
                ((Handler) rxVar2.f16344t).removeCallbacksAndMessages((Object) null);
            }
            NE a6 = this.f12848n.a();
            UE ue = this.f12847m;
            if (ue != null) {
                this.f12848n = ue;
                this.f12847m = null;
            }
            SE se = this.f12841f;
            se.j = 0;
            se.f11814u = 0;
            se.f11813t = 0;
            se.f11804k = 0;
            se.f11791A = 0;
            se.f11794D = 0;
            se.f11803i = false;
            se.f11797c = null;
            se.f11799e = null;
            if (So.f11890a >= 24 && (rxVar = this.f12853s) != null) {
                WE we = (WE) rxVar.f16343s;
                we.getClass();
                ((AudioTrack) rxVar.f16344t).removeOnRoutingChangedListener(we);
                rxVar.f16343s = null;
                this.f12853s = null;
            }
            AudioTrack audioTrack2 = this.f12850p;
            Wt wt = this.f12846l;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f12811Z) {
                try {
                    if (f12812a0 == null) {
                        f12812a0 = Executors.newSingleThreadScheduledExecutor(new Object());
                    }
                    f12813b0++;
                    f12812a0.schedule(new H0(audioTrack2, wt, handler, a6, 24), 20, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.f12850p = null;
        }
        y yVar = this.j;
        yVar.f4600t = null;
        yVar.f4598r = -9223372036854775807L;
        yVar.f4599s = -9223372036854775807L;
        y yVar2 = this.f12844i;
        yVar2.f4600t = null;
        yVar2.f4598r = -9223372036854775807L;
        yVar2.f4599s = -9223372036854775807L;
        this.U = 0;
        this.f12832V = 0;
        Handler handler2 = this.f12833W;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
    }

    public final void q() {
        this.f12825N = true;
        if (k()) {
            SE se = this.f12841f;
            if (se.f11815v != -9223372036854775807L) {
                se.E.getClass();
                se.f11815v = So.t(SystemClock.elapsedRealtime());
            }
            RE re = se.f11799e;
            re.getClass();
            re.a(0);
            this.f12850p.play();
        }
    }

    public final void r() {
        p();
        C0960bv bvVar = this.f12839d;
        int i6 = bvVar.f13575u;
        for (int i7 = 0; i7 < i6; i7++) {
            ((C1120ff) bvVar.get(i7)).c();
        }
        C0960bv bvVar2 = this.f12840e;
        int i8 = bvVar2.f13575u;
        for (int i9 = 0; i9 < i8; i9++) {
            ((C1120ff) bvVar2.get(i9)).c();
        }
        C1952ye yeVar = this.f12849o;
        if (yeVar != null) {
            int i10 = 0;
            while (true) {
                C0960bv bvVar3 = yeVar.f17771a;
                if (i10 >= bvVar3.f13575u) {
                    break;
                }
                C1120ff ffVar = (C1120ff) bvVar3.get(i10);
                ffVar.j();
                ffVar.c();
                i10++;
            }
            yeVar.f17773c = new ByteBuffer[0];
            C0753Ie ie = C0753Ie.f10282e;
            yeVar.f17774d = false;
        }
        this.f12825N = false;
        this.f12830S = false;
    }

    /* JADX WARNING: type inference failed for: r6v135, types: [com.google.android.gms.internal.ads.rx, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v146, types: [com.google.android.gms.internal.ads.rx, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02c5, code lost:
        r19 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x02e0, code lost:
        r19 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x02e4, code lost:
        r19 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x03ba, code lost:
        if (((r4.get(r4.position() + 5) & 248) >> 3) <= 10) goto L_0x03e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x03ca, code lost:
        if (((r4.get(r4.position() + 4) & 192) >> 6) != 3) goto L_0x03ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x03cc, code lost:
        r7 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x03ce, code lost:
        r7 = (r4.get(r4.position() + 4) & 48) >> 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x03dc, code lost:
        r6 = com.google.android.gms.internal.ads.Ih.f10314b[r7] * 256;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x03e4, code lost:
        r6 = 1536;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x04d9, code lost:
        if (r6 != 0) goto L_0x04df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0094, code lost:
        if (android.os.SystemClock.elapsedRealtime() < r12.f4599s) goto L_0x0096;
     */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0281  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x03a2  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x057c  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x0589  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x0590  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x05c6 A[Catch:{ PE -> 0x00a9, PE -> 0x0115 }] */
    /* JADX WARNING: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x009c A[SYNTHETIC, Splitter:B:51:0x009c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean s(long r32, java.nio.ByteBuffer r34, int r35) {
        /*
            r31 = this;
            r1 = r31
            r2 = r32
            r4 = r34
            r5 = r35
            java.nio.ByteBuffer r0 = r1.f12820H
            r10 = 1
            if (r0 == 0) goto L_0x000f
            if (r4 != r0) goto L_0x0011
        L_0x000f:
            r0 = r10
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            com.google.android.gms.internal.ads.C7.V(r0)
            com.google.android.gms.internal.ads.UE r0 = r1.f12847m
            r11 = 0
            if (r0 == 0) goto L_0x006a
            boolean r0 = r1.j()
            if (r0 != 0) goto L_0x0024
        L_0x0020:
            r18 = 0
            goto L_0x05bb
        L_0x0024:
            com.google.android.gms.internal.ads.UE r0 = r1.f12847m
            com.google.android.gms.internal.ads.UE r12 = r1.f12848n
            int r13 = r12.f12162c
            int r14 = r0.f12162c
            if (r13 != r14) goto L_0x005a
            int r13 = r12.f12166g
            int r14 = r0.f12166g
            if (r13 != r14) goto L_0x005a
            int r13 = r12.f12164e
            int r14 = r0.f12164e
            if (r13 != r14) goto L_0x005a
            int r13 = r12.f12165f
            int r14 = r0.f12165f
            if (r13 != r14) goto L_0x005a
            int r12 = r12.f12163d
            int r13 = r0.f12163d
            if (r12 != r13) goto L_0x005a
            r1.f12848n = r0
            r1.f12847m = r11
            android.media.AudioTrack r0 = r1.f12850p
            if (r0 == 0) goto L_0x0067
            boolean r0 = m(r0)
            if (r0 == 0) goto L_0x0067
            com.google.android.gms.internal.ads.UE r0 = r1.f12848n
            r0.getClass()
            goto L_0x0067
        L_0x005a:
            r1.g()
            boolean r0 = r1.t()
            if (r0 == 0) goto L_0x0064
            goto L_0x0020
        L_0x0064:
            r1.p()
        L_0x0067:
            r31.d(r32)
        L_0x006a:
            boolean r0 = r1.k()
            P1.y r12 = r1.f12844i
            if (r0 == 0) goto L_0x0077
            r6 = r11
            r16 = 5
            goto L_0x01ff
        L_0x0077:
            java.lang.Object r0 = r12.f4600t     // Catch:{ PE -> 0x0115 }
            java.lang.Exception r0 = (java.lang.Exception) r0     // Catch:{ PE -> 0x0115 }
            if (r0 != 0) goto L_0x007e
            goto L_0x0098
        L_0x007e:
            java.lang.Object r15 = f12811Z     // Catch:{ PE -> 0x0115 }
            monitor-enter(r15)     // Catch:{ PE -> 0x0115 }
            int r0 = f12813b0     // Catch:{ all -> 0x05c9 }
            if (r0 <= 0) goto L_0x0087
            r0 = r10
            goto L_0x0088
        L_0x0087:
            r0 = 0
        L_0x0088:
            monitor-exit(r15)     // Catch:{ all -> 0x05c9 }
            if (r0 == 0) goto L_0x008c
            goto L_0x0096
        L_0x008c:
            long r15 = android.os.SystemClock.elapsedRealtime()     // Catch:{ PE -> 0x0115 }
            long r8 = r12.f4599s     // Catch:{ PE -> 0x0115 }
            int r0 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x0098
        L_0x0096:
            r0 = r10
            goto L_0x0099
        L_0x0098:
            r0 = 0
        L_0x0099:
            if (r0 == 0) goto L_0x009c
            goto L_0x0020
        L_0x009c:
            com.google.android.gms.internal.ads.UE r0 = r1.f12848n     // Catch:{ PE -> 0x00a9 }
            if (r0 == 0) goto L_0x00ac
            android.media.AudioTrack r0 = r1.c(r0)     // Catch:{ PE -> 0x00a9 }
            r29 = r11
            r16 = 5
            goto L_0x00eb
        L_0x00a9:
            r0 = move-exception
            r8 = r0
            goto L_0x00ad
        L_0x00ac:
            throw r11     // Catch:{ PE -> 0x00a9 }
        L_0x00ad:
            com.google.android.gms.internal.ads.UE r0 = r1.f12848n     // Catch:{ PE -> 0x0115 }
            int r9 = r0.f12167h     // Catch:{ PE -> 0x0115 }
            r15 = 1000000(0xf4240, float:1.401298E-39)
            if (r9 <= r15) goto L_0x05c0
            com.google.android.gms.internal.ads.UE r19 = new com.google.android.gms.internal.ads.UE     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.WG r9 = r0.f12160a     // Catch:{ PE -> 0x0115 }
            int r15 = r0.f12161b     // Catch:{ PE -> 0x0115 }
            r16 = 5
            int r6 = r0.f12162c     // Catch:{ PE -> 0x0115 }
            r29 = r11
            int r11 = r0.f12163d     // Catch:{ PE -> 0x0115 }
            int r7 = r0.f12164e     // Catch:{ PE -> 0x0115 }
            int r13 = r0.f12165f     // Catch:{ PE -> 0x0115 }
            int r14 = r0.f12166g     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.ye r0 = r0.f12168i     // Catch:{ PE -> 0x0115 }
            r27 = 1000000(0xf4240, float:1.401298E-39)
            r28 = r0
            r22 = r6
            r24 = r7
            r20 = r9
            r23 = r11
            r25 = r13
            r26 = r14
            r21 = r15
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28)     // Catch:{ PE -> 0x0115 }
            r0 = r19
            android.media.AudioTrack r6 = r1.c(r0)     // Catch:{ PE -> 0x05bc }
            r1.f12848n = r0     // Catch:{ PE -> 0x05bc }
            r0 = r6
        L_0x00eb:
            r1.f12850p = r0     // Catch:{ PE -> 0x0115 }
            boolean r0 = m(r0)     // Catch:{ PE -> 0x0115 }
            if (r0 == 0) goto L_0x0132
            android.media.AudioTrack r0 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.rx r6 = r1.f12843h     // Catch:{ PE -> 0x0115 }
            if (r6 != 0) goto L_0x0118
            com.google.android.gms.internal.ads.rx r6 = new com.google.android.gms.internal.ads.rx     // Catch:{ PE -> 0x0115 }
            r6.<init>()     // Catch:{ PE -> 0x0115 }
            r6.f16343s = r1     // Catch:{ PE -> 0x0115 }
            android.os.Handler r7 = new android.os.Handler     // Catch:{ PE -> 0x0115 }
            android.os.Looper r8 = android.os.Looper.myLooper()     // Catch:{ PE -> 0x0115 }
            r7.<init>(r8)     // Catch:{ PE -> 0x0115 }
            r6.f16344t = r7     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.XE r7 = new com.google.android.gms.internal.ads.XE     // Catch:{ PE -> 0x0115 }
            r7.<init>(r6)     // Catch:{ PE -> 0x0115 }
            r6.f16342r = r7     // Catch:{ PE -> 0x0115 }
            r1.f12843h = r6     // Catch:{ PE -> 0x0115 }
            goto L_0x0118
        L_0x0115:
            r0 = move-exception
            goto L_0x05cc
        L_0x0118:
            com.google.android.gms.internal.ads.rx r6 = r1.f12843h     // Catch:{ PE -> 0x0115 }
            java.lang.Object r7 = r6.f16344t     // Catch:{ PE -> 0x0115 }
            android.os.Handler r7 = (android.os.Handler) r7     // Catch:{ PE -> 0x0115 }
            java.util.Objects.requireNonNull(r7)     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.u3 r8 = new com.google.android.gms.internal.ads.u3     // Catch:{ PE -> 0x0115 }
            r8.<init>(r7, r10)     // Catch:{ PE -> 0x0115 }
            java.lang.Object r6 = r6.f16342r     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.XE r6 = (com.google.android.gms.internal.ads.XE) r6     // Catch:{ PE -> 0x0115 }
            r0.registerStreamEventCallback(r8, r6)     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.UE r0 = r1.f12848n     // Catch:{ PE -> 0x0115 }
            r0.getClass()     // Catch:{ PE -> 0x0115 }
        L_0x0132:
            int r0 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ PE -> 0x0115 }
            r6 = 31
            if (r0 < r6) goto L_0x0159
            com.google.android.gms.internal.ads.GE r6 = r1.f12845k     // Catch:{ PE -> 0x0115 }
            if (r6 == 0) goto L_0x0159
            android.media.AudioTrack r7 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            monitor-enter(r6)     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.Wt r8 = r6.f9728b     // Catch:{ all -> 0x0156 }
            if (r8 == 0) goto L_0x0155
            java.lang.Object r8 = r8.f12653r     // Catch:{ all -> 0x0156 }
            android.media.metrics.LogSessionId r8 = (android.media.metrics.LogSessionId) r8     // Catch:{ all -> 0x0156 }
            monitor-exit(r6)     // Catch:{ PE -> 0x0115 }
            android.media.metrics.LogSessionId unused = android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE     // Catch:{ PE -> 0x0115 }
            boolean r6 = r8.equals(android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE)     // Catch:{ PE -> 0x0115 }
            if (r6 != 0) goto L_0x0159
            r7.setLogSessionId(r8)     // Catch:{ PE -> 0x0115 }
            goto L_0x0159
        L_0x0155:
            throw r29     // Catch:{ all -> 0x0156 }
        L_0x0156:
            r0 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0156 }
            throw r0     // Catch:{ PE -> 0x0115 }
        L_0x0159:
            android.media.AudioTrack r6 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            int r6 = r6.getAudioSessionId()     // Catch:{ PE -> 0x0115 }
            r1.f12826O = r6     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.SE r6 = r1.f12841f     // Catch:{ PE -> 0x0115 }
            android.media.AudioTrack r7 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.UE r8 = r1.f12848n     // Catch:{ PE -> 0x0115 }
            int r9 = r8.f12162c     // Catch:{ PE -> 0x0115 }
            r11 = 2
            if (r9 != r11) goto L_0x016f
            r21 = r10
            goto L_0x0171
        L_0x016f:
            r21 = 0
        L_0x0171:
            int r9 = r8.f12166g     // Catch:{ PE -> 0x0115 }
            int r11 = r8.f12163d     // Catch:{ PE -> 0x0115 }
            int r8 = r8.f12167h     // Catch:{ PE -> 0x0115 }
            r19 = r6
            r20 = r7
            r24 = r8
            r22 = r9
            r23 = r11
            r19.b(r20, r21, r22, r23, r24)     // Catch:{ PE -> 0x0115 }
            boolean r6 = r1.k()     // Catch:{ PE -> 0x0115 }
            if (r6 == 0) goto L_0x0191
            android.media.AudioTrack r6 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            float r7 = r1.f12819G     // Catch:{ PE -> 0x0115 }
            r6.setVolume(r7)     // Catch:{ PE -> 0x0115 }
        L_0x0191:
            com.google.android.gms.internal.ads.oq r6 = r1.f12827P     // Catch:{ PE -> 0x0115 }
            r6.getClass()     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.iq r6 = r1.f12828Q     // Catch:{ PE -> 0x0115 }
            if (r6 == 0) goto L_0x01b0
            android.media.AudioTrack r7 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            java.lang.Object r6 = r6.f14604s     // Catch:{ PE -> 0x0115 }
            android.media.AudioDeviceInfo r6 = (android.media.AudioDeviceInfo) r6     // Catch:{ PE -> 0x0115 }
            r7.setPreferredDevice(r6)     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.Yb r6 = r1.f12852r     // Catch:{ PE -> 0x0115 }
            if (r6 == 0) goto L_0x01b0
            com.google.android.gms.internal.ads.iq r7 = r1.f12828Q     // Catch:{ PE -> 0x0115 }
            java.lang.Object r7 = r7.f14604s     // Catch:{ PE -> 0x0115 }
            android.media.AudioDeviceInfo r7 = (android.media.AudioDeviceInfo) r7     // Catch:{ PE -> 0x0115 }
            r6.h(r7)     // Catch:{ PE -> 0x0115 }
        L_0x01b0:
            r6 = 24
            if (r0 < r6) goto L_0x01dc
            com.google.android.gms.internal.ads.Yb r0 = r1.f12852r     // Catch:{ PE -> 0x0115 }
            if (r0 == 0) goto L_0x01dc
            com.google.android.gms.internal.ads.rx r6 = new com.google.android.gms.internal.ads.rx     // Catch:{ PE -> 0x0115 }
            android.media.AudioTrack r7 = r1.f12850p     // Catch:{ PE -> 0x0115 }
            r6.<init>()     // Catch:{ PE -> 0x0115 }
            r6.f16344t = r7     // Catch:{ PE -> 0x0115 }
            r6.f16342r = r0     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.WE r0 = new com.google.android.gms.internal.ads.WE     // Catch:{ PE -> 0x0115 }
            r0.<init>(r6)     // Catch:{ PE -> 0x0115 }
            r6.f16343s = r0     // Catch:{ PE -> 0x0115 }
            android.os.Handler r0 = new android.os.Handler     // Catch:{ PE -> 0x0115 }
            android.os.Looper r8 = android.os.Looper.myLooper()     // Catch:{ PE -> 0x0115 }
            r0.<init>(r8)     // Catch:{ PE -> 0x0115 }
            java.lang.Object r8 = r6.f16343s     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.WE r8 = (com.google.android.gms.internal.ads.WE) r8     // Catch:{ PE -> 0x0115 }
            r7.addOnRoutingChangedListener(r8, r0)     // Catch:{ PE -> 0x0115 }
            r1.f12853s = r6     // Catch:{ PE -> 0x0115 }
        L_0x01dc:
            r1.E = r10     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.Wt r0 = r1.f12846l     // Catch:{ PE -> 0x0115 }
            if (r0 == 0) goto L_0x01fd
            com.google.android.gms.internal.ads.UE r6 = r1.f12848n     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.NE r6 = r6.a()     // Catch:{ PE -> 0x0115 }
            java.lang.Object r0 = r0.f12653r     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.aF r0 = (com.google.android.gms.internal.ads.C0891aF) r0     // Catch:{ PE -> 0x0115 }
            com.google.android.gms.internal.ads.br r0 = r0.f13224R0     // Catch:{ PE -> 0x0115 }
            java.lang.Object r7 = r0.f13568s     // Catch:{ PE -> 0x0115 }
            android.os.Handler r7 = (android.os.Handler) r7     // Catch:{ PE -> 0x0115 }
            if (r7 == 0) goto L_0x01fd
            com.google.android.gms.internal.ads.ME r8 = new com.google.android.gms.internal.ads.ME     // Catch:{ PE -> 0x0115 }
            r9 = 3
            r8.<init>(r0, r6, r9)     // Catch:{ PE -> 0x0115 }
            r7.post(r8)     // Catch:{ PE -> 0x0115 }
        L_0x01fd:
            r6 = r29
        L_0x01ff:
            r12.f4600t = r6
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12.f4598r = r6
            r12.f4599s = r6
            boolean r0 = r1.E
            r8 = 0
            if (r0 == 0) goto L_0x0225
            long r11 = java.lang.Math.max(r8, r2)
            r1.f12818F = r11
            r11 = 0
            r1.f12817D = r11
            r1.E = r11
            r31.d(r32)
            boolean r0 = r1.f12825N
            if (r0 == 0) goto L_0x0225
            r1.q()
        L_0x0225:
            long r11 = r1.b()
            com.google.android.gms.internal.ads.SE r0 = r1.f12841f
            android.media.AudioTrack r13 = r0.f11797c
            r13.getClass()
            int r13 = r13.getPlayState()
            boolean r14 = r0.f11807n
            boolean r11 = r0.c(r11)
            r0.f11807n = r11
            if (r14 == 0) goto L_0x027b
            if (r11 != 0) goto L_0x027b
            if (r13 == r10) goto L_0x027b
            int r11 = r0.f11798d
            long r12 = r0.f11801g
            long r22 = com.google.android.gms.internal.ads.So.w(r12)
            com.google.android.gms.internal.ads.sr r12 = r0.f11795a
            java.lang.Object r12 = r12.f16645s
            com.google.android.gms.internal.ads.YE r12 = (com.google.android.gms.internal.ads.YE) r12
            com.google.android.gms.internal.ads.Wt r13 = r12.f12846l
            if (r13 == 0) goto L_0x027b
            long r13 = android.os.SystemClock.elapsedRealtime()
            r26 = r6
            long r6 = r12.f12829R
            long r24 = r13 - r6
            com.google.android.gms.internal.ads.Wt r6 = r12.f12846l
            java.lang.Object r6 = r6.f12653r
            com.google.android.gms.internal.ads.aF r6 = (com.google.android.gms.internal.ads.C0891aF) r6
            com.google.android.gms.internal.ads.br r6 = r6.f13224R0
            java.lang.Object r7 = r6.f13568s
            android.os.Handler r7 = (android.os.Handler) r7
            if (r7 == 0) goto L_0x027d
            com.google.android.gms.internal.ads.ME r19 = new com.google.android.gms.internal.ads.ME
            r20 = r6
            r21 = r11
            r19.<init>((com.google.android.gms.internal.ads.C0956br) r20, (int) r21, (long) r22, (long) r24)
            r6 = r19
            r7.post(r6)
            goto L_0x027d
        L_0x027b:
            r26 = r6
        L_0x027d:
            java.nio.ByteBuffer r6 = r1.f12820H
            if (r6 != 0) goto L_0x057c
            java.nio.ByteOrder r6 = r4.order()
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r6 != r7) goto L_0x028b
            r6 = r10
            goto L_0x028c
        L_0x028b:
            r6 = 0
        L_0x028c:
            com.google.android.gms.internal.ads.C7.V(r6)
            boolean r6 = r4.hasRemaining()
            if (r6 != 0) goto L_0x0297
            goto L_0x04dc
        L_0x0297:
            com.google.android.gms.internal.ads.UE r6 = r1.f12848n
            int r7 = r6.f12162c
            if (r7 == 0) goto L_0x04dd
            int r7 = r1.f12816C
            if (r7 != 0) goto L_0x04dd
            int r6 = r6.f12166g
            r7 = 20
            if (r6 == r7) goto L_0x0472
            r7 = 30
            r11 = -2
            r12 = 1024(0x400, float:1.435E-42)
            r13 = -1
            if (r6 == r7) goto L_0x03a8
            r7 = 10
            switch(r6) {
                case 5: goto L_0x02c5;
                case 6: goto L_0x02c5;
                case 7: goto L_0x03a8;
                case 8: goto L_0x03a8;
                case 9: goto L_0x0356;
                case 10: goto L_0x02e4;
                case 11: goto L_0x0350;
                case 12: goto L_0x0350;
                default: goto L_0x02b4;
            }
        L_0x02b4:
            r14 = 16
            switch(r6) {
                case 14: goto L_0x02ec;
                case 15: goto L_0x02e9;
                case 16: goto L_0x02e4;
                case 17: goto L_0x02c9;
                case 18: goto L_0x02c5;
                default: goto L_0x02b9;
            }
        L_0x02b9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected audio encoding: "
            java.lang.String r2 = n.C2477s.c(r6, r2)
            r0.<init>(r2)
            throw r0
        L_0x02c5:
            r19 = r8
            goto L_0x03ac
        L_0x02c9:
            byte[] r6 = new byte[r14]
            int r7 = r4.position()
            r4.get(r6)
            r4.position(r7)
            com.google.android.gms.internal.ads.e0 r7 = new com.google.android.gms.internal.ads.e0
            r7.<init>(r14, r6)
            com.google.android.gms.internal.ads.b r6 = com.google.android.gms.internal.ads.C1766uB.g(r7)
            int r6 = r6.f13335c
        L_0x02e0:
            r19 = r8
            goto L_0x04d7
        L_0x02e4:
            r19 = r8
        L_0x02e6:
            r6 = r12
            goto L_0x04d7
        L_0x02e9:
            r6 = 512(0x200, float:7.175E-43)
            goto L_0x02e0
        L_0x02ec:
            int r6 = r4.position()
            int r7 = r4.limit()
            int r7 = r7 + -10
            r12 = r6
        L_0x02f7:
            if (r12 > r7) goto L_0x031d
            int r15 = r12 + 4
            int r16 = com.google.android.gms.internal.ads.So.f11890a
            int r15 = r4.getInt(r15)
            r19 = r8
            java.nio.ByteOrder r8 = r4.order()
            java.nio.ByteOrder r9 = java.nio.ByteOrder.BIG_ENDIAN
            if (r8 != r9) goto L_0x030c
            goto L_0x0310
        L_0x030c:
            int r15 = java.lang.Integer.reverseBytes(r15)
        L_0x0310:
            r8 = r15 & -2
            r9 = -126718022(0xfffffffff8726fba, float:-1.966878E34)
            if (r8 != r9) goto L_0x0319
            int r12 = r12 - r6
            goto L_0x0320
        L_0x0319:
            int r12 = r12 + r10
            r8 = r19
            goto L_0x02f7
        L_0x031d:
            r19 = r8
            r12 = r13
        L_0x0320:
            if (r12 != r13) goto L_0x0325
            r6 = 0
            goto L_0x04d7
        L_0x0325:
            int r6 = r4.position()
            int r6 = r6 + r12
            int r6 = r6 + 7
            byte r6 = r4.get(r6)
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r7 = r4.position()
            int r7 = r7 + r12
            r8 = 187(0xbb, float:2.62E-43)
            if (r6 != r8) goto L_0x033e
            r6 = 9
            goto L_0x0340
        L_0x033e:
            r6 = 8
        L_0x0340:
            int r7 = r7 + r6
            byte r6 = r4.get(r7)
            int r6 = r6 >> 4
            r6 = r6 & 7
            r7 = 40
            int r6 = r7 << r6
            int r6 = r6 * r14
            goto L_0x04d7
        L_0x0350:
            r19 = r8
            r6 = 2048(0x800, float:2.87E-42)
            goto L_0x04d7
        L_0x0356:
            r19 = r8
            int r6 = r4.position()
            int r8 = com.google.android.gms.internal.ads.So.f11890a
            int r6 = r4.getInt(r6)
            java.nio.ByteOrder r8 = r4.order()
            java.nio.ByteOrder r9 = java.nio.ByteOrder.BIG_ENDIAN
            if (r8 != r9) goto L_0x036b
            goto L_0x036f
        L_0x036b:
            int r6 = java.lang.Integer.reverseBytes(r6)
        L_0x036f:
            r8 = -2097152(0xffffffffffe00000, float:NaN)
            r9 = r6 & r8
            if (r9 != r8) goto L_0x039d
            int r8 = r6 >>> 19
            r9 = 3
            r8 = r8 & r9
            if (r8 == r10) goto L_0x039d
            int r11 = r6 >>> 17
            r11 = r11 & r9
            if (r11 == 0) goto L_0x039d
            int r12 = r6 >>> 12
            int r6 = r6 >>> r7
            r6 = r6 & r9
            r7 = 15
            r12 = r12 & r7
            if (r12 == 0) goto L_0x039d
            if (r12 == r7) goto L_0x039d
            if (r6 == r9) goto L_0x039d
            r6 = 1152(0x480, float:1.614E-42)
            if (r11 == r10) goto L_0x0397
            r7 = 2
            if (r11 == r7) goto L_0x039e
            r6 = 384(0x180, float:5.38E-43)
            goto L_0x039e
        L_0x0397:
            if (r8 != r9) goto L_0x039a
            goto L_0x039e
        L_0x039a:
            r6 = 576(0x240, float:8.07E-43)
            goto L_0x039e
        L_0x039d:
            r6 = r13
        L_0x039e:
            if (r6 == r13) goto L_0x03a2
            goto L_0x04d7
        L_0x03a2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x03a8:
            r19 = r8
            r6 = 0
            goto L_0x03e8
        L_0x03ac:
            int r6 = r4.position()
            int r6 = r6 + 5
            byte r6 = r4.get(r6)
            r6 = r6 & 248(0xf8, float:3.48E-43)
            r9 = 3
            int r6 = r6 >> r9
            if (r6 <= r7) goto L_0x03e4
            int r6 = r4.position()
            int r6 = r6 + 4
            byte r6 = r4.get(r6)
            r6 = r6 & 192(0xc0, float:2.69E-43)
            int r6 = r6 >> 6
            if (r6 != r9) goto L_0x03ce
            r7 = r9
            goto L_0x03dc
        L_0x03ce:
            int r6 = r4.position()
            int r6 = r6 + 4
            byte r6 = r4.get(r6)
            r6 = r6 & 48
            int r7 = r6 >> 4
        L_0x03dc:
            int[] r6 = com.google.android.gms.internal.ads.Ih.f10314b
            r6 = r6[r7]
            int r6 = r6 * 256
            goto L_0x04d7
        L_0x03e4:
            r6 = 1536(0x600, float:2.152E-42)
            goto L_0x04d7
        L_0x03e8:
            int r7 = r4.getInt(r6)
            r8 = -233094848(0xfffffffff21b4140, float:-3.0751398E30)
            if (r7 == r8) goto L_0x02e6
            int r7 = r4.getInt(r6)
            r8 = -398277519(0xffffffffe842c471, float:-3.6790512E24)
            if (r7 != r8) goto L_0x03fc
            goto L_0x02e6
        L_0x03fc:
            int r7 = r4.getInt(r6)
            r6 = 622876772(0x25205864, float:1.3907736E-16)
            if (r7 != r6) goto L_0x0409
            r6 = 4096(0x1000, float:5.74E-42)
            goto L_0x04d7
        L_0x0409:
            int r6 = r4.position()
            byte r7 = r4.get(r6)
            if (r7 == r11) goto L_0x0458
            if (r7 == r13) goto L_0x0445
            r8 = 31
            if (r7 == r8) goto L_0x0430
            int r7 = r6 + 4
            int r6 = r6 + 5
            byte r7 = r4.get(r7)
            r7 = r7 & r10
            int r7 = r7 << 6
            byte r6 = r4.get(r6)
            r6 = r6 & 252(0xfc, float:3.53E-43)
            r30 = 2
        L_0x042c:
            int r6 = r6 >> 2
            r6 = r6 | r7
            goto L_0x046e
        L_0x0430:
            r30 = 2
            int r7 = r6 + 5
            byte r7 = r4.get(r7)
            r7 = r7 & 7
            int r7 = r7 << 4
            int r6 = r6 + 6
            byte r6 = r4.get(r6)
        L_0x0442:
            r6 = r6 & 60
            goto L_0x042c
        L_0x0445:
            r30 = 2
            int r7 = r6 + 4
            byte r7 = r4.get(r7)
            r7 = r7 & 7
            int r7 = r7 << 4
            int r6 = r6 + 7
            byte r6 = r4.get(r6)
            goto L_0x0442
        L_0x0458:
            r30 = 2
            int r7 = r6 + 4
            int r6 = r6 + 5
            byte r6 = r4.get(r6)
            r6 = r6 & r10
            int r6 = r6 << 6
            byte r7 = r4.get(r7)
            r7 = r7 & 252(0xfc, float:3.53E-43)
            int r7 = r7 >> 2
            r6 = r6 | r7
        L_0x046e:
            int r6 = r6 + r10
            int r6 = r6 * 32
            goto L_0x04d7
        L_0x0472:
            r19 = r8
            r6 = r16
            r30 = 2
            byte r6 = r4.get(r6)
            r6 = r6 & 2
            if (r6 != 0) goto L_0x0484
            r6 = 0
        L_0x0481:
            r17 = 26
            goto L_0x04af
        L_0x0484:
            r6 = 26
            byte r7 = r4.get(r6)
            r8 = 28
            r11 = r8
            r9 = 0
        L_0x048e:
            if (r9 >= r7) goto L_0x0499
            int r12 = r9 + 27
            byte r12 = r4.get(r12)
            int r11 = r11 + r12
            int r9 = r9 + r10
            goto L_0x048e
        L_0x0499:
            int r7 = r11 + 26
            byte r6 = r4.get(r7)
            r7 = 0
        L_0x04a0:
            if (r7 >= r6) goto L_0x04ac
            int r9 = r11 + 27
            int r9 = r9 + r7
            byte r9 = r4.get(r9)
            int r8 = r8 + r9
            int r7 = r7 + r10
            goto L_0x04a0
        L_0x04ac:
            int r6 = r11 + r8
            goto L_0x0481
        L_0x04af:
            int r8 = r6 + 26
            byte r7 = r4.get(r8)
            int r7 = r7 + 27
            int r7 = r7 + r6
            byte r6 = r4.get(r7)
            int r8 = r4.limit()
            int r8 = r8 - r7
            if (r8 <= r10) goto L_0x04c9
            int r7 = r7 + r10
            byte r7 = r4.get(r7)
            goto L_0x04ca
        L_0x04c9:
            r7 = 0
        L_0x04ca:
            long r6 = com.google.android.gms.internal.ads.C1554pb.u(r6, r7)
            r8 = 48000(0xbb80, double:2.3715E-319)
            long r6 = r6 * r8
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r6 / r8
            int r6 = (int) r6
        L_0x04d7:
            r1.f12816C = r6
            if (r6 == 0) goto L_0x04dc
            goto L_0x04df
        L_0x04dc:
            return r10
        L_0x04dd:
            r19 = r8
        L_0x04df:
            com.google.android.gms.internal.ads.VE r6 = r1.f12855u
            if (r6 == 0) goto L_0x04f1
            boolean r6 = r1.j()
            if (r6 != 0) goto L_0x04eb
            goto L_0x0020
        L_0x04eb:
            r31.d(r32)
            r6 = 0
            r1.f12855u = r6
        L_0x04f1:
            long r6 = r1.f12818F
            com.google.android.gms.internal.ads.UE r8 = r1.f12848n
            long r11 = r1.a()
            com.google.android.gms.internal.ads.dF r9 = r1.f12838c
            long r13 = r9.f13868o
            long r11 = r11 - r13
            com.google.android.gms.internal.ads.WG r8 = r8.f12160a
            int r8 = r8.f12536D
            long r8 = com.google.android.gms.internal.ads.So.u(r11, r8)
            long r8 = r8 + r6
            boolean r6 = r1.f12817D
            if (r6 != 0) goto L_0x0535
            long r6 = r8 - r2
            long r6 = java.lang.Math.abs(r6)
            r11 = 200000(0x30d40, double:9.8813E-319)
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 <= 0) goto L_0x0535
            com.google.android.gms.internal.ads.Wt r6 = r1.f12846l
            if (r6 == 0) goto L_0x0533
            P0.i r7 = new P0.i
            java.lang.String r11 = "Unexpected audio track timestamp discontinuity: expected "
            java.lang.String r12 = ", got "
            java.lang.StringBuilder r11 = n.C2477s.j(r8, r11, r12)
            r11.append(r2)
            java.lang.String r11 = r11.toString()
            r7.<init>(r11)
            r6.a(r7)
        L_0x0533:
            r1.f12817D = r10
        L_0x0535:
            boolean r6 = r1.f12817D
            if (r6 == 0) goto L_0x055c
            boolean r6 = r1.j()
            if (r6 != 0) goto L_0x0541
            goto L_0x0020
        L_0x0541:
            long r6 = r2 - r8
            long r8 = r1.f12818F
            long r8 = r8 + r6
            r1.f12818F = r8
            r11 = 0
            r1.f12817D = r11
            r31.d(r32)
            com.google.android.gms.internal.ads.Wt r2 = r1.f12846l
            if (r2 == 0) goto L_0x055c
            int r3 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x055c
            java.lang.Object r2 = r2.f12653r
            com.google.android.gms.internal.ads.aF r2 = (com.google.android.gms.internal.ads.C0891aF) r2
            r2.f13232a1 = r10
        L_0x055c:
            com.google.android.gms.internal.ads.UE r2 = r1.f12848n
            int r2 = r2.f12162c
            if (r2 != 0) goto L_0x056d
            long r2 = r1.f12859y
            int r6 = r4.remaining()
            long r6 = (long) r6
            long r2 = r2 + r6
            r1.f12859y = r2
            goto L_0x0577
        L_0x056d:
            long r2 = r1.f12860z
            int r6 = r1.f12816C
            long r6 = (long) r6
            long r8 = (long) r5
            long r6 = r6 * r8
            long r6 = r6 + r2
            r1.f12860z = r6
        L_0x0577:
            r1.f12820H = r4
            r1.I = r5
            goto L_0x057e
        L_0x057c:
            r19 = r8
        L_0x057e:
            r1.h()
            java.nio.ByteBuffer r2 = r1.f12820H
            boolean r2 = r2.hasRemaining()
            if (r2 != 0) goto L_0x0590
            r6 = 0
            r1.f12820H = r6
            r11 = 0
            r1.I = r11
            return r10
        L_0x0590:
            long r2 = r1.b()
            long r4 = r0.f11816w
            int r4 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r4 == 0) goto L_0x0020
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 <= 0) goto L_0x0020
            com.google.android.gms.internal.ads.An r2 = r0.E
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r0.f11816w
            long r2 = r2 - r4
            r4 = 200(0xc8, double:9.9E-322)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0020
            java.lang.String r0 = "DefaultAudioSink"
            java.lang.String r2 = "Resetting stalled audio track"
            com.google.android.gms.internal.ads.Ih.M(r0, r2)
            r1.p()
            return r10
        L_0x05bb:
            return r18
        L_0x05bc:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch:{ PE -> 0x0115 }
        L_0x05c0:
            com.google.android.gms.internal.ads.UE r0 = r1.f12848n     // Catch:{ PE -> 0x0115 }
            int r0 = r0.f12162c     // Catch:{ PE -> 0x0115 }
            if (r0 != r10) goto L_0x05c8
            r1.f12830S = r10     // Catch:{ PE -> 0x0115 }
        L_0x05c8:
            throw r8     // Catch:{ PE -> 0x0115 }
        L_0x05c9:
            r0 = move-exception
            monitor-exit(r15)     // Catch:{ all -> 0x05c9 }
            throw r0     // Catch:{ PE -> 0x0115 }
        L_0x05cc:
            boolean r2 = r0.f11358s
            if (r2 != 0) goto L_0x05d6
            r12.b(r0)
            r18 = 0
            return r18
        L_0x05d6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.YE.s(long, java.nio.ByteBuffer, int):boolean");
    }

    public final boolean t() {
        if (!k()) {
            return false;
        }
        if ((So.f11890a < 29 || !this.f12850p.isOffloadedPlayback() || !this.f12824M) && this.f12841f.c(b())) {
            return true;
        }
        return false;
    }
}

package com.google.android.gms.internal.ads;

import M1.r;
import P1.F;
import P1.K;
import android.content.Context;
import android.net.Uri;
import android.util.SparseBooleanArray;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.Ae  reason: case insensitive filesystem */
public final class C0697Ae implements C1810vB, C1857wE {

    /* renamed from: L  reason: collision with root package name */
    public static final AtomicInteger f8767L = new AtomicInteger(0);

    /* renamed from: M  reason: collision with root package name */
    public static final AtomicInteger f8768M = new AtomicInteger(0);

    /* renamed from: A  reason: collision with root package name */
    public C0815Rd f8769A;

    /* renamed from: B  reason: collision with root package name */
    public int f8770B;

    /* renamed from: C  reason: collision with root package name */
    public int f8771C;

    /* renamed from: D  reason: collision with root package name */
    public long f8772D;
    public final String E;

    /* renamed from: F  reason: collision with root package name */
    public final int f8773F;

    /* renamed from: G  reason: collision with root package name */
    public final Object f8774G = new Object();

    /* renamed from: H  reason: collision with root package name */
    public Integer f8775H;
    public final ArrayList I;

    /* renamed from: J  reason: collision with root package name */
    public volatile C1864we f8776J;

    /* renamed from: K  reason: collision with root package name */
    public final HashSet f8777K = new HashSet();

    /* renamed from: r  reason: collision with root package name */
    public final Context f8778r;

    /* renamed from: s  reason: collision with root package name */
    public final C1820ve f8779s;

    /* renamed from: t  reason: collision with root package name */
    public final MG f8780t;

    /* renamed from: u  reason: collision with root package name */
    public final C0843Vd f8781u;

    /* renamed from: v  reason: collision with root package name */
    public final WeakReference f8782v;

    /* renamed from: w  reason: collision with root package name */
    public final Xs f8783w;

    /* renamed from: x  reason: collision with root package name */
    public C1725tE f8784x;

    /* renamed from: y  reason: collision with root package name */
    public ByteBuffer f8785y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f8786z;

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x010f, code lost:
        if (((java.lang.Boolean) r1.f3038c.a(com.google.android.gms.internal.ads.H7.f9943S1)).booleanValue() == false) goto L_0x0111;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0697Ae(android.content.Context r6, com.google.android.gms.internal.ads.C0843Vd r7, com.google.android.gms.internal.ads.C0767Ke r8, java.lang.Integer r9) {
        /*
            r5 = this;
            r5.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r5.f8774G = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r5.f8777K = r0
            r5.f8778r = r6
            r5.f8781u = r7
            r5.f8775H = r9
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r8)
            r5.f8782v = r9
            com.google.android.gms.internal.ads.ve r9 = new com.google.android.gms.internal.ads.ve
            r9.<init>()
            r5.f8779s = r9
            com.google.android.gms.internal.ads.MG r0 = new com.google.android.gms.internal.ads.MG
            r0.<init>(r6)
            r5.f8780t = r0
            boolean r1 = P1.F.o()
            if (r1 == 0) goto L_0x003f
            java.lang.String r1 = r5.toString()
            java.lang.String r2 = "SimpleExoPlayerAdapter initialize "
            java.lang.String r1 = r2.concat(r1)
            P1.F.m(r1)
        L_0x003f:
            java.util.concurrent.atomic.AtomicInteger r1 = f8767L
            r1.incrementAndGet()
            com.google.android.gms.internal.ads.X4 r1 = new com.google.android.gms.internal.ads.X4
            r2 = 13
            r1.<init>((int) r2, (java.lang.Object) r5)
            com.google.android.gms.internal.ads.ED r2 = new com.google.android.gms.internal.ads.ED
            r2.<init>(r6, r1)
            boolean r1 = r2.f9470q
            r3 = 1
            r1 = r1 ^ r3
            com.google.android.gms.internal.ads.C7.k0(r1)
            com.google.android.gms.internal.ads.mq r1 = new com.google.android.gms.internal.ads.mq
            r4 = 10
            r1.<init>((int) r4, (java.lang.Object) r0)
            r2.f9459e = r1
            boolean r0 = r2.f9470q
            r0 = r0 ^ r3
            com.google.android.gms.internal.ads.C7.k0(r0)
            com.google.android.gms.internal.ads.iq r0 = new com.google.android.gms.internal.ads.iq
            r1 = 8
            r0.<init>(r1, r9)
            r2.f9460f = r0
            boolean r9 = r2.f9470q
            r9 = r9 ^ r3
            com.google.android.gms.internal.ads.C7.k0(r9)
            r2.f9470q = r3
            com.google.android.gms.internal.ads.tE r9 = new com.google.android.gms.internal.ads.tE
            r9.<init>(r2)
            r5.f8784x = r9
            f3.b r0 = r9.f16710u
            r0.a()
            com.google.android.gms.internal.ads.PD r9 = r9.f16709t
            r9.J1(r5)
            r9 = 0
            r5.f8770B = r9
            r0 = 0
            r5.f8772D = r0
            r5.f8771C = r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.I = r0
            r0 = 0
            r5.f8776J = r0
            if (r8 == 0) goto L_0x00a1
            java.lang.String r0 = r8.v()
        L_0x00a1:
            if (r0 != 0) goto L_0x00a6
            com.google.android.gms.internal.ads.Nt r0 = com.google.android.gms.internal.ads.Nt.f11162r
            goto L_0x00ac
        L_0x00a6:
            com.google.android.gms.internal.ads.Vt r1 = new com.google.android.gms.internal.ads.Vt
            r1.<init>(r0)
            r0 = r1
        L_0x00ac:
            java.lang.Object r0 = r0.b()
            java.lang.String r0 = (java.lang.String) r0
            r5.E = r0
            if (r8 == 0) goto L_0x00bb
            int r0 = r8.c()
            goto L_0x00bc
        L_0x00bb:
            r0 = r9
        L_0x00bc:
            r5.f8773F = r0
            com.google.android.gms.internal.ads.Xs r0 = new com.google.android.gms.internal.ads.Xs
            L1.m r1 = L1.m.f2706B
            P1.K r1 = r1.f2710c
            Q1.a r8 = r8.m()
            java.lang.String r8 = r8.f5011r
            java.lang.String r6 = r1.x(r6, r8)
            boolean r8 = r5.f8786z
            if (r8 == 0) goto L_0x00ef
            java.nio.ByteBuffer r8 = r5.f8785y
            int r8 = r8.limit()
            if (r8 <= 0) goto L_0x00ef
            java.nio.ByteBuffer r6 = r5.f8785y
            int r6 = r6.limit()
            byte[] r6 = new byte[r6]
            java.nio.ByteBuffer r7 = r5.f8785y
            r7.get(r6)
            com.google.android.gms.internal.ads.C4 r7 = new com.google.android.gms.internal.ads.C4
            r8 = 1
            r7.<init>(r8, r6)
            goto L_0x0160
        L_0x00ef:
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9993a2
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r8 = r2.a(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0111
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9943S1
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r8 = r1.a(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x0117
        L_0x0111:
            boolean r8 = r7.f12423i
            if (r8 != 0) goto L_0x0116
            goto L_0x0117
        L_0x0116:
            r3 = r9
        L_0x0117:
            boolean r8 = r7.f12425l
            if (r8 == 0) goto L_0x0122
            com.google.android.gms.internal.ads.ze r8 = new com.google.android.gms.internal.ads.ze
            r9 = 0
            r8.<init>(r5, r6, r3, r9)
            goto L_0x0133
        L_0x0122:
            int r8 = r7.f12422h
            if (r8 <= 0) goto L_0x012d
            com.google.android.gms.internal.ads.ze r8 = new com.google.android.gms.internal.ads.ze
            r9 = 1
            r8.<init>(r5, r6, r3, r9)
            goto L_0x0133
        L_0x012d:
            com.google.android.gms.internal.ads.ze r8 = new com.google.android.gms.internal.ads.ze
            r9 = 2
            r8.<init>(r5, r6, r3, r9)
        L_0x0133:
            boolean r6 = r7.f12423i
            if (r6 == 0) goto L_0x0140
            com.google.android.gms.internal.ads.Xi r6 = new com.google.android.gms.internal.ads.Xi
            r7 = 12
            r6.<init>((int) r7, (java.lang.Object) r5, (java.lang.Object) r8)
            r7 = r6
            goto L_0x0141
        L_0x0140:
            r7 = r8
        L_0x0141:
            java.nio.ByteBuffer r6 = r5.f8785y
            if (r6 == 0) goto L_0x0160
            int r6 = r6.limit()
            if (r6 <= 0) goto L_0x0160
            java.nio.ByteBuffer r6 = r5.f8785y
            int r6 = r6.limit()
            byte[] r6 = new byte[r6]
            java.nio.ByteBuffer r8 = r5.f8785y
            r8.get(r6)
            com.google.android.gms.internal.ads.Vb r8 = new com.google.android.gms.internal.ads.Vb
            r9 = 12
            r8.<init>(r9, r7, r6)
            r7 = r8
        L_0x0160:
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.f10061l
            M1.r r8 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r8.f3038c
            java.lang.Object r6 = r8.a(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x017a
            com.google.android.gms.internal.ads.oa r6 = new com.google.android.gms.internal.ads.oa
            r8 = 20
            r6.<init>(r8)
            goto L_0x0181
        L_0x017a:
            com.google.android.gms.internal.ads.oa r6 = new com.google.android.gms.internal.ads.oa
            r8 = 19
            r6.<init>(r8)
        L_0x0181:
            com.google.android.gms.internal.ads.iq r8 = new com.google.android.gms.internal.ads.iq
            r9 = 13
            r8.<init>(r9, r6)
            r0.<init>((com.google.android.gms.internal.ads.Fu) r7, (com.google.android.gms.internal.ads.C1262iq) r8)
            r5.f8783w = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0697Ae.<init>(android.content.Context, com.google.android.gms.internal.ads.Vd, com.google.android.gms.internal.ads.Ke, java.lang.Integer):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: com.google.android.gms.internal.ads.ff[]} */
    /* JADX WARNING: type inference failed for: r6v9, types: [com.google.android.gms.internal.ads.rx, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v1, types: [com.google.android.gms.internal.ads.nf, com.google.android.gms.internal.ads.bF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v1, types: [com.google.android.gms.internal.ads.Ff, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1902xF[] s(com.google.android.gms.internal.ads.C0697Ae r12, android.os.Handler r13, com.google.android.gms.internal.ads.MD r14, com.google.android.gms.internal.ads.MD r15) {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            com.google.android.gms.internal.ads.aF r3 = new com.google.android.gms.internal.ads.aF
            com.google.android.gms.internal.ads.at r4 = new com.google.android.gms.internal.ads.at
            r5 = r4
            android.content.Context r4 = r12.f8778r
            r6 = 4
            r5.<init>(r4, r6)
            boolean r6 = r5.f13322s
            r6 = r6 ^ r2
            com.google.android.gms.internal.ads.C7.k0(r6)
            r5.f13322s = r2
            java.lang.Object r6 = r5.f13324u
            com.google.android.gms.internal.ads.rx r6 = (com.google.android.gms.internal.ads.C1663rx) r6
            if (r6 != 0) goto L_0x0069
            com.google.android.gms.internal.ads.rx r6 = new com.google.android.gms.internal.ads.rx
            com.google.android.gms.internal.ads.ff[] r7 = new com.google.android.gms.internal.ads.C1120ff[r1]
            com.google.android.gms.internal.ads.bF r8 = new com.google.android.gms.internal.ads.bF
            r8.<init>()
            r8.f13433m = r1
            r8.f13435o = r1
            r8.f13436p = r1
            byte[] r9 = com.google.android.gms.internal.ads.So.f11892c
            r8.f13434n = r9
            r8.f13437q = r9
            com.google.android.gms.internal.ads.Ff r9 = new com.google.android.gms.internal.ads.Ff
            r9.<init>()
            r10 = 1065353216(0x3f800000, float:1.0)
            r9.f9634c = r10
            r9.f9635d = r10
            com.google.android.gms.internal.ads.Ie r10 = com.google.android.gms.internal.ads.C0753Ie.f10282e
            r9.f9636e = r10
            r9.f9637f = r10
            r9.f9638g = r10
            r9.f9639h = r10
            java.nio.ByteBuffer r10 = com.google.android.gms.internal.ads.C1120ff.f14163a
            r9.f9641k = r10
            java.nio.ShortBuffer r11 = r10.asShortBuffer()
            r9.f9642l = r11
            r9.f9643m = r10
            r10 = -1
            r9.f9633b = r10
            r6.<init>()
            com.google.android.gms.internal.ads.ff[] r10 = new com.google.android.gms.internal.ads.C1120ff[r0]
            r6.f16344t = r10
            java.lang.System.arraycopy(r7, r1, r10, r1, r1)
            r6.f16342r = r8
            r6.f16343s = r9
            r10[r1] = r8
            r10[r2] = r9
            r5.f13324u = r6
        L_0x0069:
            java.lang.Object r6 = r5.f13325v
            com.google.android.gms.internal.ads.Xr r6 = (com.google.android.gms.internal.ads.Xr) r6
            if (r6 != 0) goto L_0x0078
            com.google.android.gms.internal.ads.Xr r6 = new com.google.android.gms.internal.ads.Xr
            r7 = 9
            r6.<init>((android.content.Context) r4, (int) r7)
            r5.f13325v = r6
        L_0x0078:
            com.google.android.gms.internal.ads.YE r8 = new com.google.android.gms.internal.ads.YE
            r8.<init>(r5)
            com.google.android.gms.internal.ads.ss r5 = new com.google.android.gms.internal.ads.ss
            r5.<init>(r4)
            r6 = r13
            r7 = r15
            r3.<init>(r4, r5, r6, r7, r8)
            com.google.android.gms.internal.ads.at r13 = new com.google.android.gms.internal.ads.at
            android.content.Context r12 = r12.f8778r
            r13.<init>(r12, r2)
            r13.f13324u = r6
            r13.f13325v = r14
            boolean r12 = r13.f13322s
            r12 = r12 ^ r2
            com.google.android.gms.internal.ads.C7.k0(r12)
            java.lang.Object r12 = r13.f13324u
            android.os.Handler r12 = (android.os.Handler) r12
            if (r12 != 0) goto L_0x00a7
            java.lang.Object r14 = r13.f13325v
            com.google.android.gms.internal.ads.MD r14 = (com.google.android.gms.internal.ads.MD) r14
            if (r14 == 0) goto L_0x00a5
            goto L_0x00a7
        L_0x00a5:
            r12 = r2
            goto L_0x00b1
        L_0x00a7:
            if (r12 == 0) goto L_0x00b0
            java.lang.Object r12 = r13.f13325v
            com.google.android.gms.internal.ads.MD r12 = (com.google.android.gms.internal.ads.MD) r12
            if (r12 == 0) goto L_0x00b0
            goto L_0x00a5
        L_0x00b0:
            r12 = r1
        L_0x00b1:
            com.google.android.gms.internal.ads.C7.k0(r12)
            r13.f13322s = r2
            com.google.android.gms.internal.ads.c r12 = new com.google.android.gms.internal.ads.c
            r12.<init>(r13)
            com.google.android.gms.internal.ads.xF[] r13 = new com.google.android.gms.internal.ads.C1902xF[r0]
            r13[r1] = r3
            r13[r2] = r12
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0697Ae.s(com.google.android.gms.internal.ads.Ae, android.os.Handler, com.google.android.gms.internal.ads.MD, com.google.android.gms.internal.ads.MD):com.google.android.gms.internal.ads.xF[]");
    }

    public final void a(C1207he heVar) {
        C0815Rd rd = this.f8769A;
        if (rd != null) {
            rd.b(heVar.f14410a, heVar.f14411b);
        }
    }

    public final void b(DD dd) {
        C0815Rd rd = this.f8769A;
        if (rd != null) {
            rd.f("onPlayerError", dd);
        }
    }

    public final void c(WG wg) {
        C0767Ke ke = (C0767Ke) this.f8782v.get();
        if (((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue() && ke != null) {
            HashMap hashMap = new HashMap();
            String str = wg.f12552l;
            if (str != null) {
                hashMap.put("audioMime", str);
            }
            String str2 = wg.f12553m;
            if (str2 != null) {
                hashMap.put("audioSampleMime", str2);
            }
            String str3 = wg.j;
            if (str3 != null) {
                hashMap.put("audioCodec", str3);
            }
            ke.a("onMetadataEvent", hashMap);
        }
    }

    public final void f(IOException iOException) {
        C0815Rd rd = this.f8769A;
        if (rd == null) {
            return;
        }
        if (this.f8781u.j) {
            rd.d(iOException);
        } else {
            rd.f("onLoadError", iOException);
        }
    }

    public final void finalize() {
        f8767L.decrementAndGet();
        if (F.o()) {
            F.m("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    public final void g(C1703st stVar, Dw dw, boolean z3) {
        if (stVar instanceof C1370lA) {
            synchronized (this.f8774G) {
                this.I.add((C1370lA) stVar);
            }
        } else if (stVar instanceof C1864we) {
            this.f8776J = (C1864we) stVar;
            C0767Ke ke = (C0767Ke) this.f8782v.get();
            if (((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue() && ke != null && this.f8776J.E) {
                HashMap hashMap = new HashMap();
                hashMap.put("gcacheHit", String.valueOf(this.f8776J.f17369G));
                hashMap.put("gcacheDownloaded", String.valueOf(this.f8776J.f17370H));
                K.f4520l.post(new C1575pw(13, ke, hashMap));
            }
        }
    }

    public final void h(WG wg) {
        C0767Ke ke = (C0767Ke) this.f8782v.get();
        if (((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue() && ke != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("frameRate", String.valueOf(wg.f12562v));
            hashMap.put("bitRate", String.valueOf(wg.f12550i));
            hashMap.put("resolution", wg.f12560t + "x" + wg.f12561u);
            String str = wg.f12552l;
            if (str != null) {
                hashMap.put("videoMime", str);
            }
            String str2 = wg.f12553m;
            if (str2 != null) {
                hashMap.put("videoSampleMime", str2);
            }
            String str3 = wg.j;
            if (str3 != null) {
                hashMap.put("videoCodec", str3);
            }
            ke.a("onMetadataEvent", hashMap);
        }
    }

    public final /* synthetic */ void i(C1813vE vEVar, TF tf) {
    }

    public final void j(Dw dw, boolean z3, int i6) {
        this.f8770B += i6;
    }

    public final void k0(int i6) {
        this.f8771C += i6;
    }

    public final void n() {
        C0815Rd rd = this.f8769A;
        if (rd != null) {
            rd.z();
        }
    }

    public final long o() {
        if (this.f8776J == null || !this.f8776J.f17368F) {
            synchronized (this.f8774G) {
                while (!this.I.isEmpty()) {
                    long j = this.f8772D;
                    Map b6 = ((C1370lA) this.I.remove(0)).b();
                    long j5 = 0;
                    if (b6 != null) {
                        Iterator it = b6.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (entry != null) {
                                try {
                                    if (!(entry.getKey() == null || !J7.L((CharSequence) entry.getKey(), "content-length") || entry.getValue() == null || ((List) entry.getValue()).get(0) == null)) {
                                        j5 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                        break;
                                    }
                                } catch (NumberFormatException unused) {
                                    continue;
                                }
                            }
                        }
                    }
                    this.f8772D = j + j5;
                }
            }
            return this.f8772D;
        }
        C1864we weVar = this.f8776J;
        if (weVar.f17367D != null) {
            if (weVar.f17372K.get() != -1) {
                return weVar.f17372K.get();
            }
            synchronized (weVar) {
                try {
                    if (weVar.f17371J == null) {
                        weVar.f17371J = C0724Ed.f9481a.b(new V4(3, weVar));
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (weVar.f17371J.isDone()) {
                try {
                    weVar.f17372K.compareAndSet(-1, ((Long) weVar.f17371J.get()).longValue());
                    return weVar.f17372K.get();
                } catch (InterruptedException | ExecutionException unused2) {
                }
            }
        }
        return -1;
    }

    public final void p(Uri[] uriArr, ByteBuffer byteBuffer, boolean z3) {
        Object obj;
        boolean z6;
        int i6;
        Uri[] uriArr2 = uriArr;
        if (this.f8784x != null) {
            this.f8785y = byteBuffer;
            this.f8786z = z3;
            int length = uriArr2.length;
            if (length == 1) {
                obj = r(uriArr2[0]);
            } else {
                DF[] dfArr = new DF[length];
                for (int i7 = 0; i7 < uriArr2.length; i7++) {
                    dfArr[i7] = r(uriArr2[i7]);
                }
                obj = new C1114fG(new C1945yE(14), dfArr);
            }
            C1725tE tEVar = this.f8784x;
            tEVar.f16710u.a();
            PD pd = tEVar.f16709t;
            pd.C1();
            List singletonList = Collections.singletonList(obj);
            pd.C1();
            pd.C1();
            pd.o1(pd.f11346l0);
            pd.D1();
            pd.f11330T++;
            ArrayList arrayList = pd.f11318G;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                for (int i8 = size - 1; i8 >= 0; i8--) {
                    arrayList.remove(i8);
                }
                C1727tG tGVar = pd.f11349p0;
                int[] iArr = tGVar.f16713b;
                int[] iArr2 = new int[(iArr.length - size)];
                int i9 = 0;
                for (int i10 = 0; i10 < iArr.length; i10++) {
                    int i11 = iArr[i10];
                    if (i11 < 0 || i11 >= size) {
                        int i12 = i10 - i9;
                        if (i11 >= 0) {
                            i11 -= size;
                        }
                        iArr2[i12] = i11;
                    } else {
                        i9++;
                    }
                }
                pd.f11349p0 = new C1727tG(iArr2, new Random(tGVar.f16712a.nextLong()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 0; i13 < singletonList.size(); i13++) {
                C1330kE kEVar = new C1330kE((DF) singletonList.get(i13), pd.f11319H);
                arrayList2.add(kEVar);
                arrayList.add(i13, new OD(kEVar.f14806b, kEVar.f14805a));
            }
            pd.f11349p0 = pd.f11349p0.a(arrayList2.size());
            C1594qE qEVar = new C1594qE(arrayList, pd.f11349p0);
            boolean o6 = qEVar.o();
            int i14 = qEVar.f16059d;
            if (o6 || i14 >= 0) {
                int g6 = qEVar.g(false);
                C1374lE v12 = pd.v1(pd.f11346l0, qEVar, pd.t1(qEVar, g6, -9223372036854775807L));
                int i15 = v12.f14994e;
                if (!(g6 == -1 || i15 == 1)) {
                    i15 = 4;
                    if (!qEVar.o() && g6 < i14) {
                        i15 = 2;
                    }
                }
                C1374lE u12 = PD.u1(v12, i15);
                long t4 = So.t(-9223372036854775807L);
                C1727tG tGVar2 = pd.f11349p0;
                UD ud = pd.f11315C;
                ud.getClass();
                ud.f12158y.a(17, new RD(arrayList2, tGVar2, g6, t4)).a();
                if (pd.f11346l0.f14991b.f12527a.equals(u12.f14991b.f12527a) || pd.f11346l0.f14990a.o()) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                pd.B1(u12, 0, z6, 4, pd.r1(u12), -1);
                C1725tE tEVar2 = this.f8784x;
                tEVar2.f16710u.a();
                PD pd2 = tEVar2.f16709t;
                pd2.C1();
                pd2.A1(pd2.H1());
                C1374lE lEVar = pd2.f11346l0;
                if (lEVar.f14994e == 1) {
                    C1374lE e4 = lEVar.e((DD) null);
                    if (true != e4.f14990a.o()) {
                        i6 = 2;
                    } else {
                        i6 = 4;
                    }
                    C1374lE u13 = PD.u1(e4, i6);
                    pd2.f11330T++;
                    Yn yn = pd2.f11315C.f12158y;
                    yn.getClass();
                    Jn e6 = Yn.e();
                    e6.f10452a = yn.f12948a.obtainMessage(29);
                    e6.a();
                    pd2.B1(u13, 1, false, 5, -9223372036854775807L, -1);
                }
                f8768M.incrementAndGet();
                return;
            }
            throw new IllegalStateException();
        }
    }

    public final void q(boolean z3) {
        GG gg;
        boolean equals;
        if (this.f8784x != null) {
            int i6 = 0;
            while (true) {
                C1725tE tEVar = this.f8784x;
                tEVar.f16710u.a();
                PD pd = tEVar.f16709t;
                pd.C1();
                int length = pd.f11355y.length;
                if (i6 < 2) {
                    MG mg = this.f8780t;
                    synchronized (mg.f10808c) {
                        gg = mg.f10810e;
                    }
                    gg.getClass();
                    FG fg = new FG(gg);
                    boolean z6 = !z3;
                    SparseBooleanArray sparseBooleanArray = fg.f9619B;
                    if (sparseBooleanArray.get(i6) != z6) {
                        if (!z3) {
                            sparseBooleanArray.put(i6, true);
                        } else {
                            sparseBooleanArray.delete(i6);
                        }
                    }
                    GG gg2 = new GG(fg);
                    synchronized (mg.f10808c) {
                        equals = mg.f10810e.equals(gg2);
                        mg.f10810e = gg2;
                    }
                    if (!equals) {
                        if (gg2.f9739x && mg.f10809d == null) {
                            Ih.M("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
                        }
                        UD ud = mg.f10806a;
                        if (ud != null) {
                            ud.f12158y.c(10);
                        }
                    }
                    i6++;
                } else {
                    return;
                }
            }
            while (true) {
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.I0, com.google.android.gms.internal.ads.r0] */
    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, com.google.android.gms.internal.ads.H1] */
    public final C1464nG r(Uri uri) {
        X1 x12;
        Ku ku = Mu.f10874s;
        C0960bv bvVar = C0960bv.f13573v;
        List list = Collections.EMPTY_LIST;
        C0960bv bvVar2 = C0960bv.f13573v;
        J2 j22 = J2.f10385a;
        if (uri != null) {
            x12 = new X1(uri, bvVar2);
        } else {
            x12 = null;
        }
        B3 b32 = new B3("", new C1623r0(), x12, new Object(), C1979z4.f17939B);
        int i6 = this.f8781u.f12420f;
        Xs xs = this.f8783w;
        xs.f12765r = i6;
        b32.f8944b.getClass();
        return new C1464nG(b32, (Fu) xs.f12766s, (C1262iq) xs.f12767t, (C1945yE) xs.f12768u, xs.f12765r);
    }

    public final long t() {
        if (this.f8776J == null || !this.f8776J.f17368F || !this.f8776J.f17369G) {
            return 0;
        }
        return Math.min((long) this.f8770B, this.f8776J.I);
    }

    public final void x(int i6) {
        C0815Rd rd = this.f8769A;
        if (rd != null) {
            rd.a(i6);
        }
    }

    public final /* synthetic */ void k(int i6) {
    }

    public final /* synthetic */ void l(C1900xD xDVar) {
    }

    public final void e(Dw dw, boolean z3) {
    }

    public final /* synthetic */ void m(C1725tE tEVar, C0956br brVar) {
    }

    public final /* synthetic */ void d(C1813vE vEVar, int i6, long j) {
    }
}

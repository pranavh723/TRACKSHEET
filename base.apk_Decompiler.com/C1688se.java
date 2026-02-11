package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import M4.n0;
import P1.K;
import Q1.e;
import Q1.j;
import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.se  reason: case insensitive filesystem */
public final class C1688se extends C1513oe implements C0815Rd {

    /* renamed from: A  reason: collision with root package name */
    public long f16451A;

    /* renamed from: u  reason: collision with root package name */
    public C0697Ae f16452u;

    /* renamed from: v  reason: collision with root package name */
    public String f16453v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f16454w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f16455x;

    /* renamed from: y  reason: collision with root package name */
    public C1251ie f16456y;

    /* renamed from: z  reason: collision with root package name */
    public long f16457z;

    public static final String t(String str) {
        return "cache:".concat(String.valueOf(e.a(str, "MD5")));
    }

    public static String u(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        return str + "/" + canonicalName + ":" + message;
    }

    public final void a(int i6) {
    }

    public final void b(int i6, int i7) {
    }

    public final void c(long j, boolean z3) {
        C0767Ke ke = (C0767Ke) this.f15560t.get();
        if (ke != null) {
            C0724Ed.f9486f.execute(new C0898ae(ke, z3, j, 1));
        }
    }

    public final void d(IOException iOException) {
        j.j("Precache exception", iOException);
        m.f2706B.f2714g.g("VideoStreamExoPlayerCache.onException", iOException);
    }

    public final void f(String str, Exception exc) {
        j.j("Precache error", exc);
        m.f2706B.f2714g.g("VideoStreamExoPlayerCache.onError", exc);
    }

    public final void h() {
        C0697Ae ae = this.f16452u;
        if (ae != null) {
            ae.f8769A = null;
            C1725tE tEVar = ae.f8784x;
            if (tEVar != null) {
                tEVar.f16710u.a();
                tEVar.f16709t.n1(ae);
                C1725tE tEVar2 = ae.f8784x;
                tEVar2.f16710u.a();
                tEVar2.f16709t.m1();
                ae.f8784x = null;
                C0697Ae.f8768M.decrementAndGet();
            }
        }
    }

    public final void k() {
        synchronized (this) {
            this.f16454w = true;
            notify();
            h();
        }
        String str = this.f16453v;
        if (str != null) {
            l(this.f16453v, t(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    public final void m(int i6) {
        C1820ve veVar = this.f16452u.f8779s;
        synchronized (veVar) {
            veVar.f17222d = ((long) i6) * 1000;
        }
    }

    public final void n(int i6) {
        C1820ve veVar = this.f16452u.f8779s;
        synchronized (veVar) {
            veVar.f17223e = ((long) i6) * 1000;
        }
    }

    public final void o(int i6) {
        C1820ve veVar = this.f16452u.f8779s;
        synchronized (veVar) {
            veVar.f17221c = ((long) i6) * 1000;
        }
    }

    public final void p(int i6) {
        C1820ve veVar = this.f16452u.f8779s;
        synchronized (veVar) {
            veVar.f17220b = ((long) i6) * 1000;
        }
    }

    public final boolean q(String str) {
        return r(str, new String[]{str});
    }

    public final boolean r(String str, String[] strArr) {
        boolean z3;
        boolean z6;
        long j;
        long j5;
        boolean z7;
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z8;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z9;
        C1688se seVar = this;
        String str2 = str;
        String[] strArr2 = strArr;
        seVar.f16453v = str2;
        String t4 = t(str2);
        boolean z10 = false;
        try {
            Uri[] uriArr = new Uri[strArr2.length];
            for (int i6 = 0; i6 < strArr2.length; i6++) {
                uriArr[i6] = Uri.parse(strArr2[i6]);
            }
            C0697Ae ae = seVar.f16452u;
            ae.getClass();
            ae.p(uriArr, ByteBuffer.allocate(0), false);
            C0767Ke ke = (C0767Ke) seVar.f15560t.get();
            if (ke != null) {
                ke.w0(t4, seVar);
            }
            m.f2706B.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            D7 d7 = H7.E;
            r rVar = r.f3035d;
            long longValue = ((Long) rVar.f3038c.a(d7)).longValue();
            long longValue2 = ((Long) rVar.f3038c.a(H7.f9843D)).longValue() * 1000;
            long intValue = (long) ((Integer) rVar.f3038c.a(H7.f10106s)).intValue();
            boolean booleanValue = ((Boolean) rVar.f3038c.a(H7.f9943S1)).booleanValue();
            long j14 = -1;
            while (true) {
                synchronized (this) {
                    try {
                        if (System.currentTimeMillis() - currentTimeMillis > longValue2) {
                            boolean z11 = z10;
                            throw new IOException("Timeout reached. Limit: " + longValue2 + " ms");
                        } else if (seVar.f16454w) {
                            boolean z12 = z10;
                            throw new IOException("Abort requested before buffering finished. ");
                        } else if (seVar.f16455x) {
                            return true;
                        } else {
                            C1725tE tEVar = seVar.f16452u.f8784x;
                            if (tEVar != null) {
                                z6 = true;
                            } else {
                                z6 = z10;
                            }
                            if (z6) {
                                long r12 = tEVar.r1();
                                if (r12 > 0) {
                                    long o1 = seVar.f16452u.f8784x.o1();
                                    if (o1 != j14) {
                                        if (o1 > 0) {
                                            j10 = longValue;
                                            j8 = r12;
                                            z8 = true;
                                        } else {
                                            j10 = longValue;
                                            j8 = r12;
                                            z8 = z10;
                                        }
                                        if (booleanValue) {
                                            try {
                                                C0697Ae ae2 = seVar.f16452u;
                                                if (ae2.f8776J == null || !ae2.f8776J.f17368F) {
                                                    j11 = (long) ae2.f8770B;
                                                } else {
                                                    j11 = 0;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                z3 = false;
                                                try {
                                                    throw th;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                            }
                                        } else {
                                            j11 = -1;
                                        }
                                        if (booleanValue) {
                                            j12 = seVar.f16452u.t();
                                        } else {
                                            j12 = -1;
                                        }
                                        if (booleanValue) {
                                            j13 = seVar.f16452u.o();
                                        } else {
                                            j13 = -1;
                                        }
                                        try {
                                            z7 = o1;
                                            int i7 = C0697Ae.f8767L.get();
                                            int i8 = C0697Ae.f8768M.get();
                                            int i9 = i7;
                                            j = longValue2;
                                            j7 = j10;
                                            long j15 = j13;
                                            long j16 = j11;
                                            j9 = o1;
                                            z7 = false;
                                            j5 = intValue;
                                            e.f5021b.post(new C1381le(seVar, str2, t4, j9, j8, j16, j12, j15, z8, i9, i8));
                                            j14 = j9;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z9 = z7;
                                            seVar = this;
                                            str2 = str;
                                            z3 = z9;
                                            throw th;
                                        }
                                    } else {
                                        long j17 = o1;
                                        z7 = z10;
                                        j9 = j17;
                                        j7 = longValue;
                                        j = longValue2;
                                        j5 = intValue;
                                        j8 = r12;
                                    }
                                    if (j9 >= j8) {
                                        seVar = this;
                                        str2 = str;
                                        z7 = z7;
                                        e.f5021b.post(new n0(seVar, str2, t4, j8, 1));
                                        return true;
                                    }
                                    seVar = this;
                                    str2 = str;
                                    if (((long) seVar.f16452u.f8770B) >= j5 && j9 > 0) {
                                        return true;
                                    }
                                    j6 = j7;
                                    z7 = z7;
                                } else {
                                    z7 = z10;
                                    j = longValue2;
                                    j5 = intValue;
                                    j6 = longValue;
                                }
                                try {
                                    seVar.wait(j6);
                                } catch (InterruptedException unused) {
                                    throw new IOException("Wait interrupted.");
                                } catch (Throwable th3) {
                                    th = th3;
                                    z3 = z7;
                                    throw th;
                                }
                            } else {
                                boolean z13 = z10;
                                throw new IOException("ExoPlayer was released during preloading.");
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z3 = z10;
                        throw th;
                    }
                }
                longValue = j6;
                z10 = z7;
                intValue = j5;
                longValue2 = j;
            }
        } catch (Exception e6) {
            e = e6;
            z3 = false;
            String str3 = "error";
            j.i("Failed to preload url " + str2 + " Exception: " + e.getMessage());
            m.f2706B.f2714g.g("VideoStreamExoPlayerCache.preload", e);
            seVar.h();
            seVar.l(str2, t4, str3, u(str3, e));
            return z3;
        }
    }

    public final boolean s(String str, String[] strArr, C1251ie ieVar) {
        this.f16453v = str;
        this.f16456y = ieVar;
        String t4 = t(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i6 = 0; i6 < strArr.length; i6++) {
                uriArr[i6] = Uri.parse(strArr[i6]);
            }
            C0697Ae ae = this.f16452u;
            ae.getClass();
            ae.p(uriArr, ByteBuffer.allocate(0), false);
            C0767Ke ke = (C0767Ke) this.f15560t.get();
            if (ke != null) {
                ke.w0(t4, this);
            }
            m.f2706B.j.getClass();
            this.f16457z = System.currentTimeMillis();
            this.f16451A = -1;
            K.f4520l.postDelayed(new O4(15, (Object) this), 0);
            return true;
        } catch (Exception e4) {
            j.i("Failed to preload url " + str + " Exception: " + e4.getMessage());
            m.f2706B.f2714g.g("VideoStreamExoPlayerCache.preload", e4);
            h();
            l(str, t4, "error", u("error", e4));
            return false;
        }
    }

    public final void z() {
        j.i("Precache onRenderedFirstFrame");
    }
}

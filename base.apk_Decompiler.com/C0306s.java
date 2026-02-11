package O4;

import B2.C0044k0;
import M4.C0180c;
import M4.C0182e;
import M4.C0187j;
import M4.C0192o;
import M4.C0199w;
import M4.Z;
import M4.a0;
import M4.b0;
import M4.k0;
import M4.r;
import W4.a;
import W4.b;
import W4.c;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.protobuf.D;
import f2.j;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import o2.C2502a;
import w4.C2801C;

/* renamed from: O4.s  reason: case insensitive filesystem */
public final class C0306s extends C0182e {

    /* renamed from: q  reason: collision with root package name */
    public static final Logger f4245q = Logger.getLogger(C0306s.class.getName());

    /* renamed from: r  reason: collision with root package name */
    public static final double f4246r = (((double) TimeUnit.SECONDS.toNanos(1)) * 1.0d);

    /* renamed from: a  reason: collision with root package name */
    public final b0 f4247a;

    /* renamed from: b  reason: collision with root package name */
    public final c f4248b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f4249c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4250d;

    /* renamed from: e  reason: collision with root package name */
    public final C0986cd f4251e;

    /* renamed from: f  reason: collision with root package name */
    public final C0192o f4252f;

    /* renamed from: g  reason: collision with root package name */
    public volatile ScheduledFuture f4253g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f4254h;

    /* renamed from: i  reason: collision with root package name */
    public C0180c f4255i;
    public C0309t j;

    /* renamed from: k  reason: collision with root package name */
    public volatile boolean f4256k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4257l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4258m;

    /* renamed from: n  reason: collision with root package name */
    public final j f4259n;

    /* renamed from: o  reason: collision with root package name */
    public final ScheduledExecutorService f4260o;

    /* renamed from: p  reason: collision with root package name */
    public r f4261p = r.f3219d;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
    }

    /* JADX WARNING: type inference failed for: r5v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    public C0306s(b0 b0Var, Executor executor, C0180c cVar, j jVar, ScheduledExecutorService scheduledExecutorService, C0986cd cdVar) {
        C0187j jVar2 = C0187j.f3144b;
        this.f4247a = b0Var;
        Object obj = b0Var.f3107s;
        System.identityHashCode(this);
        b.f6540a.getClass();
        this.f4248b = a.f6538a;
        boolean z3 = false;
        if (executor == N2.a.f3370r) {
            this.f4249c = new Object();
            this.f4250d = true;
        } else {
            this.f4249c = new U1(executor);
            this.f4250d = false;
        }
        this.f4251e = cdVar;
        this.f4252f = C0192o.b();
        a0 a0Var = a0.f3100r;
        a0 a0Var2 = (a0) b0Var.f3110v;
        this.f4254h = (a0Var2 == a0Var || a0Var2 == a0.f3101s) ? true : z3;
        this.f4255i = cVar;
        this.f4259n = jVar;
        this.f4260o = scheduledExecutorService;
    }

    public final void a(String str, Throwable th) {
        b.c();
        try {
            b.a();
            f(str, th);
            b.f6540a.getClass();
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public final void b() {
        boolean z3;
        b.c();
        try {
            b.a();
            if (this.j != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            C2801C.n("Not started", z3);
            C2801C.n("call was cancelled", !this.f4257l);
            C2801C.n("call already half-closed", !this.f4258m);
            this.f4258m = true;
            this.j.l();
            b.f6540a.getClass();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void c(int i6) {
        boolean z3;
        b.c();
        try {
            b.a();
            boolean z6 = false;
            if (this.j != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            C2801C.n("Not started", z3);
            if (i6 >= 0) {
                z6 = true;
            }
            C2801C.f("Number requested must be non-negative", z6);
            this.j.f(i6);
            b.f6540a.getClass();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void d(D d6) {
        b.c();
        try {
            b.a();
            h(d6);
            b.f6540a.getClass();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void e(C0199w wVar, Z z3) {
        b.c();
        try {
            b.a();
            i(wVar, z3);
            b.f6540a.getClass();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void f(String str, Throwable th) {
        k0 k0Var;
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            f4245q.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (!this.f4257l) {
            this.f4257l = true;
            try {
                if (this.j != null) {
                    k0 k0Var2 = k0.f3172f;
                    if (str != null) {
                        k0Var = k0Var2.g(str);
                    } else {
                        k0Var = k0Var2.g("Call cancelled without message");
                    }
                    if (th != null) {
                        k0Var = k0Var.f(th);
                    }
                    this.j.h(k0Var);
                }
                g();
            } catch (Throwable th2) {
                g();
                throw th2;
            }
        }
    }

    public final void g() {
        this.f4252f.getClass();
        ScheduledFuture scheduledFuture = this.f4253g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void h(D d6) {
        boolean z3;
        if (this.j != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.n("Not started", z3);
        C2801C.n("call was cancelled", !this.f4257l);
        C2801C.n("call was half-closed", !this.f4258m);
        try {
            C0309t tVar = this.j;
            if (tVar instanceof F0) {
                ((F0) tVar).v(d6);
            } else {
                tVar.b(this.f4247a.e(d6));
            }
            if (!this.f4254h) {
                this.j.flush();
            }
        } catch (RuntimeException e4) {
            this.j.h(k0.f3172f.f(e4).g("Failed to stream message"));
        } catch (Error e6) {
            this.j.h(k0.f3172f.g("Client sendMessage() failed with Error"));
            throw e6;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0057, code lost:
        if ((r10.f3208s - r8.f3208s) < 0) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(M4.C0199w r15, M4.Z r16) {
        /*
            r14 = this;
            r3 = r16
            O4.t r0 = r14.j
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x000a
            r0 = r1
            goto L_0x000b
        L_0x000a:
            r0 = r2
        L_0x000b:
            java.lang.String r4 = "Already started"
            w4.C2801C.n(r4, r0)
            boolean r0 = r14.f4257l
            r0 = r0 ^ r1
            java.lang.String r4 = "call was cancelled"
            w4.C2801C.n(r4, r0)
            M4.o r0 = r14.f4252f
            r0.getClass()
            M4.c r0 = r14.f4255i
            C3.a r4 = O4.U0.f3967g
            java.lang.Object r0 = r0.a(r4)
            O4.U0 r0 = (O4.U0) r0
            r5 = 0
            if (r0 != 0) goto L_0x002d
            goto L_0x0159
        L_0x002d:
            java.lang.Long r7 = r0.f3968a
            if (r7 == 0) goto L_0x0096
            long r7 = r7.longValue()
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.NANOSECONDS
            M4.h r10 = M4.C0193p.f3203u
            if (r9 == 0) goto L_0x008e
            M4.p r10 = new M4.p
            long r7 = r9.toNanos(r7)
            r10.<init>(r7)
            M4.c r7 = r14.f4255i
            M4.p r8 = r7.f3114a
            if (r8 == 0) goto L_0x007d
            M4.h r9 = r8.f3207r
            M4.h r11 = r10.f3207r
            if (r11 != r9) goto L_0x005a
            long r11 = r10.f3208s
            long r8 = r8.f3208s
            long r11 = r11 - r8
            int r8 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r8 >= 0) goto L_0x0096
            goto L_0x007d
        L_0x005a:
            java.lang.AssertionError r15 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Tickers ("
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r1 = " and "
            r0.append(r1)
            M4.h r1 = r8.f3207r
            r0.append(r1)
            java.lang.String r1 = ") don't match. Custom Ticker should only be used in tests!"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L_0x007d:
            r7.getClass()
            w2.b r7 = M4.C0180c.b(r7)
            r7.f22181r = r10
            M4.c r8 = new M4.c
            r8.<init>(r7)
            r14.f4255i = r8
            goto L_0x0096
        L_0x008e:
            java.lang.NullPointerException r15 = new java.lang.NullPointerException
            java.lang.String r0 = "units"
            r15.<init>(r0)
            throw r15
        L_0x0096:
            java.lang.Boolean r7 = r0.f3969b
            if (r7 == 0) goto L_0x00c7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x00b3
            M4.c r7 = r14.f4255i
            r7.getClass()
            w2.b r7 = M4.C0180c.b(r7)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.f22186w = r8
            M4.c r8 = new M4.c
            r8.<init>(r7)
            goto L_0x00c5
        L_0x00b3:
            M4.c r7 = r14.f4255i
            r7.getClass()
            w2.b r7 = M4.C0180c.b(r7)
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.f22186w = r8
            M4.c r8 = new M4.c
            r8.<init>(r7)
        L_0x00c5:
            r14.f4255i = r8
        L_0x00c7:
            java.lang.Integer r7 = r0.f3970c
            java.lang.String r8 = "invalid maxsize %s"
            if (r7 == 0) goto L_0x0112
            M4.c r9 = r14.f4255i
            java.lang.Integer r10 = r9.f3120g
            if (r10 == 0) goto L_0x00f9
            int r10 = r10.intValue()
            int r7 = r7.intValue()
            int r7 = java.lang.Math.min(r10, r7)
            if (r7 < 0) goto L_0x00e3
            r10 = r1
            goto L_0x00e4
        L_0x00e3:
            r10 = r2
        L_0x00e4:
            w4.C2801C.c(r7, r8, r10)
            w2.b r9 = M4.C0180c.b(r9)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.f22187x = r7
            M4.c r7 = new M4.c
            r7.<init>(r9)
            r14.f4255i = r7
            goto L_0x0112
        L_0x00f9:
            int r10 = r7.intValue()
            if (r10 < 0) goto L_0x0101
            r11 = r1
            goto L_0x0102
        L_0x0101:
            r11 = r2
        L_0x0102:
            w4.C2801C.c(r10, r8, r11)
            w2.b r9 = M4.C0180c.b(r9)
            r9.f22187x = r7
            M4.c r7 = new M4.c
            r7.<init>(r9)
            r14.f4255i = r7
        L_0x0112:
            java.lang.Integer r0 = r0.f3971d
            if (r0 == 0) goto L_0x0159
            M4.c r7 = r14.f4255i
            java.lang.Integer r9 = r7.f3121h
            if (r9 == 0) goto L_0x0141
            int r9 = r9.intValue()
            int r0 = r0.intValue()
            int r0 = java.lang.Math.min(r9, r0)
            if (r0 < 0) goto L_0x012b
            goto L_0x012c
        L_0x012b:
            r1 = r2
        L_0x012c:
            w4.C2801C.c(r0, r8, r1)
            w2.b r1 = M4.C0180c.b(r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.f22188y = r0
            M4.c r0 = new M4.c
            r0.<init>(r1)
            r14.f4255i = r0
            goto L_0x0159
        L_0x0141:
            int r9 = r0.intValue()
            if (r9 < 0) goto L_0x0148
            goto L_0x0149
        L_0x0148:
            r1 = r2
        L_0x0149:
            w4.C2801C.c(r9, r8, r1)
            w2.b r1 = M4.C0180c.b(r7)
            r1.f22188y = r0
            M4.c r0 = new M4.c
            r0.<init>(r1)
            r14.f4255i = r0
        L_0x0159:
            M4.c r0 = r14.f4255i
            r0.getClass()
            M4.h r8 = M4.C0185h.f3139s
            M4.r r0 = r14.f4261p
            M4.U r1 = O4.C0260c0.f4067h
            r3.a(r1)
            M4.U r1 = O4.C0260c0.f4063d
            r3.a(r1)
            M4.X r1 = O4.C0260c0.f4064e
            r3.a(r1)
            byte[] r0 = r0.f3221b
            int r7 = r0.length
            if (r7 == 0) goto L_0x0179
            r3.f(r1, r0)
        L_0x0179:
            M4.U r0 = O4.C0260c0.f4065f
            r3.a(r0)
            M4.X r0 = O4.C0260c0.f4066g
            r3.a(r0)
            M4.c r0 = r14.f4255i
            M4.p r0 = r0.f3114a
            M4.o r1 = r14.f4252f
            r1.getClass()
            r9 = 0
            if (r0 != 0) goto L_0x0191
            r10 = r9
            goto L_0x0192
        L_0x0191:
            r10 = r0
        L_0x0192:
            if (r10 == 0) goto L_0x01f3
            boolean r0 = r10.a()
            if (r0 == 0) goto L_0x01f3
            M4.c r0 = r14.f4255i
            M4.g[] r0 = O4.C0260c0.c(r0, r3, r2, r2)
            M4.c r1 = r14.f4255i
            M4.p r1 = r1.f3114a
            M4.o r2 = r14.f4252f
            r2.getClass()
            if (r1 != 0) goto L_0x01ae
            java.lang.String r1 = "Context"
            goto L_0x01b0
        L_0x01ae:
            java.lang.String r1 = "CallOptions"
        L_0x01b0:
            M4.c r2 = r14.f4255i
            C3.a r3 = M4.C0184g.f3135a
            java.lang.Object r2 = r2.a(r3)
            java.lang.Long r2 = (java.lang.Long) r2
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r3 = r10.b()
            double r3 = (double) r3
            double r5 = f4246r
            double r3 = r3 / r5
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            if (r2 != 0) goto L_0x01cd
            r4 = 0
            goto L_0x01d4
        L_0x01cd:
            long r11 = r2.longValue()
            double r11 = (double) r11
            double r4 = r11 / r5
        L_0x01d4:
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3, r2}
            java.lang.String r2 = "ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds."
            java.lang.String r1 = java.lang.String.format(r2, r1)
            O4.V r2 = new O4.V
            M4.k0 r3 = M4.k0.f3174h
            M4.k0 r1 = r3.g(r1)
            O4.u r3 = O4.C0312u.f4270r
            r2.<init>(r1, r3, r0)
            r14.j = r2
            goto L_0x02aa
        L_0x01f3:
            M4.o r0 = r14.f4252f
            r0.getClass()
            M4.c r0 = r14.f4255i
            M4.p r0 = r0.f3114a
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            java.util.logging.Logger r7 = f4245q
            boolean r1 = r7.isLoggable(r1)
            if (r1 == 0) goto L_0x025c
            if (r10 == 0) goto L_0x025c
            boolean r1 = r10.equals(r9)
            if (r1 != 0) goto L_0x020f
            goto L_0x025c
        L_0x020f:
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r11 = r10.b()
            long r5 = java.lang.Math.max(r5, r11)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.util.Locale r11 = java.util.Locale.US
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Call timeout set to '"
            r11.<init>(r12)
            r11.append(r5)
            java.lang.String r5 = "' ns, due to context deadline."
            r11.append(r5)
            java.lang.String r5 = r11.toString()
            r1.<init>(r5)
            if (r0 != 0) goto L_0x023b
            java.lang.String r0 = " Explicit call timeout was not set."
            r1.append(r0)
            goto L_0x0255
        L_0x023b:
            long r5 = r0.b()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r11 = " Explicit call timeout was '"
            r0.<init>(r11)
            r0.append(r5)
            java.lang.String r5 = "' ns."
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1.append(r0)
        L_0x0255:
            java.lang.String r0 = r1.toString()
            r7.fine(r0)
        L_0x025c:
            f2.j r1 = r14.f4259n
            M4.b0 r0 = r14.f4247a
            M4.c r5 = r14.f4255i
            M4.o r7 = r14.f4252f
            java.lang.Object r6 = r1.f19422r
            O4.Q0 r6 = (O4.Q0) r6
            boolean r6 = r6.f3862a0
            if (r6 != 0) goto L_0x028b
            O4.r1 r4 = new O4.r1
            r4.<init>(r0, r3, r5)
            O4.w r1 = r1.b(r4)
            M4.o r4 = r7.a()
            M4.g[] r2 = O4.C0260c0.c(r5, r3, r2, r2)
            O4.t r0 = r1.b(r0, r3, r5, r2)     // Catch:{ all -> 0x0285 }
            r7.c(r4)
            goto L_0x02a8
        L_0x0285:
            r0 = move-exception
            r15 = r0
            r7.c(r4)
            throw r15
        L_0x028b:
            java.lang.Object r2 = r5.a(r4)
            O4.U0 r2 = (O4.U0) r2
            if (r2 != 0) goto L_0x0295
            r4 = r9
            goto L_0x0297
        L_0x0295:
            O4.M1 r4 = r2.f3972e
        L_0x0297:
            if (r2 != 0) goto L_0x029c
            r6 = r9
        L_0x029a:
            r2 = r0
            goto L_0x02a0
        L_0x029c:
            O4.e0 r2 = r2.f3973f
            r6 = r2
            goto L_0x029a
        L_0x02a0:
            O4.F0 r0 = new O4.F0
            r13 = r5
            r5 = r4
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L_0x02a8:
            r14.j = r0
        L_0x02aa:
            boolean r0 = r14.f4250d
            if (r0 == 0) goto L_0x02b3
            O4.t r0 = r14.j
            r0.k()
        L_0x02b3:
            M4.c r0 = r14.f4255i
            r0.getClass()
            M4.c r0 = r14.f4255i
            java.lang.Integer r0 = r0.f3120g
            if (r0 == 0) goto L_0x02c7
            O4.t r1 = r14.j
            int r0 = r0.intValue()
            r1.g(r0)
        L_0x02c7:
            M4.c r0 = r14.f4255i
            java.lang.Integer r0 = r0.f3121h
            if (r0 == 0) goto L_0x02d6
            O4.t r1 = r14.j
            int r0 = r0.intValue()
            r1.c(r0)
        L_0x02d6:
            if (r10 == 0) goto L_0x02dd
            O4.t r0 = r14.j
            r0.i(r10)
        L_0x02dd:
            O4.t r0 = r14.j
            r0.a(r8)
            O4.t r0 = r14.j
            M4.r r1 = r14.f4261p
            r0.d(r1)
            com.google.android.gms.internal.ads.cd r0 = r14.f4251e
            java.lang.Object r1 = r0.f13672t
            O4.A0 r1 = (O4.A0) r1
            r1.a()
            java.lang.Object r0 = r0.f13671s
            O4.d2 r0 = (O4.d2) r0
            r0.d()
            O4.t r0 = r14.j
            s2.e r1 = new s2.e
            r2 = 11
            r1.<init>((int) r2, (java.lang.Object) r14, (java.lang.Object) r15)
            r0.m(r1)
            M4.o r15 = r14.f4252f
            r15.getClass()
            java.util.logging.Logger r15 = M4.C0192o.f3197a
            if (r10 == 0) goto L_0x0335
            M4.o r15 = r14.f4252f
            r15.getClass()
            boolean r15 = r10.equals(r9)
            if (r15 != 0) goto L_0x0335
            java.util.concurrent.ScheduledExecutorService r15 = r14.f4260o
            if (r15 == 0) goto L_0x0335
            java.util.concurrent.TimeUnit r15 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r10.b()
            O4.z0 r2 = new O4.z0
            B2.z r3 = new B2.z
            r3.<init>((O4.C0306s) r14, (long) r0)
            r2.<init>(r3)
            java.util.concurrent.ScheduledExecutorService r3 = r14.f4260o
            java.util.concurrent.ScheduledFuture r15 = r3.schedule(r2, r0, r15)
            r14.f4253g = r15
        L_0x0335:
            boolean r15 = r14.f4256k
            if (r15 == 0) goto L_0x033c
            r14.g()
        L_0x033c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0306s.i(M4.w, M4.Z):void");
    }

    public final String toString() {
        C0044k0 s6 = C2502a.s(this);
        s6.c(Constants.METHOD, this.f4247a);
        return s6.toString();
    }
}

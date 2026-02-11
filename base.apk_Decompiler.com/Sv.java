package com.google.android.gms.internal.ads;

import N2.c;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import n.C2477s;

public abstract class Sv extends Hw implements c {

    /* renamed from: u  reason: collision with root package name */
    public static final boolean f11911u;

    /* renamed from: v  reason: collision with root package name */
    public static final C1794uw f11912v = new C1794uw(Sv.class);

    /* renamed from: w  reason: collision with root package name */
    public static final C7 f11913w;

    /* renamed from: x  reason: collision with root package name */
    public static final Object f11914x = new Object();

    /* renamed from: r  reason: collision with root package name */
    public volatile Object f11915r;

    /* renamed from: s  reason: collision with root package name */
    public volatile Lv f11916s;

    /* renamed from: t  reason: collision with root package name */
    public volatile Rv f11917t;

    static {
        boolean z3;
        Throwable th;
        Throwable th2;
        C7 c7;
        try {
            z3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z3 = false;
        }
        f11911u = z3;
        Throwable th3 = null;
        try {
            c7 = new C7(20);
            th2 = null;
            th = null;
        } catch (Error | Exception e4) {
            Throwable th4 = e4;
            try {
                c7 = new C7(20);
            } catch (Error | Exception e6) {
                th3 = e6;
                c7 = new C7(20);
            }
            th2 = th3;
            th = th4;
        }
        f11913w = c7;
        if (th2 != null) {
            C1794uw uwVar = f11912v;
            Logger a6 = uwVar.a();
            Level level = Level.SEVERE;
            a6.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th);
            uwVar.a().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    public static final Object c(Object obj) {
        if (obj instanceof Iv) {
            RuntimeException runtimeException = ((Iv) obj).f10375b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        } else if (obj instanceof Kv) {
            throw new ExecutionException(((Kv) obj).f10610a);
        } else if (obj == f11914x) {
            return null;
        } else {
            return obj;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0070, code lost:
        r6 = e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0070 A[ExcHandler: Exception (e java.lang.Exception), Splitter:B:25:0x0052] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object h(N2.c r6) {
        /*
            java.lang.String r0 = "get() did not throw CancellationException, despite reporting isCancelled() == true: "
            boolean r1 = r6 instanceof com.google.android.gms.internal.ads.Ov
            r2 = 0
            if (r1 == 0) goto L_0x0027
            com.google.android.gms.internal.ads.Sv r6 = (com.google.android.gms.internal.ads.Sv) r6
            java.lang.Object r6 = r6.f11915r
            boolean r0 = r6 instanceof com.google.android.gms.internal.ads.Iv
            if (r0 == 0) goto L_0x0023
            r0 = r6
            com.google.android.gms.internal.ads.Iv r0 = (com.google.android.gms.internal.ads.Iv) r0
            boolean r1 = r0.f10374a
            if (r1 == 0) goto L_0x0023
            java.lang.RuntimeException r6 = r0.f10375b
            if (r6 == 0) goto L_0x0021
            com.google.android.gms.internal.ads.Iv r0 = new com.google.android.gms.internal.ads.Iv
            r0.<init>(r2, r6)
            r6 = r0
            goto L_0x0023
        L_0x0021:
            com.google.android.gms.internal.ads.Iv r6 = com.google.android.gms.internal.ads.Iv.f10373d
        L_0x0023:
            java.util.Objects.requireNonNull(r6)
            return r6
        L_0x0027:
            boolean r1 = r6 instanceof com.google.android.gms.internal.ads.Hw
            if (r1 == 0) goto L_0x003b
            r1 = r6
            com.google.android.gms.internal.ads.Hw r1 = (com.google.android.gms.internal.ads.Hw) r1
            java.lang.Throwable r1 = r1.b()
            if (r1 != 0) goto L_0x0035
            goto L_0x003b
        L_0x0035:
            com.google.android.gms.internal.ads.Kv r6 = new com.google.android.gms.internal.ads.Kv
            r6.<init>(r1)
            return r6
        L_0x003b:
            boolean r1 = r6.isCancelled()
            boolean r3 = f11911u
            r3 = r3 ^ 1
            r3 = r3 & r1
            if (r3 == 0) goto L_0x004c
            com.google.android.gms.internal.ads.Iv r6 = com.google.android.gms.internal.ads.Iv.f10373d
            java.util.Objects.requireNonNull(r6)
            return r6
        L_0x004c:
            java.lang.Object r3 = i(r6)     // Catch:{ Error -> 0x0065 }
            if (r1 == 0) goto L_0x006b
            com.google.android.gms.internal.ads.Iv r3 = new com.google.android.gms.internal.ads.Iv     // Catch:{ ExecutionException -> 0x0069, CancellationException -> 0x0067, Exception -> 0x0070, Exception -> 0x0070 }
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch:{ ExecutionException -> 0x0069, CancellationException -> 0x0067, Exception -> 0x0070, Exception -> 0x0070 }
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch:{ ExecutionException -> 0x0069, CancellationException -> 0x0067, Exception -> 0x0070, Exception -> 0x0070 }
            java.lang.String r5 = r0.concat(r5)     // Catch:{ ExecutionException -> 0x0069, CancellationException -> 0x0067, Exception -> 0x0070, Exception -> 0x0070 }
            r4.<init>(r5)     // Catch:{ ExecutionException -> 0x0069, CancellationException -> 0x0067, Exception -> 0x0070, Exception -> 0x0070 }
            r3.<init>(r2, r4)     // Catch:{ Error -> 0x0065 }
            return r3
        L_0x0065:
            r6 = move-exception
            goto L_0x0073
        L_0x0067:
            r0 = move-exception
            goto L_0x0079
        L_0x0069:
            r3 = move-exception
            goto L_0x0096
        L_0x006b:
            if (r3 != 0) goto L_0x0072
            java.lang.Object r6 = f11914x     // Catch:{ ExecutionException -> 0x0069, CancellationException -> 0x0067, Exception -> 0x0070, Exception -> 0x0070 }
            return r6
        L_0x0070:
            r6 = move-exception
            goto L_0x0073
        L_0x0072:
            return r3
        L_0x0073:
            com.google.android.gms.internal.ads.Kv r0 = new com.google.android.gms.internal.ads.Kv
            r0.<init>(r6)
            return r0
        L_0x0079:
            if (r1 != 0) goto L_0x0090
            com.google.android.gms.internal.ads.Kv r1 = new com.google.android.gms.internal.ads.Kv
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r3 = "get() threw CancellationException, despite reporting isCancelled() == false: "
            java.lang.String r6 = r3.concat(r6)
            r2.<init>(r6, r0)
            r1.<init>(r2)
            return r1
        L_0x0090:
            com.google.android.gms.internal.ads.Iv r6 = new com.google.android.gms.internal.ads.Iv
            r6.<init>(r2, r0)
            return r6
        L_0x0096:
            if (r1 == 0) goto L_0x00ab
            com.google.android.gms.internal.ads.Iv r1 = new com.google.android.gms.internal.ads.Iv
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = r0.concat(r6)
            r4.<init>(r6, r3)
            r1.<init>(r2, r4)
            return r1
        L_0x00ab:
            com.google.android.gms.internal.ads.Kv r6 = new com.google.android.gms.internal.ads.Kv
            java.lang.Throwable r0 = r3.getCause()
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Sv.h(N2.c):java.lang.Object");
    }

    public static Object i(c cVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = cVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void o(Sv sv, boolean z3) {
        Lv lv = null;
        while (true) {
            for (Rv C6 = f11913w.C(sv); C6 != null; C6 = C6.f11688b) {
                Thread thread = C6.f11687a;
                if (thread != null) {
                    C6.f11687a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z3) {
                sv.j();
            }
            sv.e();
            Lv lv2 = lv;
            Lv j = f11913w.j(sv);
            Lv lv3 = lv2;
            while (j != null) {
                Lv lv4 = j.f10752c;
                j.f10752c = lv3;
                lv3 = j;
                j = lv4;
            }
            while (lv3 != null) {
                lv = lv3.f10752c;
                Runnable runnable = lv3.f10750a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof Mv) {
                    Mv mv = (Mv) runnable;
                    sv = mv.f10875r;
                    if (sv.f11915r == mv) {
                        if (f11913w.l0(sv, mv, h(mv.f10876s))) {
                            z3 = false;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = lv3.f10751b;
                    Objects.requireNonNull(executor);
                    p(runnable, executor);
                }
                lv3 = lv;
            }
            return;
        }
    }

    public static void p(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e4) {
            Exception exc = e4;
            Logger a6 = f11912v.a();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            a6.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + valueOf + " with executor " + valueOf2, exc);
        }
    }

    public void a(Runnable runnable, Executor executor) {
        Lv lv;
        Lv lv2;
        I7.H("Runnable was null.", runnable);
        I7.H("Executor was null.", executor);
        if (isDone() || (lv = this.f11916s) == (lv2 = Lv.f10749d)) {
            p(runnable, executor);
        }
        Lv lv3 = new Lv(runnable, executor);
        do {
            lv3.f10752c = lv;
            if (!f11913w.e0(this, lv, lv3)) {
                lv = this.f11916s;
            } else {
                return;
            }
        } while (lv != lv2);
        p(runnable, executor);
    }

    public final Throwable b() {
        if (!(this instanceof Ov)) {
            return null;
        }
        Object obj = this.f11915r;
        if (obj instanceof Kv) {
            return ((Kv) obj).f10610a;
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.Future, N2.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f11915r
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.Mv
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x000a
            r4 = r3
            goto L_0x000b
        L_0x000a:
            r4 = r2
        L_0x000b:
            r1 = r1 | r4
            if (r1 == 0) goto L_0x005e
            boolean r1 = f11911u
            if (r1 == 0) goto L_0x001f
            com.google.android.gms.internal.ads.Iv r1 = new com.google.android.gms.internal.ads.Iv
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r1.<init>(r8, r4)
            goto L_0x0029
        L_0x001f:
            if (r8 == 0) goto L_0x0024
            com.google.android.gms.internal.ads.Iv r1 = com.google.android.gms.internal.ads.Iv.f10372c
            goto L_0x0026
        L_0x0024:
            com.google.android.gms.internal.ads.Iv r1 = com.google.android.gms.internal.ads.Iv.f10373d
        L_0x0026:
            java.util.Objects.requireNonNull(r1)
        L_0x0029:
            r4 = r7
            r5 = r2
        L_0x002b:
            com.google.android.gms.internal.ads.C7 r6 = f11913w
            boolean r6 = r6.l0(r4, r0, r1)
            if (r6 == 0) goto L_0x0057
            o(r4, r8)
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.Mv
            if (r4 == 0) goto L_0x0056
            com.google.android.gms.internal.ads.Mv r0 = (com.google.android.gms.internal.ads.Mv) r0
            N2.c r0 = r0.f10876s
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.Ov
            if (r4 == 0) goto L_0x0053
            r4 = r0
            com.google.android.gms.internal.ads.Sv r4 = (com.google.android.gms.internal.ads.Sv) r4
            java.lang.Object r0 = r4.f11915r
            if (r0 != 0) goto L_0x004b
            r5 = r3
            goto L_0x004c
        L_0x004b:
            r5 = r2
        L_0x004c:
            boolean r6 = r0 instanceof com.google.android.gms.internal.ads.Mv
            r5 = r5 | r6
            if (r5 == 0) goto L_0x0056
            r5 = r3
            goto L_0x002b
        L_0x0053:
            r0.cancel(r8)
        L_0x0056:
            return r3
        L_0x0057:
            java.lang.Object r0 = r4.f11915r
            boolean r6 = r0 instanceof com.google.android.gms.internal.ads.Mv
            if (r6 != 0) goto L_0x002b
            return r5
        L_0x005e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Sv.cancel(boolean):boolean");
    }

    public String d() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        return "remaining delay=[" + delay + " ms]";
    }

    public void e() {
    }

    public boolean f(Object obj) {
        if (obj == null) {
            obj = f11914x;
        }
        if (!f11913w.l0(this, (Object) null, obj)) {
            return false;
        }
        o(this, false);
        return true;
    }

    public boolean g(Throwable th) {
        th.getClass();
        if (!f11913w.l0(this, (Object) null, new Kv(th))) {
            return false;
        }
        o(this, false);
        return true;
    }

    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f11915r;
            if ((obj2 != null) && (!(obj2 instanceof Mv))) {
                return c(obj2);
            }
            Rv rv = this.f11917t;
            Rv rv2 = Rv.f11686c;
            if (rv != rv2) {
                Rv rv3 = new Rv();
                do {
                    C7 c7 = f11913w;
                    c7.Q(rv3, rv);
                    if (c7.r0(this, rv, rv3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f11915r;
                            } else {
                                q(rv3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof Mv))));
                        return c(obj);
                    }
                    rv = this.f11917t;
                } while (rv != rv2);
            }
            Object obj3 = this.f11915r;
            Objects.requireNonNull(obj3);
            return c(obj3);
        }
        throw new InterruptedException();
    }

    public boolean isCancelled() {
        return this.f11915r instanceof Iv;
    }

    public boolean isDone() {
        Object obj = this.f11915r;
        return (obj != null) & (!(obj instanceof Mv));
    }

    public void j() {
    }

    public final void k(Future future) {
        boolean z3;
        if (future != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && (this.f11915r instanceof Iv)) {
            future.cancel(m());
        }
    }

    public final void l(c cVar) {
        Kv kv;
        cVar.getClass();
        Object obj = this.f11915r;
        if (obj == null) {
            if (cVar.isDone()) {
                if (f11913w.l0(this, (Object) null, h(cVar))) {
                    o(this, false);
                    return;
                }
                return;
            }
            Mv mv = new Mv(this, cVar);
            if (f11913w.l0(this, (Object) null, mv)) {
                try {
                    cVar.a(mv, C1311jw.f14739r);
                    return;
                } catch (Throwable th) {
                    try {
                        kv = new Kv(th);
                    } catch (Error | Exception unused) {
                        kv = Kv.f10609b;
                    }
                    f11913w.l0(this, mv, kv);
                    return;
                }
            } else {
                obj = this.f11915r;
            }
        }
        if (obj instanceof Iv) {
            cVar.cancel(((Iv) obj).f10374a);
        }
    }

    public final boolean m() {
        Object obj = this.f11915r;
        if (!(obj instanceof Iv) || !((Iv) obj).f10374a) {
            return false;
        }
        return true;
    }

    public final void n(StringBuilder sb) {
        try {
            Object i6 = i(this);
            sb.append("SUCCESS, result=[");
            if (i6 == null) {
                sb.append("null");
            } else if (i6 == this) {
                sb.append("this future");
            } else {
                sb.append(i6.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(i6)));
            }
            sb.append("]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (Exception e6) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e6.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void q(Rv rv) {
        rv.f11687a = null;
        while (true) {
            Rv rv2 = this.f11917t;
            if (rv2 != Rv.f11686c) {
                Rv rv3 = null;
                while (rv2 != null) {
                    Rv rv4 = rv2.f11688b;
                    if (rv2.f11687a != null) {
                        rv3 = rv2;
                    } else if (rv3 != null) {
                        rv3.f11688b = rv4;
                        if (rv3.f11687a == null) {
                        }
                    } else if (!f11913w.r0(this, rv2, rv4)) {
                    }
                    rv2 = rv4;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L_0x0021
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L_0x002c
        L_0x0021:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L_0x002c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L_0x0050
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto L_0x00cb
        L_0x0050:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L_0x005b
            r6.n(r0)
            goto L_0x00cb
        L_0x005b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.f11915r
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.Mv
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L_0x0093
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.android.gms.internal.ads.Mv r3 = (com.google.android.gms.internal.ads.Mv) r3
            N2.c r3 = r3.f10876s
            if (r3 != r6) goto L_0x0081
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch:{ Exception -> 0x007f, StackOverflowError -> 0x007d }
            goto L_0x008f
        L_0x007d:
            r3 = move-exception
            goto L_0x0085
        L_0x007f:
            r3 = move-exception
            goto L_0x0085
        L_0x0081:
            r0.append(r3)     // Catch:{ Exception -> 0x007f, StackOverflowError -> 0x007d }
            goto L_0x008f
        L_0x0085:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L_0x008f:
            r0.append(r2)
            goto L_0x00bb
        L_0x0093:
            java.lang.String r3 = r6.d()     // Catch:{ Exception -> 0x00a1, StackOverflowError -> 0x009f }
            boolean r4 = com.google.android.gms.internal.ads.C7.w(r3)     // Catch:{ Exception -> 0x00a1, StackOverflowError -> 0x009f }
            if (r4 == 0) goto L_0x00ae
            r3 = 0
            goto L_0x00ae
        L_0x009f:
            r3 = move-exception
            goto L_0x00a2
        L_0x00a1:
            r3 = move-exception
        L_0x00a2:
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r5.concat(r3)
        L_0x00ae:
            if (r3 == 0) goto L_0x00bb
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        L_0x00bb:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto L_0x00cb
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.n(r0)
        L_0x00cb:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Sv.toString():java.lang.String");
    }

    public Object get(long j, TimeUnit timeUnit) {
        long j5;
        boolean z3;
        long j6 = j;
        TimeUnit timeUnit2 = timeUnit;
        long nanos = timeUnit2.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f11915r;
            if ((obj != null) && (!(obj instanceof Mv))) {
                return c(obj);
            }
            long j7 = 0;
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0;
            if (nanos >= 1000) {
                Rv rv = this.f11917t;
                Rv rv2 = Rv.f11686c;
                if (rv != rv2) {
                    Rv rv3 = new Rv();
                    z3 = true;
                    while (true) {
                        C7 c7 = f11913w;
                        c7.Q(rv3, rv);
                        if (c7.r0(this, rv, rv3)) {
                            j5 = j7;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f11915r;
                                    if ((obj2 != null) && (!(obj2 instanceof Mv))) {
                                        return c(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    q(rv3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            q(rv3);
                        } else {
                            long j8 = j7;
                            rv = this.f11917t;
                            if (rv == rv2) {
                                break;
                            }
                            j7 = j8;
                        }
                    }
                }
                Object obj3 = this.f11915r;
                Objects.requireNonNull(obj3);
                return c(obj3);
            }
            z3 = true;
            j5 = 0;
            while (nanos > j5) {
                Object obj4 = this.f11915r;
                if ((obj4 != null ? z3 : false) && (!(obj4 instanceof Mv))) {
                    return c(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String sv = toString();
            String obj5 = timeUnit2.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj5.toLowerCase(locale);
            String str = "Waited " + j6 + " " + timeUnit2.toString().toLowerCase(locale);
            if (nanos + 1000 < j5) {
                String concat = str.concat(" (plus ");
                long j9 = -nanos;
                long convert = timeUnit2.convert(j9, TimeUnit.NANOSECONDS);
                long nanos2 = j9 - timeUnit2.toNanos(convert);
                int i6 = (convert > j5 ? 1 : (convert == j5 ? 0 : -1));
                if (i6 != 0 && nanos2 <= 1000) {
                    z3 = false;
                }
                if (i6 > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z3) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z3) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(C2477s.e(str, " for ", sv));
        }
        throw new InterruptedException();
    }
}

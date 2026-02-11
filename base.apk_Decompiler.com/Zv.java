package com.google.android.gms.internal.ads;

import N2.c;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

public abstract class Zv extends C1005cw {

    /* renamed from: F  reason: collision with root package name */
    public static final C1794uw f13120F = new C1794uw(Zv.class);

    /* renamed from: C  reason: collision with root package name */
    public Hu f13121C;

    /* renamed from: D  reason: collision with root package name */
    public final boolean f13122D;
    public final boolean E;

    public Zv(Hu hu, boolean z3, boolean z6) {
        int size = hu.size();
        this.f13758y = null;
        this.f13759z = size;
        this.f13121C = hu;
        this.f13122D = z3;
        this.E = z6;
    }

    public final String d() {
        Hu hu = this.f13121C;
        if (hu != null) {
            return "futures=".concat(hu.toString());
        }
        return super.d();
    }

    public final void e() {
        Hu hu = this.f13121C;
        boolean z3 = true;
        x(1);
        boolean z6 = this.f11915r instanceof Iv;
        if (hu == null) {
            z3 = false;
        }
        if (z3 && z6) {
            boolean m6 = m();
            C1618qv h6 = hu.h();
            while (h6.hasNext()) {
                ((Future) h6.next()).cancel(m6);
            }
        }
    }

    public final void r(Hu hu) {
        boolean z3;
        int b6 = C1005cw.f13756A.b(this);
        int i6 = 0;
        if (b6 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.S("Less than 0 remaining futures", z3);
        if (b6 == 0) {
            if (hu != null) {
                C1618qv h6 = hu.h();
                while (h6.hasNext()) {
                    Future future = (Future) h6.next();
                    if (!future.isCancelled()) {
                        try {
                            u(i6, J7.h(future));
                        } catch (ExecutionException e4) {
                            s(e4.getCause());
                        } catch (Throwable th) {
                            s(th);
                        }
                    }
                    i6++;
                }
            }
            this.f13758y = null;
            v();
            x(2);
        }
    }

    public final void s(Throwable th) {
        String str;
        String str2;
        th.getClass();
        if (this.f13122D && !g(th)) {
            Set set = this.f13758y;
            if (set == null) {
                Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                newSetFromMap.getClass();
                if (!(this.f11915r instanceof Iv)) {
                    Throwable b6 = b();
                    Objects.requireNonNull(b6);
                    while (b6 != null && newSetFromMap.add(b6)) {
                        b6 = b6.getCause();
                    }
                }
                C1005cw.f13756A.E(this, newSetFromMap);
                set = this.f13758y;
                Objects.requireNonNull(set);
            }
            Throwable th2 = th;
            while (th2 != null) {
                if (set.add(th2)) {
                    th2 = th2.getCause();
                }
            }
            if (true != (th instanceof Error)) {
                str2 = "Got more than one input Future failure. Logging failures after the first";
            } else {
                str2 = "Input Future failed with Error";
            }
            f13120F.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str2, th);
            return;
        }
        boolean z3 = th instanceof Error;
        if (z3) {
            if (true != z3) {
                str = "Got more than one input Future failure. Logging failures after the first";
            } else {
                str = "Input Future failed with Error";
            }
            f13120F.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str, th);
        }
    }

    public final void t(int i6, c cVar) {
        try {
            if (cVar.isCancelled()) {
                this.f13121C = null;
                cancel(false);
            } else {
                u(i6, J7.h(cVar));
            }
        } catch (ExecutionException e4) {
            s(e4.getCause());
        } catch (Throwable th) {
            r((Hu) null);
            throw th;
        }
        r((Hu) null);
    }

    public abstract void u(int i6, Object obj);

    public abstract void v();

    public final void w() {
        Hu hu;
        Objects.requireNonNull(this.f13121C);
        if (this.f13121C.isEmpty()) {
            v();
            return;
        }
        C1311jw jwVar = C1311jw.f14739r;
        if (this.f13122D) {
            C1618qv h6 = this.f13121C.h();
            int i6 = 0;
            while (h6.hasNext()) {
                c cVar = (c) h6.next();
                int i7 = i6 + 1;
                if (cVar.isDone()) {
                    t(i6, cVar);
                } else {
                    cVar.a(new Zj(i6, 1, this, cVar), jwVar);
                }
                i6 = i7;
            }
            return;
        }
        Hu hu2 = this.f13121C;
        if (true != this.E) {
            hu = null;
        } else {
            hu = hu2;
        }
        Km km = new Km(13, this, hu);
        C1618qv h7 = hu2.h();
        while (h7.hasNext()) {
            c cVar2 = (c) h7.next();
            if (cVar2.isDone()) {
                r(hu);
            } else {
                cVar2.a(km, jwVar);
            }
        }
    }

    public abstract void x(int i6);
}

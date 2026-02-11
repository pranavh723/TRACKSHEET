package com.google.android.gms.internal.ads;

import M1.C0171w0;
import M1.r;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class Ah extends C1416mC implements C1955yh {

    /* renamed from: t  reason: collision with root package name */
    public final ScheduledExecutorService f8876t;

    /* renamed from: u  reason: collision with root package name */
    public ScheduledFuture f8877u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f8878v = false;

    public Ah(C1999zh zhVar, Set set, C1838vw vwVar, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.f8876t = scheduledExecutorService;
        k1(zhVar, vwVar);
    }

    public final void c() {
        int intValue = ((Integer) r.f3035d.f3038c.a(H7.ta)).intValue();
        this.f8877u = this.f8876t.schedule(new O4(25, (Object) this), (long) intValue, TimeUnit.MILLISECONDS);
    }

    public final void c0(Qi qi) {
        if (!this.f8878v) {
            ScheduledFuture scheduledFuture = this.f8877u;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            l1(new C1528ot(13, (Object) qi));
        }
    }

    public final void j(C0171w0 w0Var) {
        l1(new Sn(15, w0Var));
    }

    public final void r() {
        l1(new C1509oa(25));
    }
}

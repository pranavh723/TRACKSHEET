package com.google.android.gms.internal.ads;

import A.d;
import N2.c;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class Ew extends C1399lw {

    /* renamed from: y  reason: collision with root package name */
    public c f9549y;

    /* renamed from: z  reason: collision with root package name */
    public ScheduledFuture f9550z;

    public final String d() {
        c cVar = this.f9549y;
        ScheduledFuture scheduledFuture = this.f9550z;
        if (cVar == null) {
            return null;
        }
        String k5 = d.k("inputFuture=[", cVar.toString(), "]");
        if (scheduledFuture == null) {
            return k5;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return k5;
        }
        return k5 + ", remaining delay=[" + delay + " ms]";
    }

    public final void e() {
        k(this.f9549y);
        ScheduledFuture scheduledFuture = this.f9550z;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f9549y = null;
        this.f9550z = null;
    }
}

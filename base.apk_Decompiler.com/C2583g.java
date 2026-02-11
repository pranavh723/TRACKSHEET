package p3;

import W1.l;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import u.a;
import u.g;

/* renamed from: p3.g  reason: case insensitive filesystem */
public final class C2583g extends g implements ScheduledFuture {

    /* renamed from: y  reason: collision with root package name */
    public final ScheduledFuture f21147y;

    public C2583g(C2582f fVar) {
        this.f21147y = fVar.b(new l(14, (Object) this));
    }

    public final void c() {
        boolean z3;
        ScheduledFuture scheduledFuture = this.f21147y;
        Object obj = this.f21548r;
        if (!(obj instanceof a) || !((a) obj).f21529a) {
            z3 = false;
        } else {
            z3 = true;
        }
        scheduledFuture.cancel(z3);
    }

    public final int compareTo(Object obj) {
        return this.f21147y.compareTo((Delayed) obj);
    }

    public final long getDelay(TimeUnit timeUnit) {
        return this.f21147y.getDelay(timeUnit);
    }
}

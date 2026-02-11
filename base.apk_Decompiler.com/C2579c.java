package p3;

import W1.l;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: p3.c  reason: case insensitive filesystem */
public final /* synthetic */ class C2579c implements C2582f {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21135r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2581e f21136s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Runnable f21137t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ long f21138u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ long f21139v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f21140w;

    public /* synthetic */ C2579c(C2581e eVar, Runnable runnable, long j, long j5, TimeUnit timeUnit, int i6) {
        this.f21135r = i6;
        this.f21136s = eVar;
        this.f21137t = runnable;
        this.f21138u = j;
        this.f21139v = j5;
        this.f21140w = timeUnit;
    }

    public final ScheduledFuture b(l lVar) {
        switch (this.f21135r) {
            case 0:
                C2581e eVar = this.f21136s;
                return eVar.f21146s.scheduleAtFixedRate(new C2580d(eVar, this.f21137t, lVar, 0), this.f21138u, this.f21139v, this.f21140w);
            default:
                C2581e eVar2 = this.f21136s;
                return eVar2.f21146s.scheduleWithFixedDelay(new C2580d(eVar2, this.f21137t, lVar, 2), this.f21138u, this.f21139v, this.f21140w);
        }
    }
}

package O4;

import J2.j;
import N0.h;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import w4.C2801C;

/* renamed from: O4.y0  reason: case insensitive filesystem */
public final class C0325y0 {

    /* renamed from: k  reason: collision with root package name */
    public static final long f4296k = TimeUnit.SECONDS.toNanos(10);

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f4297a;

    /* renamed from: b  reason: collision with root package name */
    public final j f4298b;

    /* renamed from: c  reason: collision with root package name */
    public final h f4299c;

    /* renamed from: d  reason: collision with root package name */
    public int f4300d = 1;

    /* renamed from: e  reason: collision with root package name */
    public ScheduledFuture f4301e;

    /* renamed from: f  reason: collision with root package name */
    public ScheduledFuture f4302f;

    /* renamed from: g  reason: collision with root package name */
    public final C0328z0 f4303g = new C0328z0(new C0319w0(this, 0));

    /* renamed from: h  reason: collision with root package name */
    public final C0328z0 f4304h = new C0328z0(new C0319w0(this, 1));

    /* renamed from: i  reason: collision with root package name */
    public final long f4305i;
    public final long j;

    static {
        TimeUnit.MILLISECONDS.toNanos(10);
    }

    public C0325y0(h hVar, ScheduledExecutorService scheduledExecutorService, long j5, long j6) {
        j jVar = new j();
        this.f4299c = hVar;
        C2801C.i("scheduler", scheduledExecutorService);
        this.f4297a = scheduledExecutorService;
        this.f4298b = jVar;
        this.f4305i = j5;
        this.j = j6;
        jVar.f2510b = false;
        jVar.b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a() {
        /*
            r5 = this;
            monitor-enter(r5)
            J2.j r0 = r5.f4298b     // Catch:{ all -> 0x0012 }
            r1 = 0
            r0.f2510b = r1     // Catch:{ all -> 0x0012 }
            r0.b()     // Catch:{ all -> 0x0012 }
            int r0 = r5.f4300d     // Catch:{ all -> 0x0012 }
            r2 = 2
            if (r0 != r2) goto L_0x0014
            r0 = 3
            r5.f4300d = r0     // Catch:{ all -> 0x0012 }
            goto L_0x0044
        L_0x0012:
            r0 = move-exception
            goto L_0x0046
        L_0x0014:
            r3 = 5
            r4 = 4
            if (r0 == r4) goto L_0x001a
            if (r0 != r3) goto L_0x0044
        L_0x001a:
            java.util.concurrent.ScheduledFuture r0 = r5.f4301e     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0021
            r0.cancel(r1)     // Catch:{ all -> 0x0012 }
        L_0x0021:
            int r0 = r5.f4300d     // Catch:{ all -> 0x0012 }
            r4 = 1
            if (r0 != r3) goto L_0x002a
            r5.f4300d = r4     // Catch:{ all -> 0x0012 }
            monitor-exit(r5)
            return
        L_0x002a:
            r5.f4300d = r2     // Catch:{ all -> 0x0012 }
            java.util.concurrent.ScheduledFuture r0 = r5.f4302f     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0031
            r1 = r4
        L_0x0031:
            java.lang.String r0 = "There should be no outstanding pingFuture"
            w4.C2801C.n(r0, r1)     // Catch:{ all -> 0x0012 }
            java.util.concurrent.ScheduledExecutorService r0 = r5.f4297a     // Catch:{ all -> 0x0012 }
            O4.z0 r1 = r5.f4304h     // Catch:{ all -> 0x0012 }
            long r2 = r5.f4305i     // Catch:{ all -> 0x0012 }
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0012 }
            java.util.concurrent.ScheduledFuture r0 = r0.schedule(r1, r2, r4)     // Catch:{ all -> 0x0012 }
            r5.f4302f = r0     // Catch:{ all -> 0x0012 }
        L_0x0044:
            monitor-exit(r5)
            return
        L_0x0046:
            monitor-exit(r5)     // Catch:{ all -> 0x0012 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0325y0.a():void");
    }

    public final synchronized void b() {
        try {
            int i6 = this.f4300d;
            if (i6 == 1) {
                this.f4300d = 2;
                if (this.f4302f == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f4297a;
                    C0328z0 z0Var = this.f4304h;
                    long j5 = this.f4305i;
                    j jVar = this.f4298b;
                    this.f4302f = scheduledExecutorService.schedule(z0Var, j5 - jVar.a(), TimeUnit.NANOSECONDS);
                }
            } else if (i6 == 5) {
                this.f4300d = 4;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}

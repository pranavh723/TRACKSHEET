package com.google.android.gms.internal.ads;

import M1.r;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Ed  reason: case insensitive filesystem */
public abstract class C0724Ed {

    /* renamed from: a  reason: collision with root package name */
    public static final C0710Cd f9481a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0710Cd f9482b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0710Cd f9483c;

    /* renamed from: d  reason: collision with root package name */
    public static final C0696Ad f9484d;

    /* renamed from: e  reason: collision with root package name */
    public static final Aw f9485e;

    /* renamed from: f  reason: collision with root package name */
    public static final C0710Cd f9486f = new C0710Cd((Executor) new C0703Bd());

    /* renamed from: g  reason: collision with root package name */
    public static final C0710Cd f9487g = new C0710Cd((Executor) C1311jw.f14739r);

    /* JADX WARNING: type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.Ad, java.util.concurrent.ScheduledExecutorService, java.util.concurrent.ScheduledThreadPoolExecutor] */
    static {
        ThreadPoolExecutor threadPoolExecutor;
        D7 d7 = H7.Xa;
        r rVar = r.f3035d;
        if (rVar.f3038c.b(d7) != null) {
            F7 f7 = rVar.f3038c;
            if (((Boolean) f7.b(d7)).booleanValue()) {
                D7 d72 = H7.Ya;
                if (f7.b(d72) != null) {
                    D7 d73 = H7.Za;
                    if (f7.b(d73) != null) {
                        threadPoolExecutor = new ThreadPoolExecutor(((Integer) f7.b(d72)).intValue(), ((Integer) f7.b(d72)).intValue(), 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C1103f5("Default"));
                        threadPoolExecutor.allowCoreThreadTimeOut(((Boolean) f7.b(d73)).booleanValue());
                        f9481a = new C0710Cd((Executor) threadPoolExecutor);
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(5, 5, 10, timeUnit, new LinkedBlockingQueue(), new C1103f5("Loader"));
                        threadPoolExecutor2.allowCoreThreadTimeOut(true);
                        f9482b = new C0710Cd((Executor) threadPoolExecutor2);
                        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 10, timeUnit, new LinkedBlockingQueue(), new C1103f5("Activeview"));
                        threadPoolExecutor3.allowCoreThreadTimeOut(true);
                        f9483c = new C0710Cd((Executor) threadPoolExecutor3);
                        ? scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(3, new C1103f5("Schedule"));
                        f9484d = scheduledThreadPoolExecutor;
                        f9485e = new Aw(scheduledThreadPoolExecutor);
                    }
                }
            }
        }
        threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), new C1103f5("Default"));
        f9481a = new C0710Cd((Executor) threadPoolExecutor);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor22 = new ThreadPoolExecutor(5, 5, 10, timeUnit2, new LinkedBlockingQueue(), new C1103f5("Loader"));
        threadPoolExecutor22.allowCoreThreadTimeOut(true);
        f9482b = new C0710Cd((Executor) threadPoolExecutor22);
        ThreadPoolExecutor threadPoolExecutor32 = new ThreadPoolExecutor(1, 1, 10, timeUnit2, new LinkedBlockingQueue(), new C1103f5("Activeview"));
        threadPoolExecutor32.allowCoreThreadTimeOut(true);
        f9483c = new C0710Cd((Executor) threadPoolExecutor32);
        ? scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(3, new C1103f5("Schedule"));
        f9484d = scheduledThreadPoolExecutor2;
        f9485e = new Aw(scheduledThreadPoolExecutor2);
    }
}

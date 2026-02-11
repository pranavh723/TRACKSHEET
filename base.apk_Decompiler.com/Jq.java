package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m2.C2399a;

public final class Jq implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10454a;

    public /* synthetic */ Jq(int i6) {
        this.f10454a = i6;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.Oq, java.lang.Object] */
    public final Object e() {
        C1838vw vwVar;
        C1838vw cd;
        switch (this.f10454a) {
            case 0:
                return new Iq();
            case 1:
                return C2399a.f20534a;
            case 2:
                ? obj = new Object();
                obj.f11255a = null;
                return obj;
            case 3:
                return new C0911ar();
            case 4:
                C0710Cd cd2 = C0724Ed.f9486f;
                I7.A(cd2);
                return cd2;
            case 5:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                if (unconfigurableExecutorService instanceof C1838vw) {
                    vwVar = (C1838vw) unconfigurableExecutorService;
                } else {
                    if (unconfigurableExecutorService instanceof ScheduledExecutorService) {
                        cd = new Aw((ScheduledExecutorService) unconfigurableExecutorService);
                    } else {
                        cd = new C0710Cd(unconfigurableExecutorService);
                    }
                    vwVar = cd;
                }
                I7.A(vwVar);
                return vwVar;
            case 6:
                Aw aw = C0724Ed.f9485e;
                I7.A(aw);
                return aw;
            case 7:
                C0710Cd cd3 = C0724Ed.f9486f;
                I7.A(cd3);
                return cd3;
            default:
                return new C1074ed(1);
        }
    }
}

package com.google.android.gms.internal.ads;

import L1.m;
import P1.G;
import P1.K;
import android.content.Context;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import m2.b;

/* renamed from: com.google.android.gms.internal.ads.Bd  reason: case insensitive filesystem */
public final class C0703Bd implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8982r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f8983s;

    public C0703Bd(ExecutorService executorService, C1945yE yEVar) {
        this.f8982r = 1;
        this.f8983s = executorService;
    }

    public final void execute(Runnable runnable) {
        switch (this.f8982r) {
            case 0:
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    try {
                        runnable.run();
                        return;
                    } catch (Throwable th) {
                        K k5 = m.f2706B.f2710c;
                        Context context = m.f2706B.f2714g.f17592e;
                        if (context != null) {
                            try {
                                if (((Boolean) C1675s8.f16428b.p()).booleanValue()) {
                                    b.a(context, th);
                                }
                            } catch (IllegalStateException unused) {
                            }
                        }
                        throw th;
                    }
                } else {
                    ((G) this.f8983s).post(runnable);
                    return;
                }
            default:
                ((ExecutorService) this.f8983s).execute(runnable);
                return;
        }
    }

    public C0703Bd() {
        this.f8982r = 0;
        this.f8983s = new C1440mt(Looper.getMainLooper(), 0);
    }
}

package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.u3  reason: case insensitive filesystem */
public final class C1758u3 implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16870r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Handler f16871s;

    public /* synthetic */ C1758u3(Handler handler, int i6) {
        this.f16870r = i6;
        this.f16871s = handler;
    }

    public final void execute(Runnable runnable) {
        switch (this.f16870r) {
            case 0:
                this.f16871s.post(runnable);
                return;
            case 1:
                this.f16871s.post(runnable);
                return;
            default:
                this.f16871s.post(runnable);
                return;
        }
    }
}

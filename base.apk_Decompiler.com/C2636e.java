package s0;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.C2498a;

/* renamed from: s0.e  reason: case insensitive filesystem */
public final /* synthetic */ class C2636e implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21330r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Context f21331s;

    public /* synthetic */ C2636e(Context context, int i6) {
        this.f21330r = i6;
        this.f21331s = context;
    }

    public final void run() {
        switch (this.f21330r) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new C2636e(this.f21331s, 1));
                return;
            default:
                C2634c.t(this.f21331s, new C2498a(1), C2634c.f21319a, false);
                return;
        }
    }
}

package W3;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: W3.e  reason: case insensitive filesystem */
public final class C0442e implements ComponentCallbacks2 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f6451r;

    public C0442e(AtomicBoolean atomicBoolean) {
        this.f6451r = atomicBoolean;
    }

    public final void onTrimMemory(int i6) {
        if (i6 == 20) {
            this.f6451r.set(true);
        }
    }

    public final void onLowMemory() {
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }
}

package W3;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.firebase.messaging.u;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: W3.d  reason: case insensitive filesystem */
public final class C0441d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f6449r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ u f6450s;

    public C0441d(u uVar, AtomicBoolean atomicBoolean) {
        this.f6450s = uVar;
        this.f6449r = atomicBoolean;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.f6449r.compareAndSet(true, false)) {
            this.f6450s.x();
        }
    }

    public final void onActivityResumed(Activity activity) {
        if (this.f6449r.compareAndSet(true, false)) {
            this.f6450s.x();
        }
    }

    public final void onActivityStarted(Activity activity) {
        if (this.f6449r.compareAndSet(true, false)) {
            this.f6450s.x();
        }
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

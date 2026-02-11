package h2;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: h2.c  reason: case insensitive filesystem */
public final class C2323c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: v  reason: collision with root package name */
    public static final C2323c f19693v = new C2323c();

    /* renamed from: r  reason: collision with root package name */
    public final AtomicBoolean f19694r = new AtomicBoolean();

    /* renamed from: s  reason: collision with root package name */
    public final AtomicBoolean f19695s = new AtomicBoolean();

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f19696t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    public boolean f19697u = false;

    public static void b(Application application) {
        C2323c cVar = f19693v;
        synchronized (cVar) {
            try {
                if (!cVar.f19697u) {
                    application.registerActivityLifecycleCallbacks(cVar);
                    application.registerComponentCallbacks(cVar);
                    cVar.f19697u = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(C2322b bVar) {
        synchronized (f19693v) {
            this.f19696t.add(bVar);
        }
    }

    public final void c(boolean z3) {
        synchronized (f19693v) {
            try {
                Iterator it = this.f19696t.iterator();
                while (it.hasNext()) {
                    ((C2322b) it.next()).a(z3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f19695s;
        boolean compareAndSet = this.f19694r.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f19695s;
        boolean compareAndSet = this.f19694r.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    public final void onTrimMemory(int i6) {
        if (i6 == 20 && this.f19694r.compareAndSet(false, true)) {
            this.f19695s.set(true);
            c(true);
        }
    }

    public final void onLowMemory() {
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

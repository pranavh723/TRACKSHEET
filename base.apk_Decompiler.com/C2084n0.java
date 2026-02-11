package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.n0  reason: case insensitive filesystem */
public final class C2084n0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18496r;

    public C2084n0(C2089o0 o0Var) {
        Objects.requireNonNull(o0Var);
        this.f18496r = o0Var;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f18496r.c(new C2039e0(this, bundle, activity));
    }

    public final void onActivityDestroyed(Activity activity) {
        this.f18496r.c(new C2079m0(this, activity, 4));
    }

    public final void onActivityPaused(Activity activity) {
        this.f18496r.c(new C2079m0(this, activity, 2));
    }

    public final void onActivityResumed(Activity activity) {
        this.f18496r.c(new C2079m0(this, activity, 1));
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        G g6 = new G();
        this.f18496r.c(new C2039e0(this, activity, g6));
        Bundle R6 = g6.R(50);
        if (R6 != null) {
            bundle.putAll(R6);
        }
    }

    public final void onActivityStarted(Activity activity) {
        this.f18496r.c(new C2079m0(this, activity, 0));
    }

    public final void onActivityStopped(Activity activity) {
        this.f18496r.c(new C2079m0(this, activity, 3));
    }
}

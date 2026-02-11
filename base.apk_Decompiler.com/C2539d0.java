package o4;

import Y4.l;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.D0;
import n5.h;

/* renamed from: o4.d0  reason: case insensitive filesystem */
public final class C2539d0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public static final C2539d0 f21022r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public static boolean f21023s;

    /* renamed from: t  reason: collision with root package name */
    public static D0 f21024t;

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        h.e("activity", activity);
    }

    public final void onActivityDestroyed(Activity activity) {
        h.e("activity", activity);
    }

    public final void onActivityPaused(Activity activity) {
        h.e("activity", activity);
        D0 d02 = f21024t;
        if (d02 != null) {
            d02.f(2);
        }
    }

    public final void onActivityResumed(Activity activity) {
        l lVar;
        h.e("activity", activity);
        D0 d02 = f21024t;
        if (d02 != null) {
            d02.f(1);
            lVar = l.f6971a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            f21023s = true;
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        h.e("activity", activity);
        h.e("outState", bundle);
    }

    public final void onActivityStarted(Activity activity) {
        h.e("activity", activity);
    }

    public final void onActivityStopped(Activity activity) {
        h.e("activity", activity);
    }
}

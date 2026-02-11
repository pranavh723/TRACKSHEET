package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import n5.h;

/* renamed from: androidx.lifecycle.h  reason: case insensitive filesystem */
public abstract class C0600h implements Application.ActivityLifecycleCallbacks {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        h.e("activity", activity);
    }

    public void onActivityDestroyed(Activity activity) {
        h.e("activity", activity);
    }

    public void onActivityPaused(Activity activity) {
        h.e("activity", activity);
    }

    public void onActivityResumed(Activity activity) {
        h.e("activity", activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        h.e("activity", activity);
        h.e("outState", bundle);
    }

    public void onActivityStarted(Activity activity) {
        h.e("activity", activity);
    }

    public void onActivityStopped(Activity activity) {
        h.e("activity", activity);
    }
}

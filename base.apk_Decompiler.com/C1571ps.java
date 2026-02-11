package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.ps  reason: case insensitive filesystem */
public class C1571ps implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public boolean f15986r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f15987s;

    /* renamed from: t  reason: collision with root package name */
    public C1527os f15988t;

    public void a(boolean z3) {
    }

    public boolean b() {
        return false;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityResumed(Activity activity) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
        if (!this.f15987s) {
            this.f15987s = true;
            if (this.f15986r) {
                a(true);
                C1527os osVar = this.f15988t;
                if (osVar != null) {
                    osVar.d(true);
                }
            }
        }
    }

    public final void onActivityStopped(Activity activity) {
        boolean z3;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (runningAppProcessInfo.importance != 100 && !b()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.f15987s != z3) {
            this.f15987s = z3;
            if (this.f15986r) {
                a(z3);
                C1527os osVar = this.f15988t;
                if (osVar != null) {
                    osVar.d(z3);
                }
            }
        }
    }
}

package com.google.android.gms.internal.ads;

import Q1.j;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.b5  reason: case insensitive filesystem */
public final class C0926b5 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13407r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final Application f13408s;

    /* renamed from: t  reason: collision with root package name */
    public final WeakReference f13409t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f13410u = false;

    public C0926b5(Application application, C1365l5 l5Var) {
        this.f13409t = new WeakReference(l5Var);
        this.f13408s = application;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityCreated(activity, bundle);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityDestroyed(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityDestroyed(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public final void onActivityPaused(Activity activity) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityPaused(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityPaused(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public final void onActivityResumed(Activity activity) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityResumed(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityResumed(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivitySaveInstanceState(activity, bundle);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public final void onActivityStarted(Activity activity) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityStarted(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityStarted(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public final void onActivityStopped(Activity activity) {
        switch (this.f13407r) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityStopped(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f13409t.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityStopped(activity);
                        return;
                    } else if (!this.f13410u) {
                        this.f13408s.unregisterActivityLifecycleCallbacks(this);
                        this.f13410u = true;
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e4) {
                    j.g("Error while dispatching lifecycle callback.", e4);
                    return;
                }
        }
    }

    public C0926b5(Application application, M5 m52) {
        this.f13409t = new WeakReference(m52);
        this.f13408s = application;
    }
}

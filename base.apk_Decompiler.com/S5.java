package com.google.android.gms.internal.ads;

import L1.m;
import P1.G;
import P1.K;
import Q1.j;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

public final class S5 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: A  reason: collision with root package name */
    public long f11754A;

    /* renamed from: r  reason: collision with root package name */
    public Activity f11755r;

    /* renamed from: s  reason: collision with root package name */
    public Application f11756s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f11757t = new Object();

    /* renamed from: u  reason: collision with root package name */
    public boolean f11758u = true;

    /* renamed from: v  reason: collision with root package name */
    public boolean f11759v = false;

    /* renamed from: w  reason: collision with root package name */
    public final ArrayList f11760w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    public final ArrayList f11761x = new ArrayList();

    /* renamed from: y  reason: collision with root package name */
    public O4 f11762y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f11763z = false;

    public final void a(Activity activity) {
        synchronized (this.f11757t) {
            try {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.f11755r = activity;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f11757t) {
            try {
                Activity activity2 = this.f11755r;
                if (activity2 != null) {
                    if (activity2.equals(activity)) {
                        this.f11755r = null;
                    }
                    Iterator it = this.f11761x.iterator();
                    while (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Exception e4) {
                m.f2706B.f2714g.h("AppActivityTracker.ActivityListener.onActivityDestroyed", e4);
                j.g("", e4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onActivityPaused(Activity activity) {
        a(activity);
        synchronized (this.f11757t) {
            Iterator it = this.f11761x.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    try {
                        throw null;
                    } catch (Exception e4) {
                        m.f2706B.f2714g.h("AppActivityTracker.ActivityListener.onActivityPaused", e4);
                        j.g("", e4);
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        this.f11759v = true;
        O4 o42 = this.f11762y;
        if (o42 != null) {
            K.f4520l.removeCallbacks(o42);
        }
        G g6 = K.f4520l;
        O4 o43 = new O4(5, (Object) this);
        this.f11762y = o43;
        g6.postDelayed(o43, this.f11754A);
    }

    public final void onActivityResumed(Activity activity) {
        a(activity);
        this.f11759v = false;
        boolean z3 = this.f11758u;
        this.f11758u = true;
        O4 o42 = this.f11762y;
        if (o42 != null) {
            K.f4520l.removeCallbacks(o42);
        }
        synchronized (this.f11757t) {
            Iterator it = this.f11761x.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    try {
                        throw null;
                    } catch (Exception e4) {
                        m.f2706B.f2714g.h("AppActivityTracker.ActivityListener.onActivityResumed", e4);
                        j.g("", e4);
                    }
                } else {
                    throw new ClassCastException();
                }
            }
            if (!z3) {
                Iterator it2 = this.f11760w.iterator();
                while (it2.hasNext()) {
                    try {
                        ((T5) it2.next()).B(true);
                    } catch (Exception e6) {
                        j.g("", e6);
                    }
                }
            } else {
                j.d("App is still foreground.");
            }
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
        a(activity);
    }

    public final void onActivityStopped(Activity activity) {
    }
}

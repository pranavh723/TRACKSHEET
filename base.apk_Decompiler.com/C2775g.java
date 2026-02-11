package w2;

import H2.c;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: w2.g  reason: case insensitive filesystem */
public final class C2775g implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public final Activity f22203r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2777i f22204s;

    public C2775g(C2777i iVar, Activity activity) {
        this.f22204s = iVar;
        this.f22203r = activity;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C2777i iVar = this.f22204s;
        Dialog dialog = iVar.f22212f;
        if (dialog != null && iVar.f22217l) {
            dialog.setOwnerActivity(activity);
            C2783o oVar = iVar.f22208b;
            if (oVar != null) {
                oVar.f22232a = activity;
            }
            AtomicReference atomicReference = iVar.f22216k;
            C2775g gVar = (C2775g) atomicReference.getAndSet((Object) null);
            if (gVar != null) {
                gVar.f22204s.f22207a.unregisterActivityLifecycleCallbacks(gVar);
                C2775g gVar2 = new C2775g(iVar, activity);
                iVar.f22207a.registerActivityLifecycleCallbacks(gVar2);
                atomicReference.set(gVar2);
            }
            Dialog dialog2 = iVar.f22212f;
            if (dialog2 != null) {
                dialog2.show();
            }
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        Dialog dialog;
        if (activity == this.f22203r) {
            boolean isChangingConfigurations = activity.isChangingConfigurations();
            C2777i iVar = this.f22204s;
            if (!isChangingConfigurations || !iVar.f22217l || (dialog = iVar.f22212f) == null) {
                L l5 = new L(3, "Activity is destroyed.");
                Dialog dialog2 = iVar.f22212f;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    iVar.f22212f = null;
                }
                iVar.f22208b.f22232a = null;
                C2775g gVar = (C2775g) iVar.f22216k.getAndSet((Object) null);
                if (gVar != null) {
                    gVar.f22204s.f22207a.unregisterActivityLifecycleCallbacks(gVar);
                }
                c cVar = (c) iVar.j.getAndSet((Object) null);
                if (cVar != null) {
                    cVar.onConsentFormDismissed(l5.a());
                    return;
                }
                return;
            }
            dialog.dismiss();
        }
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityResumed(Activity activity) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

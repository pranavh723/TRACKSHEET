package androidx.window.layout.adapter.sidecar;

import S0.l;
import V0.f;
import V0.j;
import android.app.Activity;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.Collection;
import n5.h;
import s2.e;

public final class SidecarCompat$TranslatingCallback implements SidecarInterface.SidecarCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f8379a;

    public SidecarCompat$TranslatingCallback(j jVar) {
        this.f8379a = jVar;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        IBinder iBinder;
        SidecarInterface sidecarInterface;
        Window window;
        WindowManager.LayoutParams attributes;
        h.e("newDeviceState", sidecarDeviceState);
        Collection<Activity> values = this.f8379a.f6085c.values();
        j jVar = this.f8379a;
        for (Activity activity : values) {
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = null;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                iBinder = null;
            } else {
                iBinder = attributes.token;
            }
            if (!(iBinder == null || (sidecarInterface = jVar.f6083a) == null)) {
                sidecarWindowLayoutInfo = sidecarInterface.getWindowLayoutInfo(iBinder);
            }
            e eVar = jVar.f6087e;
            if (eVar != null) {
                eVar.j0(activity, jVar.f6084b.c(sidecarWindowLayoutInfo, sidecarDeviceState));
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        SidecarDeviceState sidecarDeviceState;
        h.e("windowToken", iBinder);
        h.e("newLayout", sidecarWindowLayoutInfo);
        Activity activity = (Activity) this.f8379a.f6085c.get(iBinder);
        if (activity == null) {
            Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
            return;
        }
        j jVar = this.f8379a;
        f fVar = jVar.f6084b;
        SidecarInterface sidecarInterface = jVar.f6083a;
        if (sidecarInterface == null || (sidecarDeviceState = sidecarInterface.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        l c2 = fVar.c(sidecarWindowLayoutInfo, sidecarDeviceState);
        e eVar = this.f8379a.f6087e;
        if (eVar != null) {
            eVar.j0(activity, c2);
        }
    }
}

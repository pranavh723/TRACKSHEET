package androidx.window.layout.adapter.sidecar;

import V0.a;
import V0.f;
import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import n5.h;

public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8374a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public SidecarDeviceState f8375b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakHashMap f8376c = new WeakHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final f f8377d;

    /* renamed from: e  reason: collision with root package name */
    public final SidecarInterface.SidecarCallback f8378e;

    public DistinctElementSidecarCallback(f fVar, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f8377d = fVar;
        this.f8378e = sidecarCallback;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (V0.a.b(r2) == V0.a.b(r4)) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Object r0 = r3.f8374a
            monitor-enter(r0)
            V0.f r1 = r3.f8377d     // Catch:{ all -> 0x0023 }
            androidx.window.sidecar.SidecarDeviceState r2 = r3.f8375b     // Catch:{ all -> 0x0023 }
            r1.getClass()     // Catch:{ all -> 0x0023 }
            boolean r1 = n5.h.a(r2, r4)     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x0014
            goto L_0x0021
        L_0x0014:
            if (r2 != 0) goto L_0x0017
            goto L_0x0025
        L_0x0017:
            int r1 = V0.a.b(r2)     // Catch:{ all -> 0x0023 }
            int r2 = V0.a.b(r4)     // Catch:{ all -> 0x0023 }
            if (r1 != r2) goto L_0x0025
        L_0x0021:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            return
        L_0x0023:
            r4 = move-exception
            goto L_0x002e
        L_0x0025:
            r3.f8375b = r4     // Catch:{ all -> 0x0023 }
            androidx.window.sidecar.SidecarInterface$SidecarCallback r1 = r3.f8378e     // Catch:{ all -> 0x0023 }
            r1.onDeviceStateChanged(r4)     // Catch:{ all -> 0x0023 }
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            return
        L_0x002e:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback.onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState):void");
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean z3;
        synchronized (this.f8374a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f8376c.get(iBinder);
                this.f8377d.getClass();
                if (h.a(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    z3 = true;
                } else {
                    if (sidecarWindowLayoutInfo2 != null) {
                        if (sidecarWindowLayoutInfo != null) {
                            z3 = f.b(a.c(sidecarWindowLayoutInfo2), a.c(sidecarWindowLayoutInfo));
                        }
                    }
                    z3 = false;
                }
                if (!z3) {
                    this.f8376c.put(iBinder, sidecarWindowLayoutInfo);
                    this.f8378e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

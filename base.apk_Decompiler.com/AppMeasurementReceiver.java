package com.google.android.gms.measurement;

import B2.C0088z0;
import B2.Z;
import N0.h;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.U;
import h0.C2318a;

public final class AppMeasurementReceiver extends C2318a {

    /* renamed from: c  reason: collision with root package name */
    public h f18645c;

    public final void onReceive(Context context, Intent intent) {
        if (this.f18645c == null) {
            this.f18645c = new h(this);
        }
        h hVar = this.f18645c;
        hVar.getClass();
        Z z3 = C0088z0.r(context, (U) null, (Long) null).f1414w;
        C0088z0.l(z3);
        if (intent == null) {
            z3.f902A.f("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        z3.f906F.g("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            z3.f906F.f("Starting wakeful intent.");
            ((AppMeasurementReceiver) hVar.f3354r).getClass();
            SparseArray sparseArray = C2318a.f19643a;
            synchronized (sparseArray) {
                try {
                    int i6 = C2318a.f19644b;
                    int i7 = i6 + 1;
                    C2318a.f19644b = i7;
                    if (i7 <= 0) {
                        C2318a.f19644b = 1;
                    }
                    className.putExtra("androidx.contentpager.content.wakelockid", i6);
                    ComponentName startService = context.startService(className);
                    if (startService != null) {
                        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                        newWakeLock.setReferenceCounted(false);
                        newWakeLock.acquire(60000);
                        sparseArray.put(i6, newWakeLock);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            z3.f902A.f("Install Referrer Broadcasts are deprecated");
        }
    }
}

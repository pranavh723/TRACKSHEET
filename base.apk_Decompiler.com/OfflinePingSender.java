package com.google.android.gms.ads.internal.offline.buffering;

import M1.C0137f;
import M1.C0153n;
import M1.C0159q;
import Y0.C0478v;
import Y0.x;
import Y0.y;
import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.ads.C0722Eb;
import com.google.android.gms.internal.ads.C0742Ha;

public class OfflinePingSender extends Worker {

    /* renamed from: v  reason: collision with root package name */
    public final C0722Eb f8632v;

    public OfflinePingSender(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C0153n nVar = C0159q.f3029f.f3031b;
        C0742Ha ha = new C0742Ha();
        nVar.getClass();
        this.f8632v = (C0722Eb) new C0137f(context, ha).d(context, false);
    }

    public final y doWork() {
        try {
            this.f8632v.g();
            return new x();
        } catch (RemoteException unused) {
            return new C0478v();
        }
    }
}

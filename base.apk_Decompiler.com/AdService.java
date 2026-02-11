package com.google.android.gms.ads;

import M1.C0137f;
import M1.C0153n;
import M1.C0159q;
import Q1.j;
import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0722Eb;
import com.google.android.gms.internal.ads.C0742Ha;

public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    public final void onHandleIntent(Intent intent) {
        try {
            C0153n nVar = C0159q.f3029f.f3031b;
            C0742Ha ha = new C0742Ha();
            nVar.getClass();
            ((C0722Eb) new C0137f(this, ha).d(this, false)).l0(intent);
        } catch (RemoteException e4) {
            j.f("RemoteException calling handleNotificationIntent: ".concat(e4.toString()));
        }
    }
}

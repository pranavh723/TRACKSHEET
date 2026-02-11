package com.google.android.gms.ads;

import M1.C0137f;
import M1.C0153n;
import M1.C0159q;
import Q1.j;
import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0722Eb;
import com.google.android.gms.internal.ads.C0742Ha;

public final class NotificationHandlerActivity extends Activity {
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            C0153n nVar = C0159q.f3029f.f3031b;
            C0742Ha ha = new C0742Ha();
            nVar.getClass();
            C0722Eb eb = (C0722Eb) new C0137f(this, ha).d(this, false);
            if (eb == null) {
                j.f("OfflineUtils is null");
            } else {
                eb.l0(getIntent());
            }
        } catch (RemoteException e4) {
            j.f("RemoteException calling handleNotificationIntent: ".concat(e4.toString()));
        }
    }

    public final void onResume() {
        super.onResume();
        finish();
    }
}

package com.google.android.gms.internal.ads;

import android.os.IBinder;
import java.util.ArrayList;

public final /* synthetic */ class It implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0862Yb f10369a;

    public /* synthetic */ It(C0862Yb yb) {
        this.f10369a = yb;
    }

    public final void binderDied() {
        C0862Yb yb = this.f10369a;
        ((C1400lx) yb.f12876v).d("%s : Binder has died.", (String) yb.f12879y);
        synchronized (((ArrayList) yb.f12877w)) {
            ((ArrayList) yb.f12877w).clear();
        }
    }
}
